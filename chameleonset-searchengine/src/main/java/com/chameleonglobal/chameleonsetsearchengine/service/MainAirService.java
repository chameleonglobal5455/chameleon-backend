package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public abstract class MainAirService {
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

    public abstract DefaultRecord.FlightResponse search(DefaultRecord.AirRequest airRequest);

    public abstract void details(DefaultRecord.AirRequest airRequest);

    public abstract void booking(DefaultRecord.AirRequest airRequest);

    public abstract void cancel(DefaultRecord.AirRequest airRequest);
}
