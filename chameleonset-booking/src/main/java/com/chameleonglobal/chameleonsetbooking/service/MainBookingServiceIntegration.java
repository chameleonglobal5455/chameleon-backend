package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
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
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public abstract class MainBookingServiceIntegration {
    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String oauth2URL = "http://107.155.67.106:8080/realms/sandbox";
    @Value("${spring.key.client-id-internal-oauth}")
    private String clientIdInternalOauth = "api-sandbox";
    @Value("${spring.key.username-internal-oauth}")
    private String usernameInternalOauth = "chameleon-internal";
    @Value("${spring.key.password-internal-oauth}")
    private String passwordInternalOauth = "7xMbTaS$W19h";

    protected DefaultRecord.ChameleonConnectionParameters chameleonConnectionParameters;
    protected String token;
    protected String companyId;
    protected String userId;
    protected String supplierHubId;
    protected CompanyintegratorCin companyintegratorCin;
    protected CompanyCom companyCom;
    protected CompanyuserCou companyuserCou;
    protected WebClient webClient;

    final CompanyintegratorCinRepository companyintegratorCinRepository;
    final CompanyComRepository companyComRepository;
    final CompanyuserCouRepository companyuserCouRepository;
    protected final WebClient.Builder webClientBuilder;

    protected CalculatedPrice.Composition compCompanyMarkup;
    protected CalculatedPrice.Composition compCompanyCommission;
    protected CalculatedPrice.Composition compCommissionUser;

    protected MainBookingServiceIntegration(CompanyintegratorCinRepository companyintegratorCinRepository, CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, WebClient.Builder webClientBuilder) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.companyComRepository = companyComRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.webClientBuilder = webClientBuilder;
    }

    public abstract DefaultRecord.OrderBooking createRequest(String comments,
                                                             DefaultRecord.EventBooking eventBooking,
                                                             Event eventRedis);

    public abstract BookingeventBev makeBookingEvent(String comments, DefaultRecord.EventBooking eventBooking,
                                                     Event eventRedis, CalculatedPrice calculatedPrice);

    public abstract BookingflightBfl makeBookingFlight(UUID companyId, String comments,
                                                       DefaultRecord.FlightBookingSetRequest flightBookingSetRequest,
                                                       CalculatedPrice calculatedPrice);

    public abstract BookinghotelBkh makeBookingHotel(UUID companyId, String comments,
                                                     Hotel hotel, CalculatedPrice calculatedPrice);

    public abstract List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments,
                                                                 TransferItemAvail transferItemAvail, CalculatedPrice calculatedPrice) throws Exception;

    public abstract List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments,
                                                                DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception;

    public abstract DefaultRecord.CancelBooking cancelBookingFlight(DefaultRecord.CancelBookingRequest cancelBookingRequest);

    public abstract CancelBookingRS cancelBookingHotel(String hotelId);

    public abstract CancelBookingRS cancelBookingTransfer(String hotelId);

    public abstract CancelBookingRS cancelBookingDailyTour(String hotelId);

    public abstract DefaultRecord.CancelBooking cancelBookingEvent(DefaultRecord.CancelBookingRequest cancelBookingRequest);




    protected String returnKeyCloakToken() {
        RestTemplate restTemplate1 = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", this.clientIdInternalOauth);
        map.add("username", this.usernameInternalOauth);
        map.add("password", this.passwordInternalOauth);
        map.add("scope", "openid");
        map.add("grant_type", "password");

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

        ResponseEntity<DefaultRecord.TokenAccess> response =
                restTemplate1.exchange(this.oauth2URL + "/protocol/openid-connect/token",
                        HttpMethod.POST,
                        entity,
                        DefaultRecord.TokenAccess.class);

        if (response.getBody() != null) {
            DefaultRecord.TokenAccess tokenAccess = response.getBody();
            this.token = "Bearer " + tokenAccess.access_token();
            return "Bearer " + tokenAccess.access_token();
        }

        return "";
    }

    protected void loadCompanyIntegrator() throws Exception {
        if ((companyId != null) && (supplierHubId != null)) {
            this.companyintegratorCin = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId), this.supplierHubId);
            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatusCode.valueOf(409), "CompanyintegratorCin not found!");
        }
    }

    protected void loadConnectionParameters() {
        if (this.chameleonConnectionParameters == null) {
            CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findByComId(
                    UUID.fromString(this.companyId), this.supplierHubId);

            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream().filter(companyintegratorparamCip -> {
                        return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                    })
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Params not informed to environment: " + this.ENVIRONMENT);

            CompanyintegratorparamCip cipUsername = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("USERNAME"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cepPassword = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("PASSWORD"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cepURL = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("URL"))
                    .findFirst().orElse(null);

            if (cipUsername == null || cepPassword == null || cepURL == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "One or more connection parameters not informed");

            this.chameleonConnectionParameters = new DefaultRecord.ChameleonConnectionParameters(
                    cipUsername.getId().getCipValue(), cepPassword.getId().getCipValue(), cepURL.getId().getCipValue()
            );
        }
    }

    private void makeWebClient() {
        this.webClient = webClientBuilder
                .baseUrl(this.chameleonConnectionParameters.URL())
                .exchangeStrategies(ExchangeStrategies.builder()
                        .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(Integer.MAX_VALUE)) // ~2 GB
                        .build())
                .build();
    }

    private void loadCompanyAndUser() {
        this.companyCom = this.companyComRepository.findByCompanyCom(UUID.fromString(this.companyId), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        if (this.userId != null) {
            companyuserCou = this.companyuserCouRepository.findByCouId(UUID.fromString(userId));
            if (companyuserCou == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "User not found.");
        } else {
            companyuserCou = null;
        }
    }

    protected void loadAllConfig() throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        makeWebClient();

        loadCompanyAndUser();
    }

    protected void loadAllComposition(CalculatedPrice calculatedPrice) {
        this.compCompanyMarkup = calculatedPrice.getCompositions().stream()
                .filter(composition -> composition.getType().equals(Constants.CALCULATED_TYPE.MARKUP.code))
                .findFirst().orElse(null);

        this.compCompanyCommission = calculatedPrice.getCompositions().stream()
                .filter(composition -> composition.getType().equals(Constants.CALCULATED_TYPE.COMMISSION.code))
                .findFirst().orElse(null);

        this.compCommissionUser = calculatedPrice.getCompositions().stream()
                .filter(composition -> composition.getType().equals(Constants.CALCULATED_TYPE.COMMISSION_USER.code))
                .findFirst().orElse(null);
    }
}
