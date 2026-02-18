package com.chameleonglobal.chameleonsetvictorylife.service;


import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class VictoryLiveVenueConfigurationThread extends RequestTools {
    private String url;
    private List<DefaultRecord.ConfigurationVenueResponse> venuesConfigurations;
    private String signature;

    public VictoryLiveVenueConfigurationThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.venuesConfigurations = new ArrayList<>();
        this.signature = signature;
    }


    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader(signature);
            ResponseEntity<DefaultRecord.ConfigurationVenueResponse> responseLocation = null;
            List<DefaultRecord.ConfigurationVenueResponse> responseLocationList = new ArrayList<>();
            responseLocation = makeRequest(url, headers, DefaultRecord.ConfigurationVenueResponse.class, HttpMethod.GET);

            if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                    responseLocation.getBody() != null &&
                    responseLocation.getBody() != null &&
                    !responseLocation.getBody().configurations().isEmpty())
                responseLocationList.add(responseLocation.getBody());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<DefaultRecord.ConfigurationVenueResponse> call() throws Exception {
        run();
        if (venuesConfigurations != null && !venuesConfigurations.isEmpty()) {
            return venuesConfigurations;
        }
        return null;
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.VenueVictoryLife venueVictoryLife, List<DefaultRecord.Country> countries) {
       DefaultRecord.Country country =  countries.stream().filter(c -> c.code().equalsIgnoreCase(venueVictoryLife.country_code())).findFirst().orElse(new DefaultRecord.Country(0,"",""));
        if (venueVictoryLife.address() != null)
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), venueVictoryLife.address().extended_address(), venueVictoryLife.location(), new DefaultRecord.Coordinates(BigDecimal.valueOf(venueVictoryLife.address().latitude()), BigDecimal.valueOf(venueVictoryLife.address().longitude())), venueVictoryLife.address().postal_code(), venueVictoryLife.address().location(), country.id(), null,null);
        else
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), "", "", new DefaultRecord.Coordinates(BigDecimal.ZERO, BigDecimal.ZERO), "", "", country.id(), null,null);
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

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public List<DefaultRecord.ConfigurationVenueResponse> getVenuesConfigurations() {
        return venuesConfigurations;
    }

    public void setVenuesConfigurations(List<DefaultRecord.ConfigurationVenueResponse> venuesConfigurations) {
        this.venuesConfigurations = venuesConfigurations;
    }
}
