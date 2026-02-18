package com.chameleonglobal.chameleonsetvictorylife.service;

import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

@Slf4j
public class VictoryLiveEventThread extends RequestTools {

    private String urlProduct;
    private List<DefaultRecord.Product> products;
    private String signature;
    private String name;

    public VictoryLiveEventThread(String name, CompanyintegratorCinRepository companyintegratorCinRepository, String urlProduct, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.products = new ArrayList<>();
        this.urlProduct = urlProduct;
        this.signature = signature;
        this.name = name;
    }

    public void run() {
        ResponseEntity<DefaultRecord.EventResponse> responseProductAPI = null;
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader(signature);

            responseProductAPI = makeRequest(urlProduct,
                    headers,
                    DefaultRecord.EventResponse.class,
                    HttpMethod.GET);


            if (responseProductAPI != null && responseProductAPI.getStatusCode().is2xxSuccessful() &&
                    responseProductAPI.getBody() != null &&
                    responseProductAPI.getBody().events() != null &&
                    !responseProductAPI.getBody().events().isEmpty()) {
                DefaultRecord.EventResponse vitoryLiveEventes = responseProductAPI.getBody();

                vitoryLiveEventes.events().forEach(eventResponse -> {
                    products.add(factoryProduct(eventResponse));
                });

                log.info("thread {} - total {}", name, vitoryLiveEventes.events().size());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<DefaultRecord.Product> call() throws Exception {
        run();
        if (products != null && !products.isEmpty()) {
            return products;
        }
        return null;
    }

    private DefaultRecord.Product factoryProduct(DefaultRecord.Event event) {
        return new DefaultRecord.Product(
                (int) event.id(),
                event.name(),
                event.category().name(),
                event.category().slug(),
                event.performances() != null && event.performances().size() > 1 ? factoryMatch(event) : null,
                null,
                event.notes(),
                null,
                null,
                null,
                event.products_eticket_count(),
                event.products_count(),
                event.venue().id(),
                factoryCategory(event.category()),
                null);
    }


    private DefaultRecord.Match factoryMatch(DefaultRecord.Event event) {
        return new DefaultRecord.Match(factoryStart(event), null, event.performances().getFirst().performer().id(), event.performances().get(1).performer().id(),
                event.category().id(), event.state());
    }

    private List<DefaultRecord.IdAndName> factoryCategory(DefaultRecord.Category categories) {

        List<DefaultRecord.IdAndName> idAndNames = new ArrayList<>();

        idAndNames.add(new DefaultRecord.IdAndName(categories.id(),categories.parent() != null && categories.parent().name() != null ? categories.parent().name() : categories.name() ));

        return idAndNames;
    }

    private DefaultRecord.Start factoryStart(DefaultRecord.Event eventDates) {

        return new DefaultRecord.Start(null, eventDates.occurs_at_local(), eventDates.occurs_at(), 0);
    }

    public String getUrlProduct() {
        return urlProduct;
    }

    public void setUrlProduct(String urlProduct) {
        this.urlProduct = urlProduct;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public List<DefaultRecord.Product> getProducts() {
        return products;
    }

    public void setProducts(List<DefaultRecord.Product> products) {
        this.products = products;
    }
}
