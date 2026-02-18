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
public class OneClicketCompetitionThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.IdAndName>> {

    private String url;
    private int level;
    private List<DefaultRecord.IdAndName> competitions;

    public OneClicketCompetitionThread(CompanyintegratorCinRepository companyintegratorCinRepository, String url, int level, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.competitions = new ArrayList<>();
        this.level = level;
    }

    @Override
    public void run() {
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader();
            ResponseEntity<DefaultRecord.ListOneclicketCategories> responseCategories = makeRequest(url, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);
            List<DefaultRecord.OneclicketCategories> responseCategoriesList = new ArrayList<>();

            if (responseCategories != null && responseCategories.getStatusCode().is2xxSuccessful() &&
                    responseCategories.getBody() != null &&
                    responseCategories.getBody().data() != null &&
                    !responseCategories.getBody().data().isEmpty())
                responseCategoriesList.addAll(responseCategories.getBody().data());

            if (!responseCategoriesList.isEmpty() && level == 1)
                responseCategoriesList.stream().filter(oneclicketCategories -> oneclicketCategories.parent_id() == null).forEach(responseCategory -> competitions.add(factoryIdAndName(responseCategory)));

            else if (!responseCategoriesList.isEmpty() && level == 2)
                responseCategoriesList.stream().filter(oneclicketCategories -> oneclicketCategories.parent_id() != null).forEach(responseCategory -> competitions.add(factoryIdAndName(responseCategory)));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DefaultRecord.IdAndName> call() throws Exception {
        run();
        if (competitions != null && !competitions.isEmpty()) {
            return competitions;
        }
        return null;
    }

    private DefaultRecord.IdAndName factoryIdAndName(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.IdAndName(Integer.parseInt(oneclicketCategory.id()), oneclicketCategory.name());
    }
}
