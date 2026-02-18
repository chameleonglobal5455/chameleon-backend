package com.chameleonglobal.chameleonintdowntown.service;

import com.chameleonglobal.chameleonintdowntown.domain.dto.Constants;
import com.chameleonglobal.chameleonintdowntown.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonintdowntown.domain.model.CompanyCom;
import com.chameleonglobal.chameleonintdowntown.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonintdowntown.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonintdowntown.exception.ChameleonException;
import com.chameleonglobal.chameleonintdowntown.repository.CompanyComRepository;
import com.chameleonglobal.chameleonintdowntown.repository.CompanyintegratorCinRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class DowntownTravelService {

    @Autowired
    private WebClient webClient;
    private DefaultRecord.ConnectionParameters connectionParameters;
    static final Logger logger = LoggerFactory.getLogger(DowntownTravelService.class);
    private final CompanyComRepository companyComRepository;
    private final CompanyintegratorCinRepository companyintegratorCinRepository;

    public DowntownTravelService(CompanyComRepository companyComRepository, CompanyintegratorCinRepository companyintegratorCinRepository, WebClient webClient) {
        this.companyComRepository = companyComRepository;
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    public boolean isDowntownConfigured(String companyId) {
        List<CompanyCom> companyComs = null;
        if (StringUtils.hasText(companyId)) {
            companyComs = new ArrayList<>();
            companyComs.add(companyComRepository.findByCompanyCom(UUID.fromString(companyId), 0L));
        } else {
            companyComs = companyComRepository.findAllMasterCompanyAndEnabled();
        }

        if (!CollectionUtils.isEmpty(companyComs)) {
            for (CompanyCom companyCom : companyComs) {
                logger.info("Loading all parameter to {} - {}", companyCom.getId().getComId(), companyCom.getComName());

                if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
                    for (CompanyintegratorCin companyintegratorCin : companyCom.getCompanyintegratorCins()) {
                        if (companyintegratorCin.getCinEnabled() &&
                                Constants.INTEGRATOR.DOWNTOWNTRAVEL.code.equals(companyintegratorCin.getCinSupplierhubid())) {
                            return true;
                        }
                    }
                }
                logger.info("Final cache process to {} - {}", companyCom.getId().getComId(), companyCom.getComName());
            }
        }
        return false;
    }

    public void loadConnectionParameters(String companyId) throws Exception {
        if (isDowntownConfigured(companyId)) {
            if (this.connectionParameters == null) {
                CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findById(UUID.fromString(companyId), Constants.HUB_ID);

                if (companyintegratorCin == null)
                    throw new Exception("HubId not found!");

                if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                    throw new Exception("HubId Params not found!");

                Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips();

                if (CollectionUtils.isEmpty(companyintegratorparamCips))
                    throw new Exception("Params not informed to environment: ");

                CompanyintegratorparamCip cipENDPOINT = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.URL_TOKEN.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipCLIENTID = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.CLIENT_ID.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipCLIENTSECRET = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.CLIENT_SECRET.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipGRANTTYPE = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.GRANT_TYPE.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipUSERNAME = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.USERNAME.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipPASSWORD = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.PASSWORD.code))
                        .findFirst().orElse(null);
                CompanyintegratorparamCip cipURL = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.URL.code))
                        .findFirst().orElse(null);

                this.connectionParameters = new DefaultRecord.ConnectionParameters(
                        cipENDPOINT.getId().getCipValue(),
                        cipURL.getId().getCipValue(),
                        cipCLIENTID.getId().getCipValue(),
                        cipCLIENTSECRET.getId().getCipValue(),
                        cipGRANTTYPE.getId().getCipValue(),
                        cipUSERNAME.getId().getCipValue(),
                        cipPASSWORD.getId().getCipValue()
                );
            }
        }
    }

    public DefaultRecord.OAuthTokenResponse oauth(String companyId) {
        DefaultRecord.OAuthTokenResponse oauthTokenResponse = null;
        try {
            loadConnectionParameters(companyId);
            inserBaseUrlOnWebClientToken();

            if (this.connectionParameters != null) {
                oauthTokenResponse = webClient.post()
                        .uri("/oauth/token")
                        .headers(headers -> headers.setBasicAuth(connectionParameters.apiKey(), connectionParameters.clientSecret()))
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED) // Define o tipo de conteúdo
                        .body(BodyInserters.fromFormData("grant_type", connectionParameters.grant_type()) // Adiciona os parâmetros no corpo
                                .with("username", connectionParameters.username())
                                .with("password", connectionParameters.password()))
                        .retrieve()
                        .bodyToMono(DefaultRecord.OAuthTokenResponse.class)
                        .block();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return oauthTokenResponse;
    }

    public DefaultRecord.Offers search(String companyID, DefaultRecord.AirRequest airRequest) {
        logger.info("Search Request: {}", airRequest);

        DefaultRecord.OAuthTokenResponse oauth = oauth(companyID);
        DefaultRecord.Offers offers = null;
        try {
            if (oauth != null) {
                inserBaseUrlOnWebClient();
                offers = webClient.post()
                        .uri("/api/public/v2/search")
                        .headers(headers -> {
                            headers.setBearerAuth(oauth.access_token());
                            headers.set(HttpHeaders.ACCEPT, "*/*");
                        })
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(BodyInserters.fromValue(searchRequestBuild(airRequest)))
                        .retrieve()
                        .bodyToMono(DefaultRecord.Offers.class)
                        .block();
            }
        } catch (WebClientResponseException ex) {
            // Captura a mensagem da resposta da API externa
            String externalError = ex.getResponseBodyAsString();
            throw new ChameleonException(ex.getStatusCode(), "Erro da API externa: " + externalError);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno ao buscar ofertas: " + e.getMessage());
        }
        return offers;
    }

    public DefaultRecord.PreliminaryBookingResponse preliminaryBooking(String companyID, DefaultRecord.PreliminaryBookRequest preliminaryBookRequest) {
        logger.info("Preliminary Book Request: {}", preliminaryBookRequest);

        DefaultRecord.PreliminaryBookingResponse preliminaryBookResponse = null;
        DefaultRecord.OAuthTokenResponse oauth = oauth(companyID);
        try {
            inserBaseUrlOnWebClient();
            preliminaryBookResponse = webClient.post()
                    .uri("/api/public/v2/orders/preliminary")
                    .headers(headers -> {
                        headers.setBearerAuth(oauth.access_token());
                        headers.set(HttpHeaders.ACCEPT, "*/*");
                    })
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(preliminaryBookRequest))
                    .retrieve()
                    .bodyToMono(DefaultRecord.PreliminaryBookingResponse.class)
                    .block();

            logger.info("Preliminary Book Response: {}", preliminaryBookResponse);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return preliminaryBookResponse;
    }

    public DefaultRecord.Booking booking(String companyID, DefaultRecord.BookingRequest bookingRequest) {
        logger.info("Booking Request: {}", bookingRequest);

        DefaultRecord.Booking booking = null;
        DefaultRecord.OAuthTokenResponse oauth = oauth(companyID);
        try {
            inserBaseUrlOnWebClient();
            booking = webClient.post()
                    .uri("/api/public/v2/orders/booking")
                    .headers(headers -> {
                        headers.setBearerAuth(oauth.access_token());
                        headers.set(HttpHeaders.ACCEPT, "*/*");
                    })
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(bookingRequest))
                    .retrieve()
                    .bodyToMono(DefaultRecord.Booking.class)
                    .block();

            logger.info("Booking: {}", booking);
        } catch (WebClientResponseException ex) {
            String externalError = ex.getResponseBodyAsString();
            throw new ChameleonException(ex.getStatusCode(), "Error on Donwtown Api: " + externalError);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error on offers: " + e.getMessage());
        }

        return booking;
    }

    public DefaultRecord.CancelBooking cancel(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        DefaultRecord.CancelBooking cancelBooking = null;
        DefaultRecord.OAuthTokenResponse oauth = oauth(cancelBookingRequest.companyId());
        String cancelRequest = buildCancelRequest(cancelBookingRequest);
        try {
            inserBaseUrlOnWebClient();
            cancelBooking = webClient.post()
                    .uri(cancelRequest)
                    .headers(headers -> {
                        headers.setBearerAuth(oauth.access_token());
                        headers.set(HttpHeaders.ACCEPT, "*/*");
                    })
                    .contentType(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(DefaultRecord.CancelBooking.class)
                    .block();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cancelBooking;
    }

    private String buildCancelRequest(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        if (cancelBookingRequest != null)
            return "/api/public/v2/booking_records/" + cancelBookingRequest.bookingRecordId() + "/cancel";

        return null;
    }

    private DefaultRecord.SearchRequest searchRequestBuild(DefaultRecord.AirRequest airRequest) {

        return new DefaultRecord.SearchRequest(
                List.of("economy","premium","business"),
                "any",
                true,
                "any",
                buildPassengers(airRequest.passengers()),
                buildFlights(airRequest.flights()),
                List.of("amadeus")
        );
    }

    private DefaultRecord.Passengers buildPassengers(DefaultRecord.Guest passengers) {
        return new DefaultRecord.Passengers(passengers.adults(), passengers.children(), passengers.children());
    }

    public List<DefaultRecord.FlightRequest> buildFlights(List<DefaultRecord.FlightRequestSearch> flights) {

        List<DefaultRecord.FlightRequest> flightsRequest = new ArrayList<>();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        flights.forEach(flight -> flightsRequest.add(new DefaultRecord.FlightRequest(flight.date().format(dateFormat), flight.from(), flight.to())));

        return flightsRequest;
    }

    private void inserBaseUrlOnWebClient() {
        webClient = webClient.mutate().baseUrl(this.connectionParameters.url()).build();
    }

    private void inserBaseUrlOnWebClientToken() {
        webClient = webClient.mutate().baseUrl(this.connectionParameters.endPointToken()).build();
    }
}