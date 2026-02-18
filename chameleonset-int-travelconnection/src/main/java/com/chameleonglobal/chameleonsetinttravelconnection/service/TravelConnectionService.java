package com.chameleonglobal.chameleonsetinttravelconnection.service;

import com.chameleonglobal.chameleonsetinttravelconnection.domain.dto.Constants;
import com.chameleonglobal.chameleonsetinttravelconnection.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetinttravelconnection.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetinttravelconnection.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetinttravelconnection.repository.CompanyintegratorCinRepository;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TravelConnectionService {
    final CompanyintegratorCinRepository companyintegratorCinRepository;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    private DefaultRecord.ConnectionParameters connectionParameters;

    @Autowired
    private RestTemplate restTemplate;

    private String accessToken;

    @Setter
    private String companyId;

    public TravelConnectionService(CompanyintegratorCinRepository companyintegratorCinRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    private void loadConnectionParameters() throws Exception {
        if (this.connectionParameters == null) {
            CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findById(UUID.fromString(this.companyId), Constants.HUB_ID);

            if (companyintegratorCin == null)
                throw new Exception("HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new Exception("HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream().filter(companyintegratorparamCip -> {
                        return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                    })
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new Exception("Params not informed to environment: " + this.ENVIRONMENT);

            CompanyintegratorparamCip cipENDPOINT = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.ENDPOINT.code))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipUSERNAME = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.USERNAME.code))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipPASSWORD = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.PASSWORD.code))
                    .findFirst().orElse(null);

            if (cipENDPOINT == null || cipUSERNAME == null || cipPASSWORD == null)
                throw new Exception("One or more connection parameters not informed");

            this.connectionParameters = new DefaultRecord.ConnectionParameters(
                    cipENDPOINT.getId().getCipValue(),
                    cipUSERNAME.getId().getCipValue(),
                    cipPASSWORD.getId().getCipValue()
            );
        }
    }

    public void token() throws Exception {
        loadConnectionParameters();

        DefaultRecord.TokenRequest tokenRequest = new DefaultRecord.TokenRequest(
                "password",
                this.connectionParameters.username(),
                this.connectionParameters.password()
        );

        ResponseEntity<DefaultRecord.Token> tokenProcessResponse = makeRequest(
                buildUriComponentsBuilder("/v1/oauthorize/token").toUriString(),
                tokenRequest, buildHttpHeaderToken(), DefaultRecord.Token.class, HttpMethod.POST
        );

        DefaultRecord.Token tokenResponse = tokenProcessResponse.getBody();

        if (tokenResponse == null)
            throw new Exception("Error on process Token");

        this.accessToken = tokenResponse.access_token();
    }

    public List<DefaultRecord.Country> listCountry() throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.CountryResponse> countryResponse = makeRequest(buildUriComponentsBuilder("/v1/countries").toUriString(),
                headers,
                DefaultRecord.CountryResponse.class,
                HttpMethod.GET);

        if (countryResponse.getStatusCode().is2xxSuccessful() && countryResponse.getBody() != null)
            return countryResponse.getBody().data();

        return null;
    }

    public Set<DefaultRecord.City> listCities() throws Exception {
        Set<DefaultRecord.City> cities = new HashSet<>();

        //We will get the cities based on the venues information
        List<DefaultRecord.Venue> venueList = listVenues();
        if (!CollectionUtils.isEmpty(venueList)) {
            venueList
                    .stream().filter(venue -> StringUtils.hasText(venue.city()))
                    .forEach(venue -> {
                        cities.add(new DefaultRecord.City(new DefaultRecord.IdAndName(venue.country(), null)
                                , null, venue.city()));
                    });
        }

        return cities;
    }

    public List<DefaultRecord.IdAndName> listCompetitions() throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.IdAndNameResponse> competitionResponse = makeRequest(buildUriComponentsBuilder("/v1/competitions").toUriString(),
                headers,
                DefaultRecord.IdAndNameResponse.class,
                HttpMethod.GET);

        if (competitionResponse.getStatusCode().is2xxSuccessful() && competitionResponse.getBody() != null)
            return competitionResponse.getBody().data();

        return null;
    }

    public List<DefaultRecord.IdAndName> listTeams() throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.IdAndNameResponse> responseTeamsAPI = null;
        List<DefaultRecord.IdAndName> responseTeams = new ArrayList<>();
        int actualPage = 1;

        do {
            String uri = String.format(this.connectionParameters.endPoint() + "/v1/teams?page[number]=%d", actualPage);
            responseTeamsAPI = makeRequest(uri, headers, DefaultRecord.IdAndNameResponse.class, HttpMethod.GET);
            actualPage++;

            if (responseTeamsAPI != null && responseTeamsAPI.getStatusCode().is2xxSuccessful() &&
                    responseTeamsAPI.getBody() != null &&
                    responseTeamsAPI.getBody().data() != null &&
                    !responseTeamsAPI.getBody().data().isEmpty())
                responseTeams.addAll(responseTeamsAPI.getBody().data());
        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseTeamsAPI).getBody()).meta().last_page());

        return responseTeams;
    }

    public List<DefaultRecord.Venue> listVenues() throws Exception {
        ResponseEntity<DefaultRecord.VenueResponse> responseVenuesAPI = null;
        List<DefaultRecord.Venue> responseVenueRS = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();

        int actualPage = 1;

        do {
            responseVenuesAPI = makeRequest(String.format(this.connectionParameters.endPoint() + "/v1/venues?page[number]=%d", actualPage),
                    headers,
                    DefaultRecord.VenueResponse.class,
                    HttpMethod.GET);

            actualPage++;

            if (responseVenuesAPI != null && responseVenuesAPI.getStatusCode().is2xxSuccessful() &&
                    responseVenuesAPI.getBody() != null &&
                    responseVenuesAPI.getBody().data() != null &&
                    !responseVenuesAPI.getBody().data().isEmpty())
                responseVenueRS.addAll(factoryVenue(responseVenuesAPI.getBody().data()));

            Thread.sleep(800);

        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseVenuesAPI).getBody()).meta().last_page());

        return responseVenueRS;
    }

    private List<DefaultRecord.Venue> factoryVenue(List<DefaultRecord.VenueRS> data) {
        List<DefaultRecord.Venue> venues = new ArrayList<>();
        data.forEach(venue ->
                venues.add(new DefaultRecord.Venue(
                        venue.id(),
                        venue.name(),
                        venue.address(),
                        venue.description(),
                        venue.coordinates(),
                        venue.postcode(),
                        venue.city(),
                        venue.country(),
                        factoryImagesVenue(venue.images())
                ))
        );
        return venues;
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.VenueRS venue) {

        return new DefaultRecord.Venue(
                venue.id(),
                venue.name(),
                venue.address(),
                venue.description(),
                venue.coordinates(),
                venue.postcode(),
                venue.city(),
                venue.country(),
                factoryImagesVenue(venue.images())
        );


    }

    private List<DefaultRecord.Image> factoryImagesVenue(DefaultRecord.ImageRS images) {
        List<DefaultRecord.Image> imageList = new ArrayList<>();
        imageList.add(new DefaultRecord.Image(images.seating(), images.stadium()));
        return imageList;
    }

    public List<DefaultRecord.Delivery> listDelivery() throws Exception {
        ResponseEntity<DefaultRecord.DeliveryResponse> responseDeliveryAPI = null;
        List<DefaultRecord.Delivery> responseDelivery = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        int actualPage = 1;

        do {
            responseDeliveryAPI = makeRequest(String.format(this.connectionParameters.endPoint() + "/v1/delivery-methods?lang=en&empty_if_no_translation=1&page[number]=%d", actualPage),
                    headers,
                    DefaultRecord.DeliveryResponse.class,
                    HttpMethod.GET);

            actualPage++;

            if (responseDeliveryAPI != null && responseDeliveryAPI.getStatusCode().is2xxSuccessful() &&
                    responseDeliveryAPI.getBody() != null &&
                    responseDeliveryAPI.getBody().data() != null &&
                    !responseDeliveryAPI.getBody().data().isEmpty())
                responseDelivery.addAll(responseDeliveryAPI.getBody().data());

            Thread.sleep(500);
        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseDeliveryAPI).getBody()).meta().last_page());

        return responseDelivery;
    }

    public List<DefaultRecord.Product> listProducts() throws Exception {
        ResponseEntity<DefaultRecord.ProductResponse> responseProductAPI = null;
        List<DefaultRecord.Product> responseProducts = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();

        int actualPage = 1;

        do {
            responseProductAPI = makeRequest(String.format(this.connectionParameters.endPoint() + "/v1/product?page[number]=%d", actualPage),
                    headers,
                    DefaultRecord.ProductResponse.class,
                    HttpMethod.GET);

            actualPage++;

            if (responseProductAPI != null && responseProductAPI.getStatusCode().is2xxSuccessful() &&
                    responseProductAPI.getBody() != null &&
                    responseProductAPI.getBody().data() != null &&
                    !responseProductAPI.getBody().data().isEmpty()) {

                int totalPages = Objects.requireNonNull(Objects.requireNonNull(responseProductAPI).getBody()).meta().last_page();

                log.info("[Page {} / {}] - total {}", actualPage, totalPages, responseProductAPI.getBody().data().size());

                responseProducts.addAll(responseProductAPI.getBody().data());
            }

            Thread.sleep(500);
        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseProductAPI).getBody()).meta().last_page());

        log.info("Total of products processed - {}", responseProducts.size());

//        return responseProducts.stream().filter(product -> product.match() != null).collect(Collectors.toCollection(ArrayList::new));
        return responseProducts;
    }

    public DefaultRecord.Product product(long productId) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.ProductById> productRespondeById = makeRequest(buildUriComponentsBuilder("/v1/product/" + productId).toUriString(),
                headers, DefaultRecord.ProductById.class, HttpMethod.GET);

        if (productRespondeById.getStatusCode().is2xxSuccessful() && productRespondeById.getBody() != null)
            return productRespondeById.getBody().data();

        return null;
    }

    public List<DefaultRecord.AvailTicket> productTicket(String products) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.AvailTicketResponse> availTicketResponseAPI = makeRequest(buildUriComponentsBuilder("/v1/inventory-status?products=" + products).toUriString(),
                null,
                headers,
                DefaultRecord.AvailTicketResponse.class,
                HttpMethod.POST);

        if (availTicketResponseAPI.getStatusCode().is2xxSuccessful() && availTicketResponseAPI.getBody() != null)
            return availTicketResponseAPI.getBody().data();

        return null;
    }

    public List<DefaultRecord.TicketCategory> ticketCategories() throws Exception {
        ResponseEntity<DefaultRecord.TicketCategoryResponse> ticketCategoryResponseAPI = null;
        List<DefaultRecord.TicketCategory> responseTicketCategory = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        int actualPage = 1;
        do {
            ticketCategoryResponseAPI = makeRequest(String.format(this.connectionParameters.endPoint() + "/v1/ticket-categories?lang=en&empty_if_no_translation=1&page[number]=%d", actualPage),
                    headers,
                    DefaultRecord.TicketCategoryResponse.class,
                    HttpMethod.GET);

            actualPage++;

            if (ticketCategoryResponseAPI.getStatusCode().is2xxSuccessful() && ticketCategoryResponseAPI.getBody() != null
                    && ticketCategoryResponseAPI.getBody().data() != null && !ticketCategoryResponseAPI.getBody().data().isEmpty())
                responseTicketCategory.addAll(ticketCategoryResponseAPI.getBody().data());

            Thread.sleep(1000);

        } while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(ticketCategoryResponseAPI).getBody()).meta().last_page());

        return responseTicketCategory;
    }

    public List<DefaultRecord.Order> orders() throws Exception {
        ResponseEntity<DefaultRecord.OrderResponse> orderResponseAPI = null;
        List<DefaultRecord.Order> responseOrder = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        int actualPage = 1;
        do {
            orderResponseAPI = makeRequest(
                    buildUriComponentsBuilder("/v1/orders").toUriString(),
                    headers,
                    DefaultRecord.OrderResponse.class,
                    HttpMethod.GET);

            actualPage++;

            if (orderResponseAPI.getStatusCode().is2xxSuccessful() && orderResponseAPI.getBody() != null
                    && orderResponseAPI.getBody().data() != null && !orderResponseAPI.getBody().data().isEmpty())
                responseOrder.addAll(orderResponseAPI.getBody().data());

            Thread.sleep(500);

        } while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(orderResponseAPI).getBody()).meta().last_page());

        return responseOrder;
    }

    public DefaultRecord.Order order(String orderId) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.OrderById> productRespondeById = makeRequest(buildUriComponentsBuilder("/v1/orders/" + orderId).toUriString(),
                headers, DefaultRecord.OrderById.class, HttpMethod.GET);

        if (productRespondeById.getStatusCode().is2xxSuccessful() && productRespondeById.getBody() != null)
            return productRespondeById.getBody().data();

        return null;
    }

    public DefaultRecord.OrderBookingResponse orderBooking(DefaultRecord.OrderBooking orderBookingRequest) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.OrderBookingResponse> orderResponse = makeRequest(buildUriComponentsBuilder("/v1/orders/").toUriString(),
                orderBookingRequest, headers, DefaultRecord.OrderBookingResponse.class, HttpMethod.POST);

        if (orderResponse.getStatusCode().is2xxSuccessful() && orderResponse.getBody() != null)
            return orderResponse.getBody();

        return null;
    }

    public DefaultRecord.Venue venue(long venueId) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        ResponseEntity<DefaultRecord.VenueById> productRespondeById = makeRequest(buildUriComponentsBuilder("/v1/venues/" + venueId).toUriString(),
                headers,
                DefaultRecord.VenueById.class,
                HttpMethod.GET);

        if (productRespondeById.getStatusCode().is2xxSuccessful() && productRespondeById.getBody() != null)
            return factoryVenue(productRespondeById.getBody().data());

        return null;
    }

    private HttpHeaders buildHttpHeader() throws Exception {
        token();

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", "Bearer " + this.accessToken);

        return headers;
    }

    private HttpHeaders buildHttpHeaderToken() throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);

        return headers;
    }

    private UriComponentsBuilder buildUriComponentsBuilder(String path) {
        return UriComponentsBuilder.fromHttpUrl(this.connectionParameters.endPoint() + path);
    }

    private <T> HttpEntity<T> buildHttpEntity(T entity, HttpHeaders headers) {
        return new HttpEntity<>(entity, headers);
    }

    private <T> HttpEntity<T> buildHttpEntity(HttpHeaders headers) {
        return new HttpEntity<>(headers);
    }

    public <T> ResponseEntity<T> makeRequest(String url, Object requestBody, HttpHeaders headers, Class<T> responseType, HttpMethod httpMethod) {

        return restTemplate.exchange(
                url,
                httpMethod,
                buildHttpEntity(requestBody, headers),
                responseType
        );
    }

    public <T> ResponseEntity<T> makeRequest(String url, HttpHeaders headers, Class<T> responseType, HttpMethod httpMethod) {

        return restTemplate.exchange(
                url,
                httpMethod,
                buildHttpEntity(headers),
                responseType
        );
    }
}
