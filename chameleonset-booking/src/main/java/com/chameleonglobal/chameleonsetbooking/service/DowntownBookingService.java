package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.chameleonglobal.chameleonsetbooking.exception.ChameleonException;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyuserCouRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
public class DowntownBookingService extends MainBookingServiceIntegration {
    @Value("${spring.key.downtown}")
    private String downtownURL = "http://chameleonset-int-downtown/downtown/v1";

    private final RestTemplate restTemplate;

    protected DowntownBookingService(CompanyintegratorCinRepository companyintegratorCinRepository, CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, WebClient.Builder webClientBuilder, RestTemplate restTemplate) {
        super(companyintegratorCinRepository, companyComRepository, companyuserCouRepository, webClientBuilder);
        this.restTemplate = restTemplate;
    }

    @Override
    public DefaultRecord.OrderBooking createRequest(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis) {
        return null;
    }

    @Override
    public BookingeventBev makeBookingEvent(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments, TransferItemAvail transferItemAvail, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments, DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception {
        return null;
    }

    @Override
    public BookingflightBfl makeBookingFlight(UUID companyId, String comments,
                                              DefaultRecord.FlightBookingSetRequest flightBookingSetRequest,
                                              CalculatedPrice calculatedPrice) {
        BookingflightBfl bookingflightBfl = null;
        StringBuilder requestAPI = new StringBuilder();
        StringBuilder responseAPI = new StringBuilder();

        returnKeyCloakToken();

        //We need to process the first step inside booking downtown process
        DefaultRecord.PreliminaryBookRequest preliminaryBookRequest = new DefaultRecord.PreliminaryBookRequest(
                flightBookingSetRequest.flightRequest().getOffer().getDigest(), false, companyId.toString());

        requestAPI.append("--PreliminaryBookRequest--\n")
                .append(LibraryCommons.returnJsonByRequest(preliminaryBookRequest))
                .append("\n");

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.PreliminaryBookingResponse preliminaryBookingResponse = restTemplate.exchange(
                downtownURL + "/preliminary_booking?company-id=" + companyId,
                HttpMethod.POST,
                new HttpEntity<>(preliminaryBookRequest, headers),
                DefaultRecord.PreliminaryBookingResponse.class
        ).getBody();

        responseAPI.append("--PreliminaryBookingResponse--\n")
                .append(LibraryCommons.returnJsonByRequest(preliminaryBookingResponse))
                .append("\n");

        if (preliminaryBookingResponse != null) {
            //Now we need to process the booking as returned by preliminary
            if (!CollectionUtils.isEmpty(preliminaryBookingResponse.offers())) {
                DefaultRecord.OfferPreliminaryBooking offer = preliminaryBookingResponse.offers().getFirst();

                String digestToBook = offer.digest();
                BigDecimal agentCashPayment = offer.price().pricing_options().agent_cash().agency_cash_payment();

                DefaultRecord.FlightBookingRequest flightBookingRequest = createBookingRequest(digestToBook,
                        agentCashPayment, companyId.toString(), flightBookingSetRequest);

                requestAPI.append("--FlightBookingRequest--\n")
                        .append(LibraryCommons.returnJsonByRequest(flightBookingRequest))
                        .append("\n");

                try {
                    DefaultRecord.DowntownBooking downtownBooking = restTemplate.exchange(
                            downtownURL + "/booking?company-id=" + companyId,
                            HttpMethod.POST,
                            new HttpEntity<>(flightBookingRequest, headers),
                            DefaultRecord.DowntownBooking.class
                    ).getBody();
                    responseAPI.append("--DowntownBooking--\n")
                            .append(LibraryCommons.returnJsonByRequest(downtownBooking))
                            .append("\n");

                    if (downtownBooking != null) {
                        log.info("booking downtown booking: {}", downtownBooking);

                        bookingflightBfl = createbookingflightBfl(downtownBooking, flightBookingSetRequest,
                                comments, requestAPI, responseAPI, calculatedPrice);
                    }
                } catch (HttpStatusCodeException ex) {
                    String responseBody = ex.getResponseBodyAsString();
                    HttpStatusCode statusCode = ex.getStatusCode();
                    throw new ChameleonException(statusCode, "Error on Downtown API: " + responseBody);

                } catch (Exception ex) {
                    // Erro genérico
                    throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Error : " + ex.getMessage());
                }

            }
        }

        return bookingflightBfl;
    }

    @Override
    public BookinghotelBkh makeBookingHotel(UUID companyId, String comments, Hotel hotel, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingHotel(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingTransfer(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingDailyTour(String hotelId) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingEvent(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingFlight(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        returnKeyCloakToken();
        StringBuilder responseAPI = new StringBuilder();
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        try {
            DefaultRecord.CancelBooking downtownBookingCancel = restTemplate.exchange(
                    downtownURL + "/cancel",
                    HttpMethod.DELETE,
                    new HttpEntity<>(cancelBookingRequest, headers),
                    DefaultRecord.CancelBooking.class
            ).getBody();

            responseAPI.append("--CancelDowntownBooking--\n")
                    .append(LibraryCommons.returnJsonByRequest(downtownBookingCancel))
                    .append("\n");

            if (downtownBookingCancel != null) {
                log.info("booking downtown booking: {}", downtownBookingCancel);
                return downtownBookingCancel;

            } else {
                throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking flight Not cancelled");
            }
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Not cancelled");
        }
    }

    private BookingflightBfl createbookingflightBfl(DefaultRecord.DowntownBooking downtownBooking,
                                                    DefaultRecord.FlightBookingSetRequest flightBookingSetRequest,
                                                    String comments, StringBuilder requestAPI, StringBuilder responseAPI,
                                                    CalculatedPrice calculatedPrice) {
        CompanyintegratorCin cinIntegrator = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId),
                Constants.INTEGRATOR.DOWNTOWNTRAVEL.code);

        BookingflightBfl bookingflightBfl = new BookingflightBfl();
        bookingflightBfl.setId(new BookingflightBflId(null, UUID.randomUUID()));
        bookingflightBfl.setBflBooking(null);
        bookingflightBfl.setBflSequence(0);
        bookingflightBfl.setBflCreate(LocalDate.now());
        bookingflightBfl.setBflIntegrator(new CompanyintegratorCin(cinIntegrator.getId()));
        bookingflightBfl.setBflIntegratorOrder(downtownBooking.booking_records().getFirst().id());
        bookingflightBfl.setBflRecordLocator(downtownBooking.booking_records().getFirst().record_locator());
        bookingflightBfl.setBflStatus(Constants.BOOKING_STATUS.CONFIRMED.codeToSave);
        bookingflightBfl.setBflCurrency(calculatedPrice.getSales().getCurrency());
        bookingflightBfl.setBflAmount(calculatedPrice.getSales().getAmount());
        bookingflightBfl.setBflRefund(downtownBooking.booking_records().getFirst().can_refund());
        bookingflightBfl.setBflComment(comments);
        bookingflightBfl.setBflCarrier(downtownBooking.validating_carrier().iata());
        bookingflightBfl.setBflCarrierName(downtownBooking.validating_carrier().name());
        bookingflightBfl.setBflRequestapi(requestAPI.toString());
        bookingflightBfl.setBflResponseapi(responseAPI.toString());

        //Create the FareBase
        bookingflightBfl.setBookingflightfarebasesBffs(new HashSet<>());

        //Flight Segments
        bookingflightBfl.setBookingflightsegmentBfs(new HashSet<>());
        AtomicInteger indexFlight = new AtomicInteger(0);

        downtownBooking.booking_records().getFirst().flights().forEach(flight -> {

            AtomicInteger indexFlightSegment = new AtomicInteger(0);
            flight.segments().forEach(segment -> {
                BookingflightsegmentBf bookingflightsegmentBf = new BookingflightsegmentBf();
                bookingflightsegmentBf.setId(new BookingflightsegmentBfId(
                        bookingflightBfl.getId().getBflBooking(),
                        bookingflightBfl.getId().getBflId(),
                        indexFlight.get(),
                        indexFlightSegment.get()
                ));
                bookingflightsegmentBf.setBfsDepartureCity(segment.departure_point().city());
                bookingflightsegmentBf.setBfsDepartureIata(segment.departure_point().iata());
                bookingflightsegmentBf.setBfsDepartureDate(OffsetDateTime.parse(segment.departure_point().timestamp()).toLocalDateTime());
                bookingflightsegmentBf.setBfsDepartureTerminal(segment.departure_point().terminal());
                bookingflightsegmentBf.setBfsConfirmationNumber("");
                bookingflightsegmentBf.setBfsArrivalCity(segment.arrival_point().city());
                bookingflightsegmentBf.setBfsArrivalIata(segment.arrival_point().iata());
                bookingflightsegmentBf.setBfsArrivalDate(OffsetDateTime.parse(segment.arrival_point().timestamp()).toLocalDateTime());
                bookingflightsegmentBf.setBfsArrivalTerminal(segment.arrival_point().terminal());
                bookingflightsegmentBf.setBfsBookingClass(segment.booking_class());
                bookingflightsegmentBf.setBfsCabin(segment.cabin());
                bookingflightsegmentBf.setBfsVehicleCode(segment.vehicle().code());
                bookingflightsegmentBf.setBfsVehicleName(segment.vehicle().name() != null ? segment.vehicle().name() : "--");
                bookingflightsegmentBf.setBfsBaggageAdtQtd(!CollectionUtils.isEmpty(segment.baggage().adult()) ?
                        segment.baggage().adult().getFirst().amount().intValue() : null);
                bookingflightsegmentBf.setBfsBaggageAdtUnit(!CollectionUtils.isEmpty(segment.baggage().adult()) ?
                        segment.baggage().adult().getFirst().unit() : null);
                bookingflightsegmentBf.setBfsBaggageChdQtd(!CollectionUtils.isEmpty(segment.baggage().child()) ?
                        segment.baggage().child().getFirst().amount().intValue() : null);
                bookingflightsegmentBf.setBfsBaggageChdUnit(!CollectionUtils.isEmpty(segment.baggage().child()) ?
                        segment.baggage().child().getFirst().unit() : null);
                bookingflightsegmentBf.setBfsBaggageInfQtd(!CollectionUtils.isEmpty(segment.baggage().infant()) ?
                        segment.baggage().infant().getFirst().amount().intValue() : null);
                bookingflightsegmentBf.setBfsBaggageInfUnit(!CollectionUtils.isEmpty(segment.baggage().infant()) ?
                        segment.baggage().infant().getFirst().unit() : null);
                bookingflightsegmentBf.setBfsFlightCode(segment.flight_code());
                bookingflightsegmentBf.setBfsMarketingCarrierIata(segment.marketing_carrier().iata());
                bookingflightsegmentBf.setBfsMarketingCarrierName(segment.marketing_carrier().name());
                bookingflightsegmentBf.setBfsFareBases(null);

                bookingflightBfl.getBookingflightsegmentBfs().add(bookingflightsegmentBf);

                indexFlightSegment.getAndIncrement();
            });

            indexFlight.getAndIncrement();
        });

        //Guests
        bookingflightBfl.setBookingflightguestBfgs(new HashSet<>());
        flightBookingSetRequest.guests().forEach(guest -> {
            BookingflightguestBfg bookingflightguestBfg = new BookingflightguestBfg();
            bookingflightguestBfg.setId(new BookingflightguestBfgId(
                    bookingflightBfl.getId().getBflBooking(),
                    bookingflightBfl.getId().getBflId(),
                    bookingflightBfl.getBookingflightguestBfgs().size()
            ));
            bookingflightguestBfg.setBookingflightBfl(new BookingflightBfl(
                    new BookingflightBflId(
                            bookingflightBfl.getId().getBflBooking(),
                            bookingflightBfl.getId().getBflId()
                    )
            ));
            bookingflightguestBfg.setBfgName(guest.firstName());
            bookingflightguestBfg.setBfgMidlename(guest.middleName());
            bookingflightguestBfg.setBfgSurname(guest.lastName());
            bookingflightguestBfg.setBfgNationality(guest.nationality());
            bookingflightguestBfg.setBfgBirthdate(guest.birthDay());
            bookingflightguestBfg.setBfgEmail(guest.email());
            bookingflightguestBfg.setBfgPhone(guest.phone());

            bookingflightBfl.getBookingflightguestBfgs().add(bookingflightguestBfg);
        });

        createBookingFlightPrice(calculatedPrice, bookingflightBfl);

        return bookingflightBfl;
    }

    private void createBookingFlightPrice(CalculatedPrice calculatedPrice, BookingflightBfl bookingflightBfl) {
        if (bookingflightBfl.getBookingflightpriceBfps() == null)
            bookingflightBfl.setBookingflightpriceBfps(new HashSet<>());

        loadAllComposition(calculatedPrice);

        //We need to add all calculated price inside the system;
        //Integrator -> Company
        BookingflightpriceBfp bfpIntegratorToCompany = createBookingflightpriceBfp(bookingflightBfl.getId().getBflId(), 0);
        bfpIntegratorToCompany.setBfpIntegratorfrom(bookingflightBfl.getBflIntegrator());
        bfpIntegratorToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bfpIntegratorToCompany.setBfpCurrencyNet(calculatedPrice.getNet().getCurrency());
        bfpIntegratorToCompany.setBfpNet(calculatedPrice.getNet().getAmount());
        if (calculatedPrice.getRate() > 0.0)
            bfpIntegratorToCompany.setBfpRate(calculatedPrice.getRate());
        bfpIntegratorToCompany.setBfpCurrencysales(calculatedPrice.getSales().getCurrency());
        bfpIntegratorToCompany.setBfpSales(bfpIntegratorToCompany.getBfpNet() * bfpIntegratorToCompany.getBfpRate());
        bookingflightBfl.getBookingflightpriceBfps().add(bfpIntegratorToCompany);

        //Company -> Company
        BookingflightpriceBfp bfpCompanyToCompany = createBookingflightpriceBfp(bookingflightBfl.getId().getBflId(), 1);
        bfpCompanyToCompany.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bfpCompanyToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bfpCompanyToCompany.setBfpCurrencyNet(calculatedPrice.getSales().getCurrency());
        bfpCompanyToCompany.setBfpNet(bfpIntegratorToCompany.getBfpSales());
        if (compCompanyMarkup != null) {
            bfpCompanyToCompany.setBfpMkpType(compCompanyMarkup.getPercent_or_amount());
            bfpCompanyToCompany.setBfpMkpValue(compCompanyMarkup.getConfig_value());
            bfpCompanyToCompany.setBfpMkpCalculated(compCompanyMarkup.getAmount());
        }
        if (compCompanyCommission != null) {
            bfpCompanyToCompany.setBfpCommType(compCompanyCommission.getPercent_or_amount());
            bfpCompanyToCompany.setBfpCommValue(compCompanyCommission.getConfig_value());
            bfpCompanyToCompany.setBfpCommCalculated(compCompanyCommission.getAmount());
        }
        bfpCompanyToCompany.setBfpCurrencysales(bfpIntegratorToCompany.getBfpCurrencysales());
        bfpCompanyToCompany.setBfpSales(bfpCompanyToCompany.getBfpNet() + bfpCompanyToCompany.getBfpMkpCalculated() + bfpCompanyToCompany.getBfpCommCalculated());
        bookingflightBfl.getBookingflightpriceBfps().add(bfpCompanyToCompany);

        //Company -> User Logged
        BookingflightpriceBfp bfpCompanyToCompanyUser = createBookingflightpriceBfp(bookingflightBfl.getId().getBflId(), 2);
        bfpCompanyToCompanyUser.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bfpCompanyToCompanyUser.setCompanyuserCouTo(new CompanyuserCou(new CompanyuserCouId(UUID.fromString(this.companyId), 0, UUID.fromString(this.userId))));
        bfpCompanyToCompanyUser.setBfpCurrencyNet(bfpCompanyToCompany.getBfpCurrencysales());
        bfpCompanyToCompanyUser.setBfpNet(bfpCompanyToCompany.getBfpSales());
        if (compCommissionUser != null) {
            bfpCompanyToCompanyUser.setBfpCommType(compCommissionUser.getPercent_or_amount());
            bfpCompanyToCompanyUser.setBfpCommValue(compCommissionUser.getConfig_value());
            bfpCompanyToCompanyUser.setBfpCommCalculated(compCommissionUser.getAmount());
        }
        bfpCompanyToCompanyUser.setBfpCurrencysales(bfpCompanyToCompany.getBfpCurrencysales());
        bfpCompanyToCompanyUser.setBfpSales(bfpCompanyToCompanyUser.getBfpNet() + bfpCompanyToCompanyUser.getBfpCommCalculated());
        bookingflightBfl.getBookingflightpriceBfps().add(bfpCompanyToCompanyUser);
    }

    private BookingflightpriceBfp createBookingflightpriceBfp(UUID bflId, Integer bepSequence) {
        BookingflightpriceBfp bookingflightpriceBfp = new BookingflightpriceBfp(new BookingflightpriceBfpId(null, bflId, bepSequence));
        bookingflightpriceBfp.setBfpRate(1.0);
        bookingflightpriceBfp.setBfpMkpType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingflightpriceBfp.setBfpMkpValue(0.0);
        bookingflightpriceBfp.setBfpMkpCalculated(0.0);
        bookingflightpriceBfp.setBfpCommType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingflightpriceBfp.setBfpCommValue(0.0);
        bookingflightpriceBfp.setBfpCommCalculated(0.0);

        return bookingflightpriceBfp;
    }

    public DefaultRecord.FlightBookingRequest createBookingRequest(String digest, BigDecimal agentCashPayment, String companyId,
                                                                   DefaultRecord.FlightBookingSetRequest flightBookingSetRequest) {
        List<DefaultRecord.PassengerBooking> passengers = new ArrayList<>();
        final String[] phone = {null};
        flightBookingSetRequest.guests().forEach(guest -> {
            if ((!StringUtils.hasText(phone[0])) && (StringUtils.hasText(guest.phone())))
                phone[0] = guest.phone();

            passengers.add(new DefaultRecord.PassengerBooking(
                    new DefaultRecord.AdultBooking(
                            guest.birthDay() != null ? guest.birthDay().toString() : null,
                            guest.firstName(),
                            guest.lastName(),
                            guest.middleName(),
                            guest.nationality(),
                            "male"
                    )
            ));
        });

        if (StringUtils.hasText(phone[0]))
            phone[0] = "+14045675984";

        return new DefaultRecord.FlightBookingRequest(
                digest,
                agentCashPayment,
                passengers,
                "agent_cash",
                phone[0],
                companyId
        );
    }

}
