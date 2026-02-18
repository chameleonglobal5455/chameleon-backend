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
public class OneClicketCountryThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.Country>> {

    private String url;
    private List<DefaultRecord.Country> countries;

    public OneClicketCountryThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.countries = new ArrayList<>();
    }

    @Override
    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader();
            ResponseEntity<DefaultRecord.ListCountryOneclicketResponse> responseCountries = makeRequest(url, headers, DefaultRecord.ListCountryOneclicketResponse.class, HttpMethod.GET);
            List<DefaultRecord.CountryOneClickedResponse> responseContries = new ArrayList<>();
            if (responseCountries != null && responseCountries.getStatusCode().is2xxSuccessful() &&
                    responseCountries.getBody() != null &&
                    responseCountries.getBody().data() != null &&
                    !responseCountries.getBody().data().isEmpty())
                responseContries.addAll(responseCountries.getBody().data());

            if (responseContries != null && !responseContries.isEmpty())
                responseContries.forEach(responseCountry -> countries.add(factoryCountry(responseCountry)));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DefaultRecord.Country> call() throws Exception {
        run();
        if (countries != null && !countries.isEmpty()) {
            return countries;
        }
        return null;
    }

    private DefaultRecord.Country factoryCountry(DefaultRecord.CountryOneClickedResponse countryOneClickedResponse) {
        return new DefaultRecord.Country(countryOneClickedResponse.id(), countryOneClickedResponse.iso_code_2(), countryOneClickedResponse.name());
    }

}
