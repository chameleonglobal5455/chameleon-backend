package com.chameleonglobal.chameleonsetvictorylife.service;

import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

public class VictoryLiveCompetitionsThread extends RequestTools {

    private String url;
    private List<DefaultRecord.TicketCategory> categories;
    private String signature;

    public VictoryLiveCompetitionsThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.categories = new ArrayList<>();
        this.signature = signature;
    }

    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader(signature);
            ResponseEntity<DefaultRecord.CategoryResponse> responseCategories = null;
            Set<DefaultRecord.Category> responseCategorieList = new HashSet<>();

            responseCategories = makeRequest(url, headers, DefaultRecord.CategoryResponse.class, HttpMethod.GET);

            if (responseCategories != null && responseCategories.getStatusCode().is2xxSuccessful() &&
                    responseCategories.getBody() != null &&
                    responseCategories.getBody().categories() != null &&
                    !responseCategories.getBody().categories().isEmpty())
                responseCategorieList.addAll(responseCategories.getBody().categories());

            if (responseCategorieList != null && !responseCategorieList.isEmpty())
                responseCategorieList.forEach(category ->{
                    categories.add(factoryCategorie(category));
                });

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<DefaultRecord.TicketCategory> call() throws Exception {
        run();
        if (categories != null || !categories.isEmpty()) {
            return categories;
        }
        return null;
    }

    private DefaultRecord.TicketCategory factoryCategorie(DefaultRecord.Category category) {
        return new DefaultRecord.TicketCategory(Integer.valueOf(category.id())
                , category.parent() != null && category.parent().name() != null ? category.parent().name() : "", 0, category.parent() != null && category.name() != null ? category.name() : "", category.parent() != null && category.parent().slug() != null ? category.parent().slug() : "", null, null);
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public List<DefaultRecord.TicketCategory> getCategories() {
        return categories;
    }

    public void setCategories(List<DefaultRecord.TicketCategory> categories) {
        this.categories = categories;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
}
