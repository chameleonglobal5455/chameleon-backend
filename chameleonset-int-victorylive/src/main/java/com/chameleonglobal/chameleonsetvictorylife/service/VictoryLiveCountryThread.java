package com.chameleonglobal.chameleonsetvictorylife.service;

import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.concurrent.Callable;

public class VictoryLiveCountryThread extends RequestTools {
    private String url;
    private Set<DefaultRecord.Country> venuesCountry;
    private String signature;
    private String name;

    public VictoryLiveCountryThread(String name, CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.venuesCountry = new LinkedHashSet<>();
        this.signature = signature;
        this.name = name;
    }

    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader(signature);
            ResponseEntity<DefaultRecord.VenuesResponse> responseLocation = null;
            List<DefaultRecord.VenueVictoryLife> responseLocationList = new ArrayList<>();
            responseLocation = makeRequest(url, headers, DefaultRecord.VenuesResponse.class, HttpMethod.GET);

            if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                    responseLocation.getBody() != null &&
                    responseLocation.getBody().venues() != null &&
                    !responseLocation.getBody().venues().isEmpty())
                responseLocationList.addAll(responseLocation.getBody().venues());

            if (responseLocationList != null && !responseLocationList.isEmpty()) {
                Set<String> countryCodes = responseLocationList.stream().map(DefaultRecord.VenueVictoryLife::country_code).collect(java.util.stream.Collectors.toSet());
                int count = 1;
                for (String countryCode : countryCodes) {
                     venuesCountry.add(factoryCountry(count,countryCode));
                     count++;
                }
            }
        } catch (Exception e) {

        }
    }

    public Set<DefaultRecord.Country> call() throws Exception {
        run();
        if (venuesCountry != null && !venuesCountry.isEmpty()) {
            return venuesCountry;
        }
        return null;
    }

    private DefaultRecord.Country factoryCountry(int id, String countryCode) {
        return new DefaultRecord.Country(id, countryCode, null);
    }

    private List<DefaultRecord.Image> factoryImages(List<DefaultRecord.Version> versions) {
        List<DefaultRecord.Image> images = new ArrayList<>();
        versions.forEach(version -> images.add(factoryImage(version)));
        return images;
    }

    private DefaultRecord.Image factoryImage(DefaultRecord.Version version) {
        return new DefaultRecord.Image(version.name(), version.image_src());
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Set<DefaultRecord.Country> getVenuesCountry() {
        return venuesCountry;
    }

    public void setVenuesCountry(Set<DefaultRecord.Country> venuesCountry) {
        this.venuesCountry = venuesCountry;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}