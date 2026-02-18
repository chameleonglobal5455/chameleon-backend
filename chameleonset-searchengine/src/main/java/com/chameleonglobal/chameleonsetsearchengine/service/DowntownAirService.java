package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.AirlinesAir;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyComId;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyuserCou;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.Money;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.AirlinesAirRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyuserCouRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Slf4j
@Service
public class DowntownAirService extends MainAirService {
    @Value("${spring.key.downtown}")
    private String downtownURL = "http://chameleonset-int-downtown";

    final RestTemplate restTemplate;

    final CalculatePrice calculatePrice;
    final CompanyComRepository companyComRepository;
    final CompanyuserCouRepository companyuserCouRepository;

    final AirlinesAirRepository airlinesAirRepository;

    private Map<String, AirlinesAir> airlinesAirMap;

    public DowntownAirService(RestTemplate restTemplate, CalculatePrice calculatePrice,
                              CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, AirlinesAirRepository airlinesAirRepository) {
        this.restTemplate = restTemplate;
        this.calculatePrice = calculatePrice;
        this.companyComRepository = companyComRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.airlinesAirRepository = airlinesAirRepository;
    }

    public DefaultRecord.Offers returnDowntownSearch(DefaultRecord.AirRequest airRequest) {
        DefaultRecord.Offers offers = null;

        if (StringUtils.hasText(this.token)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("Authorization", this.token);

            offers = restTemplate.exchange(
                    this.downtownURL + "/downtown/v1/flight-search?company-id=" + companyId,
                    HttpMethod.POST,
                    new HttpEntity<>(new DefaultRecord.AirDowntownRequest(
                            airRequest.passengers(),
                            airRequest.flights()
                    ), headers),
                    DefaultRecord.Offers.class
            ).getBody();
        }

        return offers;
    }

    @Override
    public DefaultRecord.FlightResponse search(DefaultRecord.AirRequest airRequest) {
        returnKeyCloakToken();

        DefaultRecord.FlightResponse flightResponse = null;
        DefaultRecord.Offers offers = returnDowntownSearch(airRequest);
        if (offers != null) {
            CompanyCom companyCom = this.companyComRepository.findByCompanyCom(airRequest.companyId(), (long) 0);
            if (companyCom == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

            CompanyuserCou companyuserCou;
            if (airRequest.userId() != null) {
                companyuserCou = this.companyuserCouRepository.findByCouId(airRequest.userId());
                if (companyuserCou == null)
                    throw new ChameleonException(HttpStatus.NOT_FOUND, "User not found.");
            } else {
                companyuserCou = null;
            }

            Map<String, DefaultRecord.FlightItemResponse> flightMapping = new HashMap<>();
            offers.offers().forEach(offer -> {

                final String[] segmentKey = {""};
                offer.getFlights().forEach(flight -> {
                    flight.segments().forEach(value -> {
                        if (StringUtils.hasText(segmentKey[0]))
                            segmentKey[0] += ",";
                        segmentKey[0] += value;
                    });
                });

                DefaultRecord.FlightItemResponse flightItemResponse;
                if (!flightMapping.containsKey(segmentKey[0])) {
                    //We need to get the flight segment based on the
                    List<DefaultRecord.FlightSegment> flightSegmentsDeparture = createFlightSegment(
                            offer.getFlights().get(0).segments(),
                            offers.flight_segments());
                    List<DefaultRecord.FlightSegment> flightSegmentsArrival = createFlightSegment(
                            offer.getFlights().get(1).segments(),
                            offers.flight_segments());

                    flightItemResponse = DefaultRecord.FlightItemResponse.builder()
                            .departure(flightSegmentsDeparture)
                            .arrival(flightSegmentsArrival)
                            .offers(new ArrayList<>())
                            .build();

                    flightMapping.put(segmentKey[0], flightItemResponse);
                } else {
                    flightItemResponse = flightMapping.get(segmentKey[0]);
                }

                //TODO: Create the process to calculated the new price and answer, with all markup information
                flightItemResponse.getOffers().add(offer);
                flightMapping.put(segmentKey[0], flightItemResponse);
            });

            if (!flightMapping.isEmpty()) {
                log.info("Fetching flight segments from downtown - {}", flightMapping.size());

                List<DefaultRecord.FlightItemResponse> flights = new ArrayList<>(flightMapping.values());

                this.airlinesAirMap = new HashMap<>();

                Map<Double, DefaultRecord.MoneyWithRate> pricesCalculated = new HashMap<>();
                flights.forEach(flight -> flight.getOffers().forEach(offer -> {
                    //We will process the logoPath to arrival and departure flight
                    updateLogoOnFlight(flight.getDeparture());
                    updateLogoOnFlight(flight.getArrival());

                    Double calculatedPrice = (offer.getPrice().pricing_options().agent_cash().agency_cash_payment() - offer.getPrice().airline_taxes());

                    DefaultRecord.MoneyWithRate moneyWithRate = null;
                    if (pricesCalculated.containsKey(calculatedPrice)) {
                        moneyWithRate = pricesCalculated.get(calculatedPrice);
                    } else {
                        moneyWithRate = calculateFinalPrice(companyCom, companyuserCou, offer);
                        pricesCalculated.put(calculatedPrice, moneyWithRate);
                    }

                    offer.setMoney(moneyWithRate);
                    offer.setPrice(null);
                }));

                flightResponse = new DefaultRecord.FlightResponse(flights);
            }
        }

        return flightResponse;
    }

    private void updateLogoOnFlight(List<DefaultRecord.FlightSegment> flightSegments) {
        flightSegments.forEach(flightSegment -> {
            AirlinesAir airlinesAir = null;
            if (airlinesAirMap.containsKey(flightSegment.marketing_carrier().getIata()))
                airlinesAir = airlinesAirMap.get(flightSegment.marketing_carrier().getIata());
            else {
                airlinesAir = airlinesAirRepository.findByIata(flightSegment.marketing_carrier().getIata());
                if (airlinesAir != null)
                    airlinesAirMap.put(flightSegment.marketing_carrier().getIata(), airlinesAir);
            }

            if (airlinesAir != null)
                flightSegment.marketing_carrier().setLogo_path(airlinesAir.getAirLogopath());
        });
    }

    private DefaultRecord.MoneyWithRate calculateFinalPrice(CompanyCom companyCom, CompanyuserCou companyuserCou,
                                                            DefaultRecord.Offer offer) {

        CompanyCom companyToProcessCalculation = new CompanyCom(new CompanyComId(companyCom.getId().getComId(),
                companyCom.getId().getComSequence()));
        if (companyuserCou != null) {
            companyToProcessCalculation = companyuserCou.getCompanyCom();
            calculatePrice.setUserId(companyuserCou.getId().getCouId());
        }

        calculatePrice.setProductType(Constants.PRODUCT_TYPE.FLIGHT);
        calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

        //The total price must be the price inside pricing_option.agent_cash - airline_taxes
        calculatePrice.setNet(new Money(null,
                offer.getPrice().currency_code(),
                (offer.getPrice().pricing_options().agent_cash().agency_cash_payment() - offer.getPrice().airline_taxes())));
        calculatePrice.calculate();

        return new DefaultRecord.MoneyWithRate(
                calculatePrice.getCalculatedPrice().getId(),
                calculatePrice.getCalculatedPrice().getSales().getCurrency(),
                offer.getPrice().airline_taxes(),
                calculatePrice.getCalculatedPrice().getSales().getAmount()
        );
    }

    private List<DefaultRecord.FlightSegment> createFlightSegment(List<Integer> segments, List<DefaultRecord.FlightSegment> flightSegments) {
        List<DefaultRecord.FlightSegment> flightSegmentList = new ArrayList<>();
        segments.forEach(segment -> flightSegmentList.add(flightSegments.get(segment)));

        return flightSegmentList;
    }

    @Override
    public void details(DefaultRecord.AirRequest airRequest) {

    }

    @Override
    public void booking(DefaultRecord.AirRequest airRequest) {

    }

    @Override
    public void cancel(DefaultRecord.AirRequest airRequest) {

    }
}
