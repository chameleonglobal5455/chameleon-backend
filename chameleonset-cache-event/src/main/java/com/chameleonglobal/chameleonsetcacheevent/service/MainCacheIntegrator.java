package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyuserCou;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Event;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.EventTicket;
import com.chameleonglobal.chameleonsetcacheevent.repository.CompanyintegratorCinRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.UUID;

@Service
public abstract class MainCacheIntegrator {
    Logger logger = LoggerFactory.getLogger(MainCacheIntegrator.class);

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String oauth2URL = "http://107.155.67.106:8080/realms/sandbox";
    @Value("${spring.key.client-id-internal-oauth}")
    private String clientIdInternalOauth = "api-sandbox";
    @Value("${spring.key.username-internal-oauth}")
    private String usernameInternalOauth = "chameleon-internal";
    @Value("${spring.key.password-internal-oauth}")
    private String passwordInternalOauth = "7xMbTaS$W19h";

    protected String token;

    protected String companyId;
    protected String integratorId;

    protected String supplierHubId;

    protected UUID companyIntegrator;

    public abstract void cacheCountry() throws Exception;

    public abstract void cacheCompetition() throws Exception;

    public abstract void cacheTeam() throws Exception;

    public abstract void cacheVenue(boolean loadWithoutSearch) throws Exception;

    public abstract void cacheProducts() throws Exception;

    public abstract void loadToRedis() throws Exception;

    public abstract Event productInfo(Event eventCache, String ipAddress) throws Exception;

    public abstract void cacheDelivery() throws Exception;

    public abstract void cacheTicketCategory() throws Exception;

    public abstract EventTicket eventTicket(String companyId, String currencyNet, Event event,
            CompanyuserCou companyuserCou) throws Exception;

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    protected CompanyintegratorCin companyintegratorCin;

    public MainCacheIntegrator(CompanyintegratorCinRepository companyintegratorCinRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    protected String returnKeyCloakToken() {
        try {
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

            ResponseEntity<DefaultRecord.TokenAccess> response = restTemplate1.exchange(
                    this.oauth2URL + "/protocol/openid-connect/token",
                    HttpMethod.POST,
                    entity,
                    DefaultRecord.TokenAccess.class);

            if (response.getBody() != null) {
                DefaultRecord.TokenAccess tokenAccess = response.getBody();
                this.token = "Bearer " + tokenAccess.access_token();
                return "Bearer " + tokenAccess.access_token();
            }
        } catch (Exception e) {
            logger.warn("Could not get token from Keycloak ({}). Continuing without it.", e.getMessage());
        }

        return "";
    }

    protected HttpEntity createEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        return new HttpEntity(headers);
    }

    protected void loadCompanyIntegrator() throws Exception {
        if ((companyId != null) && (supplierHubId != null)) {
            this.companyintegratorCin = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId),
                    this.supplierHubId);
            if (companyintegratorCin == null)
                throw new Exception("companyintegratorCin not found!");
        }
    }
}
