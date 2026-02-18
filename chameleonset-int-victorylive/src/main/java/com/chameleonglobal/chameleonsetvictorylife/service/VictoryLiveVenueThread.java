package com.chameleonglobal.chameleonsetvictorylife.service;


import com.chameleonglobal.chameleonsetvictorylife.domain.dto.Constants;
import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class VictoryLiveVenueThread extends RequestTools {
    private String url;
    private List<DefaultRecord.Venue> venues;
    private String signature;
    private String name;

    public VictoryLiveVenueThread(String name, CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.venues = new ArrayList<>();
        this.signature = signature;
        this.name = name;
    }

    public void run(List<DefaultRecord.Country> countries) {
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

            if (!responseLocationList.isEmpty()) {
                responseLocationList.forEach(location ->
                        venues.add(
                                factoryVenue(location, countries)
                        )
                );

                log.info("thread {} - total {}", name, responseLocationList.size());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<DefaultRecord.Venue> call(List<DefaultRecord.Country> countries) throws Exception {
        run(countries);
        if (venues != null && !venues.isEmpty()) {
            return venues;
        }
        return null;
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.VenueVictoryLife venueVictoryLife, List<DefaultRecord.Country> countries, DefaultRecord.ConfigurationVenue venueConfiguration) {
        DefaultRecord.Country country = countries.stream().filter(c -> c.code().equalsIgnoreCase(venueVictoryLife.country_code())).findFirst().orElse(new DefaultRecord.Country(0, "", ""));
        if (venueVictoryLife.address() != null)
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), venueVictoryLife.address().extended_address(), venueVictoryLife.location(), new DefaultRecord.Coordinates(BigDecimal.valueOf(venueVictoryLife.address().latitude()), BigDecimal.valueOf(venueVictoryLife.address().longitude())), venueVictoryLife.address().postal_code(), venueVictoryLife.address().location(), country.id(), null, factoryConfiguration(venueConfiguration));
        else
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), "", "", new DefaultRecord.Coordinates(BigDecimal.ZERO, BigDecimal.ZERO), "", "", country.id(), null, factoryConfiguration(venueConfiguration));
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.VenueVictoryLife venueVictoryLife, List<DefaultRecord.Country> countries) {
        // DefaultRecord.Country country =  countries.stream().filter(c -> c.code().equalsIgnoreCase(venueVictoryLife.country_code())).findFirst().orElse(new DefaultRecord.Country(0,"",""));
        if (venueVictoryLife.address() != null)
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), venueVictoryLife.address().extended_address(), venueVictoryLife.location(), new DefaultRecord.Coordinates(BigDecimal.valueOf(venueVictoryLife.address().latitude()), BigDecimal.valueOf(venueVictoryLife.address().longitude())), venueVictoryLife.address().postal_code(), venueVictoryLife.address().location(), 0, null, null);
        else
            return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), "", "", new DefaultRecord.Coordinates(BigDecimal.ZERO, BigDecimal.ZERO), "", "", 0, null, null);
    }

    private DefaultRecord.IntegrationInfo factoryConfiguration(DefaultRecord.ConfigurationVenue venueConfiguration) {
        return new DefaultRecord.IntegrationInfo(Constants.INTEGRATOR.VICTORYLIVE, venueConfiguration.id(), venueConfiguration.venue().id());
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

    public List<DefaultRecord.Venue> getVenues() {
        return venues;
    }

    public void setVenues(List<DefaultRecord.Venue> venues) {
        this.venues = venues;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
}
