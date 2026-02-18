package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
public class OneCicketTeamsThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.IdAndName>> {

    private String url;
    private List<DefaultRecord.IdAndName> teams;

    public OneCicketTeamsThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId,DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.teams = new ArrayList<>();
    }

    @Override
    public void run() {
        HttpHeaders headers = null;
        try {
            ResponseEntity<DefaultRecord.IdAndNameResponse> responseTeamsAPI = null;
            headers = buildHttpHeader();
            responseTeamsAPI = makeRequest(url, headers, DefaultRecord.IdAndNameResponse.class, HttpMethod.GET);

            if (responseTeamsAPI != null && responseTeamsAPI.getStatusCode().is2xxSuccessful() &&
                    responseTeamsAPI.getBody() != null &&
                    responseTeamsAPI.getBody().data() != null &&
                    !responseTeamsAPI.getBody().data().isEmpty())
                teams.addAll(responseTeamsAPI.getBody().data());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<DefaultRecord.IdAndName> call() throws Exception {
        run();
        if(teams != null && !teams.isEmpty()) {
            return teams;
        }
        return null;
    }
}
