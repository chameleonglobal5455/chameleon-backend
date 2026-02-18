package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Constants;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class OneClicketStadiumThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.Venue>> {

    private String url;
    private List<DefaultRecord.Venue> stadiums;

    public OneClicketStadiumThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.stadiums = new ArrayList<>();
    }

    @Override
    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader();
            ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;
            List<DefaultRecord.OneclicketLocation> responseLocationList = new ArrayList<>();

                responseLocation = makeRequest(url, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);

                if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                        responseLocation.getBody() != null &&
                        responseLocation.getBody().data() != null &&
                        !responseLocation.getBody().data().isEmpty())
                    responseLocationList.addAll(responseLocation.getBody().data());
                Thread.sleep(1000);

            if (responseLocationList != null && !responseLocationList.isEmpty())
                responseLocationList.forEach(location -> stadiums.add(factoryVenue(location)));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DefaultRecord.Venue> call() throws Exception {
        run();
       if(stadiums != null || !stadiums.isEmpty()) {
           return stadiums;
       }
       return null;
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.OneclicketLocation oneclicketLocation) {
        return new DefaultRecord.Venue(Integer.parseInt(oneclicketLocation.id()), oneclicketLocation.name(), null, oneclicketLocation.image_description(), null, null, null, 0, factoryImages(oneclicketLocation.image_src()));
    }

    private List<DefaultRecord.Image> factoryImages(String version) {
        List<DefaultRecord.Image> images = new ArrayList<>();
         images.add(factoryImage(version));
        return images;
    }

    private DefaultRecord.Image factoryImage(String version) {
        return new DefaultRecord.Image(Constants.MEDIA_TYPE.IMAGE.label, version);
    }
}
