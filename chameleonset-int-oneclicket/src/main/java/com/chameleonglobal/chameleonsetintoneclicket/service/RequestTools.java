package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Constants;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetintoneclicket.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class RequestTools {

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    @Setter
    @Getter
    private DefaultRecord.ConnectionParameters connectionParameters;

    @Setter
    private RestTemplate restTemplate;

    @Setter
    private String companyId;

    public RequestTools(CompanyintegratorCinRepository companyintegratorCinRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    protected HttpHeaders buildHttpHeader() throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("API-KEY", connectionParameters.apiKey());

        return headers;
    }

    public <T> ResponseEntity<T> makeRequest(String url, HttpHeaders headers, Class<T> responseType, HttpMethod httpMethod) {

        return restTemplate.exchange(
                url,
                httpMethod,
                buildHttpEntity(headers),
                responseType
        );
    }

    private <T> HttpEntity<T> buildHttpEntity(T entity, HttpHeaders headers) {
        return new HttpEntity<>(entity, headers);
    }

    private <T> HttpEntity<T> buildHttpEntity(HttpHeaders headers) {
        return new HttpEntity<>(headers);
    }

}
