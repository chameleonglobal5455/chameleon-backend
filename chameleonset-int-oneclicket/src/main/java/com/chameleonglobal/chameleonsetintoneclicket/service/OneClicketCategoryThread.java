package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
public class OneClicketCategoryThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.TicketCategory>> {

    private String url;
    private List<DefaultRecord.TicketCategory> ticketCategories;

    public OneClicketCategoryThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId,DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.ticketCategories = new ArrayList<>();
    }

    @Override
    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader();
            ResponseEntity<DefaultRecord.ListOneclicketCategories> responseLocation = null;
            List<DefaultRecord.OneclicketCategories> responseCategoryList = new ArrayList<>();

            responseLocation = makeRequest(url, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);

            if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                    responseLocation.getBody() != null &&
                    responseLocation.getBody().data() != null &&
                    !responseLocation.getBody().data().isEmpty())
                responseCategoryList.addAll(responseLocation.getBody().data());

            if (responseCategoryList != null && !responseCategoryList.isEmpty())
                responseCategoryList.forEach(categorie -> ticketCategories.add(factoryCategorie(categorie)));

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public List<DefaultRecord.TicketCategory> call() throws Exception {
        run();
       if(ticketCategories != null && !ticketCategories.isEmpty()) {
           return ticketCategories;
       }
       return null;
    }

    private DefaultRecord.TicketCategory factoryCategorie(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.TicketCategory(Integer.valueOf(oneclicketCategory.id()), oneclicketCategory.parent_id(), 0, oneclicketCategory.name(), null, null, null);
    }
}
