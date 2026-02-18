package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Constants;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.OneclickOrderBookingRequest;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Ticket;
import com.chameleonglobal.chameleonsetintoneclicket.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetintoneclicket.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.logging.LoggersEndpoint;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

import static com.chameleonglobal.chameleonsetintoneclicket.domain.dto.OneclickOrderBookingRequest.oneclickOrderBookingRequest;
import static com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Ticket.ticket;

@Slf4j
@Service
public class OneClicketService {
    final CompanyintegratorCinRepository companyintegratorCinRepository;
    @Value("${spring.key.environment}")
    private String ENVIRONMENT;
    private DefaultRecord.ConnectionParameters connectionParameters;
    @Autowired
    private RestTemplate restTemplate;
    @Setter
    private String companyId;
    private Map<String, DefaultRecord.ListOneclicketCategories> mapCategories = new HashMap<>();
    private Map<Long, DefaultRecord.Venue> mapVenues = new HashMap<>();

    public OneClicketService(CompanyintegratorCinRepository companyintegratorCinRepository) {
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
            CompanyintegratorparamCip cipAPIKEY = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS.API_KEY.code))
                    .findFirst().orElse(null);

            if (cipENDPOINT == null || cipAPIKEY == null)
                throw new Exception("One or more connection parameters not informed");

            this.connectionParameters = new DefaultRecord.ConnectionParameters(
                    cipENDPOINT.getId().getCipValue(),
                    cipAPIKEY.getId().getCipValue()
            );
        }
    }

    public List<DefaultRecord.Country> listCountry(String companyID) throws Exception {
        List<Callable<List<DefaultRecord.Country>>> tasks = new ArrayList<>();
        int actualPage = 1;
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListCountryOneclicketResponse> responseCountries = null;
        List<DefaultRecord.CountryOneClickedResponse> responseContries = new ArrayList<>();
        String uri = String.format(this.connectionParameters.endPoint() + "getStates?page=%d", actualPage);
        responseCountries = makeRequest(uri, headers, DefaultRecord.ListCountryOneclicketResponse.class, HttpMethod.GET);

        if (responseCountries != null && responseCountries.getStatusCode().is2xxSuccessful() &&
                responseCountries.getBody() != null &&
                responseCountries.getBody().data() != null &&
                !responseCountries.getBody().data().isEmpty())
            responseContries.addAll(responseCountries.getBody().data());

        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseCountries).getBody()).pagination().total_pages()) {
            uri = String.format(this.connectionParameters.endPoint() + "getStates?page=%d", actualPage);
            tasks.add(new OneClicketCountryThread(companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate));
            actualPage++;
        }

        List<DefaultRecord.Country> countryList = new ArrayList<>();
        Collection<Future<List<DefaultRecord.Country>>> futures = null;
        ExecutorService executor = null;

        executor = Executors.newFixedThreadPool(tasks.size() + 1);

        // Run
        try {
            futures = executor.invokeAll(tasks, 10000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            // Ensure the executor is properly shut down
            if (executor != null && !executor.isShutdown()) {
                executor.shutdown();
            }
        }

        if (futures != null) {
            futures.forEach(future -> {
                try {
                    if (future != null && future.isDone() && !future.isCancelled()) {
                        countryList.addAll(future.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        return countryList;
    }

    public List<DefaultRecord.IdAndName> listCompetitions(int level, String companyID) throws Exception {
        List<DefaultRecord.IdAndName> competitionList = new ArrayList<>();
        List<Callable<List<DefaultRecord.IdAndName>>> tasks = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketCategories> responseCategories = null;
        List<DefaultRecord.OneclicketCategories> responseCategoriesList = new ArrayList<>();
        int actualPage = 1;
        String uri = String.format(this.connectionParameters.endPoint() + "getCategories?page=%d&parent_id=" + level, actualPage);
        responseCategories = makeRequest(uri, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);

        if (responseCategories != null && responseCategories.getStatusCode().is2xxSuccessful() &&
                responseCategories.getBody() != null &&
                responseCategories.getBody().data() != null &&
                !responseCategories.getBody().data().isEmpty())
            responseCategoriesList.addAll(responseCategories.getBody().data());

        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseCategories).getBody()).pagination().total_pages()) {
            uri = String.format(this.connectionParameters.endPoint() + "getCategories?page=%d&parent_id=" + level, actualPage);
            tasks.add(new OneClicketCompetitionThread(companyintegratorCinRepository, uri, level, companyID, this.connectionParameters, this.restTemplate));
            actualPage++;
        }

        Collection<Future<List<DefaultRecord.IdAndName>>> futures = null;
        ExecutorService executor = null;

        executor = Executors.newFixedThreadPool(tasks.size() + 1);

        // Run
        try {
            futures = executor.invokeAll(tasks, 10000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            // Ensure the executor is properly shut down
            if (executor != null && !executor.isShutdown()) {
                executor.shutdown();
            }
        }

        if (futures != null) {
            futures.forEach(future -> {
                try {
                    if (future != null && future.isDone() && !future.isCancelled()) {
                        competitionList.addAll(future.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        return competitionList;
    }

    public List<DefaultRecord.IdAndName> listTeams(String companyID) throws Exception {
        List<DefaultRecord.IdAndName> teamsList = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        List<Callable<List<DefaultRecord.IdAndName>>> tasks = new ArrayList<>();
        ResponseEntity<DefaultRecord.IdAndNameResponse> responseTeamsAPI = null;
        int actualPage = 1;
        String uri = String.format(this.connectionParameters.endPoint() + "getTeams?page=%d", actualPage);
        responseTeamsAPI = makeRequest(uri, headers, DefaultRecord.IdAndNameResponse.class, HttpMethod.GET);

        if (responseTeamsAPI != null && responseTeamsAPI.getStatusCode().is2xxSuccessful() &&
                responseTeamsAPI.getBody() != null &&
                responseTeamsAPI.getBody().data() != null &&
                !responseTeamsAPI.getBody().data().isEmpty()) {
            while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseTeamsAPI).getBody()).pagination().total_pages()) {
                uri = String.format(this.connectionParameters.endPoint() + "getTeams?page=%d", actualPage);
                tasks.add(new OneCicketTeamsThread(this.companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate));
                actualPage++;
            }

            Collection<Future<List<DefaultRecord.IdAndName>>> futures = null;

            int batchSize = 50;
            int totalTasks = tasks.size();

            ExecutorService executor = Executors.newFixedThreadPool(batchSize + 1);


            for (int start = 0; start < totalTasks; start += batchSize) {
                int end = Math.min(start + batchSize, totalTasks);
                List<Callable<List<DefaultRecord.IdAndName>>> batch = tasks.subList(start, end);

                try {
                    futures = executor.invokeAll(batch, 30_000, TimeUnit.MILLISECONDS);

                    for (Future<List<DefaultRecord.IdAndName>> future : futures) {
                        try {
                            if (future != null && future.isDone() && !future.isCancelled()) {
                                teamsList.addAll(future.get());
                            }
                        } catch (InterruptedException | ExecutionException e) {
                            throw new RuntimeException("Erro ao processar lote de tarefas", e);
                        }
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Execução foi interrompida", e);
                }
            }
        }
        return teamsList;
    }

    public List<DefaultRecord.Venue> listVenues(String companyID) throws Exception {
        List<Callable<List<DefaultRecord.Venue>>> tasks = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;
        List<DefaultRecord.OneclicketLocation> responseLocationList = new ArrayList<>();
        List<DefaultRecord.Venue> venues = new ArrayList<>();
        int actualPage = 1;

        String uri = String.format(this.connectionParameters.endPoint() + "getLocations?page=%d", actualPage);
        responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);

        if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                responseLocation.getBody() != null &&
                responseLocation.getBody().data() != null &&
                !responseLocation.getBody().data().isEmpty())
            responseLocationList.addAll(responseLocation.getBody().data());
        Thread.sleep(1000);

        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages()) {
            uri = String.format(this.connectionParameters.endPoint() + "getLocations?page=%d", actualPage);
            tasks.add(new OneClicketVenueThread(companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate));
            actualPage++;
        }

        Collection<Future<List<DefaultRecord.Venue>>> futures = null;
        ExecutorService executor = null;

        executor = Executors.newFixedThreadPool(tasks.size() + 1);

        // Run
        try {
            futures = executor.invokeAll(tasks, 30000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            // Ensure the executor is properly shut down
            if (executor != null && !executor.isShutdown()) {
                executor.shutdown();
            }
        }

        if (futures != null) {
            futures.forEach(future -> {
                try {
                    if (future != null && future.isDone() && !future.isCancelled()) {
                        venues.addAll(future.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        return venues;
    }

    public List<DefaultRecord.Venue> liststadiums(String companyID) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        List<Callable<List<DefaultRecord.Venue>>> tasks = new ArrayList<>();
        ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;
        List<DefaultRecord.OneclicketLocation> responseLocationList = new ArrayList<>();
        List<DefaultRecord.Venue> venues = new ArrayList<>();
        int actualPage = 1;

        String uri = String.format(this.connectionParameters.endPoint() + "getStadiums?page=%d", actualPage);
        responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);

        if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                responseLocation.getBody() != null &&
                responseLocation.getBody().data() != null &&
                !responseLocation.getBody().data().isEmpty())
            responseLocationList.addAll(responseLocation.getBody().data());
        Thread.sleep(1000);

        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages()) {
            uri = String.format(this.connectionParameters.endPoint() + "getStadiums?page=%d", actualPage);
            tasks.add(new OneClicketStadiumThread(companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate));
            actualPage++;
        }
        Collection<Future<List<DefaultRecord.Venue>>> futures = null;
        ExecutorService executor = null;

        executor = Executors.newFixedThreadPool(tasks.size() + 1);

        // Run
        try {
            futures = executor.invokeAll(tasks, 10000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            // Ensure the executor is properly shut down
            if (executor != null && !executor.isShutdown()) {
                executor.shutdown();
            }
        }

        if (futures != null) {
            futures.forEach(future -> {
                try {
                    if (future != null && future.isDone() && !future.isCancelled()) {
                        venues.addAll(future.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        return venues;
    }

    public List<DefaultRecord.TicketCategory> categories() throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketCategories> responseLocation = null;
        List<DefaultRecord.OneclicketCategories> responseCategoryList = new ArrayList<>();
        List<DefaultRecord.TicketCategory> categories = new ArrayList<>();
        int actualPage = 1;

        do {
            String uri = String.format(this.connectionParameters.endPoint() + "getCategories?page=%d", actualPage);
            responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);
            actualPage++;

            if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                    responseLocation.getBody() != null &&
                    responseLocation.getBody().data() != null &&
                    !responseLocation.getBody().data().isEmpty())
                responseCategoryList.addAll(responseLocation.getBody().data());
            Thread.sleep(1000);
        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages());

        if (responseCategoryList != null && !responseCategoryList.isEmpty())
            responseCategoryList.forEach(categorie -> categories.add(factoryCategorie(categorie)));

        return categories;
    }

    public List<DefaultRecord.TicketCategory> categoriesById(String categortyId) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketCategories> responseLocation = null;
        List<DefaultRecord.OneclicketCategories> responseCategoryList = new ArrayList<>();
        List<DefaultRecord.TicketCategory> categories = new ArrayList<>();
        int actualPage = 1;

        if (mapCategories.containsKey(categortyId)) {
            log.info("Found category {}",  categortyId);

            responseCategoryList.addAll(mapCategories.get(categortyId).data());
        } else {
            log.info("Search category {}",  categortyId);

            do {
                String uri = String.format(this.connectionParameters.endPoint() + "getCategories?filters[category][id]=" + categortyId);
                responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);
                actualPage++;

                if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                        responseLocation.getBody() != null && !CollectionUtils.isEmpty(responseLocation.getBody().data())) {
                    responseCategoryList.addAll(responseLocation.getBody().data());
                    mapCategories.put(categortyId, responseLocation.getBody());
                }
            } while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages());
        }

        if (responseCategoryList != null && !responseCategoryList.isEmpty())
            responseCategoryList.forEach(categorie -> categories.add(factoryCategorie(categorie)));

        return categories;
    }

    public DefaultRecord.Venue venue(long venueId) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;

        DefaultRecord.Venue venue = null;
        String url = this.connectionParameters.endPoint() + "getLocations?&filters[location][id]=" + venueId;

        responseLocation = makeRequest(url, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);

        if (responseLocation.getStatusCode().is2xxSuccessful() && responseLocation.getBody() != null)
            if (responseLocation.getBody().data() != null && !responseLocation.getBody().data().isEmpty() && responseLocation.getBody().data().size() == 1)
                venue = factoryVenue(responseLocation.getBody().data().getFirst());

        return venue;
    }

    public DefaultRecord.Venue stadium(long stadiumId) throws Exception {
        if (mapVenues.containsKey(stadiumId)) {
            return mapVenues.get(stadiumId);
        } else {
            HttpHeaders headers = buildHttpHeader();
            ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;

            String url = this.connectionParameters.endPoint() + "getStadiums?&filters[stadium][id]=" + stadiumId;

            try {
                responseLocation = makeRequest(url, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);
            } catch (Exception e) {
                log.error("Error in getting stadium locations", e);
                return null;
            }

            if (responseLocation.getStatusCode().is2xxSuccessful() && responseLocation.getBody() != null)
                if (responseLocation.getBody().data() != null && !responseLocation.getBody().data().isEmpty() && responseLocation.getBody().data().size() == 1) {
                    DefaultRecord.Venue venue = factoryVenue(responseLocation.getBody().data().getFirst());
                    mapVenues.put(stadiumId, venue);

                    return venue;
                }
        }

        return null;
    }

    public List<DefaultRecord.Product> listProducts(String companyID) throws Exception {
        this.mapCategories = new HashMap<>();

        List<Callable<List<DefaultRecord.Product>>> tasks = new ArrayList<>();
        List<DefaultRecord.Product> products = new ArrayList<>();
        ResponseEntity<DefaultRecord.ListProductResponseOneClicket> responseProductAPI = null;
        List<DefaultRecord.Product> responseProducts = new ArrayList<>();
        HttpHeaders headers = buildHttpHeader();

        int actualPage = 1;

        String uri = String.format(this.connectionParameters.endPoint() + "getProducts?page=%d", actualPage);
        responseProductAPI = makeRequest(uri,
                headers,
                DefaultRecord.ListProductResponseOneClicket.class,
                HttpMethod.GET);

        if (responseProductAPI != null && responseProductAPI.getStatusCode().is2xxSuccessful() &&
                responseProductAPI.getBody() != null &&
                responseProductAPI.getBody().data() != null &&
                !responseProductAPI.getBody().data().isEmpty()) {
            List<DefaultRecord.ProductResponseOneClicket> responseProductOneClickets = responseProductAPI.getBody().data();
            responseProductOneClickets = responseProductOneClickets.stream().toList();

            responseProductOneClickets.forEach(productResponseOneClicket -> {
                if (productResponseOneClicket.versions() != null && !productResponseOneClicket.versions().isEmpty()) {
                    List<DefaultRecord.TicketCategory> categorySport = null;
                    DefaultRecord.Venue stadium = null;
                    try {
                        if (productResponseOneClicket.stadium_id() != null) {
                            log.info("Search stadium {}",  productResponseOneClicket.stadium_id());
                            stadium = stadium(Long.valueOf(productResponseOneClicket.stadium_id()));
                        }

                        if (productResponseOneClicket.category_id() != null) {
                            categorySport = categoriesById(productResponseOneClicket.category_id());
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    if (stadium != null) {
                        responseProducts.add(factoryProduct(productResponseOneClicket, categorySport, stadium));
                    }
                }
            });
        }

        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseProductAPI).getBody()).pagination().total_pages()) {
            uri = String.format(this.connectionParameters.endPoint() + "getProducts?page=%d", actualPage);
            tasks.add(new OneCicketProductThread(this.companyintegratorCinRepository, uri, this.companyId, this.connectionParameters, restTemplate, this.mapCategories));
            actualPage++;
        }

        Collection<Future<List<DefaultRecord.Product>>> futures = null;
        ExecutorService executor = null;

        executor = Executors.newFixedThreadPool(tasks.size() + 1);

        // Run
        try {
            futures = executor.invokeAll(tasks, 500000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            // Ensure the executor is properly shut down
            if (executor != null && !executor.isShutdown()) {
                executor.shutdown();
            }
        }

        if (futures != null) {
            futures.forEach(future -> {
                try {
                    if (future != null && future.isDone() && !future.isCancelled()) {
                        if (future.get() != null) {
                            log.info("Product {} has been found", future.get().size());
                            products.addAll(future.get());
                        }
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        return products;
    }

    public List<DefaultRecord.AvailTicket> availableTikets(String productId) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        List<DefaultRecord.AvailTicket> availTickets = new ArrayList<>();

        String url = this.connectionParameters.endPoint() + "getProducts?filters[product][id]=" + productId;

        ResponseEntity<DefaultRecord.ListProductResponseOneClicket> productResponseById = makeRequest(url,
                headers, DefaultRecord.ListProductResponseOneClicket.class, HttpMethod.GET);

        if (productResponseById.getStatusCode().is2xxSuccessful() && productResponseById.getBody() != null)
            if (productResponseById.getBody().data() != null
                    && !productResponseById.getBody().data().isEmpty() && productResponseById.getBody().data().size() == 1
                    && productResponseById.getBody().data().get(0).versions() != null && !productResponseById.getBody().data().getFirst().versions().isEmpty())
                productResponseById.getBody().data().getFirst().versions().forEach(version -> availTickets.add(factoryAvailTicket(version)));
        return availTickets;
    }

    public DefaultRecord.Product product(long productId) throws Exception {
        HttpHeaders headers = buildHttpHeader();

        String url = this.connectionParameters.endPoint() + "getProducts?filters[product][id]=" + productId;

        ResponseEntity<DefaultRecord.ListProductResponseOneClicket> productResponseById = makeRequest(url,
                headers, DefaultRecord.ListProductResponseOneClicket.class, HttpMethod.GET);

        if (productResponseById.getStatusCode().is2xxSuccessful() && productResponseById.getBody() != null)
            if (productResponseById.getBody().data() != null && !productResponseById.getBody().data().isEmpty() && productResponseById.getBody().data().size() == 1)
                return factoryProduct(productResponseById.getBody().data().getFirst());

        return null;

    }

    private HttpHeaders buildHttpHeader() throws Exception {
        loadConnectionParameters();
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("API-KEY", connectionParameters.apiKey());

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

    public <
            T> ResponseEntity<T> makeRequest(String url, Object requestBody, HttpHeaders headers, Class<T> responseType, HttpMethod httpMethod) {

        return restTemplate.exchange(
                url,
                httpMethod,
                buildHttpEntity(requestBody, headers),
                responseType
        );
    }

    public <
            T> ResponseEntity<T> makeRequest(String url, HttpHeaders headers, Class<T> responseType, HttpMethod httpMethod) {

        return restTemplate.exchange(
                url,
                httpMethod,
                buildHttpEntity(headers),
                responseType
        );
    }

    private DefaultRecord.Country factoryCountry(DefaultRecord.CountryOneClickedResponse countryOneClickedResponse) {
        return new DefaultRecord.Country(countryOneClickedResponse.id(), countryOneClickedResponse.iso_code_2(), countryOneClickedResponse.name());
    }

    private DefaultRecord.IdAndName factoryIdAndName(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.IdAndName(Integer.parseInt(oneclicketCategory.id()), oneclicketCategory.name());
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.OneclicketLocation oneclicketLocation) {
        return new DefaultRecord.Venue(Integer.parseInt(oneclicketLocation.id()), oneclicketLocation.name(), null, oneclicketLocation.image_description(), null, null, null, 0, factoryImages(oneclicketLocation.versions(), (oneclicketLocation.image_src() != null ? oneclicketLocation.image_src() : null)));
    }

    private DefaultRecord.TicketCategory factoryCategorie(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.TicketCategory(Integer.valueOf(oneclicketCategory.id()), oneclicketCategory.parent_id(), 0, oneclicketCategory.name(), null, null, null);
        //   return new DefaultRecord.Venue(Integer.parseInt(oneclicketLocation.id()), oneclicketLocation.name(), null, oneclicketLocation.image_description(), null, null, null, 0, factoryImages(oneclicketLocation.versions()));
    }

    private DefaultRecord.Image factoryImage(DefaultRecord.Version version) {
        return new DefaultRecord.Image(Constants.MEDIA_TYPE.IMAGE.label, version.image_src());
    }

    private DefaultRecord.ProductImage factoryImage(String url) {
        return new DefaultRecord.ProductImage(null, url);
    }

    private List<DefaultRecord.Image> factoryImages(List<DefaultRecord.Version> versions, String imageSrc) {
        List<DefaultRecord.Image> images = new ArrayList<>();
        if (imageSrc != null) {
            images.addFirst(new DefaultRecord.Image(Constants.MEDIA_TYPE.IMAGE.label, imageSrc));
        }
        versions.forEach(version -> images.add(factoryImage(version)));
        return images;
    }

    private String removeDateFromEvent(String event) {
        // Regex to match common date formats:
        // - "YYYY-MM-DD HH:MM:SS" (e.g., "2025-08-02 21:00:00")
        // - "D(D) Mon YYYY" (e.g., "1 Aug 2025" or "3 Aug 2025")
        String regex = "\\s*-\\s*(\\d{4}-\\d{2}-\\d{2}\\s*\\d{2}:\\d{2}:\\d{2}|\\d{1,2}\\s+[A-Za-z]{3}\\s+\\d{4})$";
        String regex2= "\\s*,\\s*\\d{1,2}\\s+[A-Za-z]{3}\\s+\\d{4}$";

        // Remove the date part and trim any extra spaces
        return event.replaceAll(regex, "").replaceAll(regex2, "").trim();
    }

    private DefaultRecord.Product factoryProduct(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        return new DefaultRecord.Product(
                Integer.parseInt(productResponseOneClicket.id()),
                removeDateFromEvent(productResponseOneClicket.name()),
                productResponseOneClicket.category_name(),
                null,
                factoryMatch(productResponseOneClicket),
                productResponseOneClicket.description(),
                buildNotes(),
                null,
                null,
                null,
                1,
                99,
                getVenueIdFromOneClicket(productResponseOneClicket),
                factoryCategory(productResponseOneClicket),
                StringUtils.hasText(productResponseOneClicket.image_src()) ? factoryImage(productResponseOneClicket.image_src()) : null);
    }

    private DefaultRecord.Product factoryProduct(DefaultRecord.ProductResponseOneClicket
                                                         productResponseOneClicket, List<DefaultRecord.TicketCategory> categories, DefaultRecord.Venue stadium) {
        return new DefaultRecord.Product(
                Integer.parseInt(productResponseOneClicket.id()),
                removeDateFromEvent(productResponseOneClicket.name()),
                productResponseOneClicket.category_name(),
                null,
                factoryMatch(productResponseOneClicket),
                productResponseOneClicket.description(),
                buildNotes(),
                null,
                null,
                null,
                1,
                99,
                getVenueIdFromOneClicket(productResponseOneClicket),
                factoryCategory(productResponseOneClicket, categories),
                factoryImage((stadium != null && !CollectionUtils.isEmpty(stadium.images()) ? stadium.images().getFirst().path() : productResponseOneClicket.image_src())));
    }

    private String buildNotes() {
        return "<p><strong>SEATING ARRANGEMENTS<br /><br />Regular seating in pairs</strong></p>\n" +
                "<p>Seats will come in pairs guaranteed (Two together).</p>\n" +
                "<p><strong>Seating three together or more</strong></p>\n" +
                "<p>When you need three tickets or more we'll do our best to seat you together; however, we cannot guarantee it. If you MUST sit together, kindly check availability with our customer service team, by phone or e-mail. In most cases we will be able to confirm a specific request or offer an alternative solution.</p>\n" +
                "<p><strong>Single tickets</strong></p>\n" +
                "<p>We sometimes offer tickets that are specifically categorized as \"single\".</p>\n" +
                "<p>These tickets are usually cheaper, but they are what they are &ndash; single. If you buy two \"Single\" tickets you will not seat together.</p>\n" +
                "<p><strong>Group seating</strong></p>\n" +
                "<p>For 8 tickets or more kindly check the availability for group seating and the price with our customer service team, by phone or e-mail. If the ticket category and the quantity you need is available &ndash; you can go ahead and place the order without contacting our Team, but please remember, that mainly we can secure seating in pairs.</p>\n" +
                "<h4>Please note</h4>\n" +
                "<p>The information above about the seating arrangements is generic and in general may not match the exact description of the ticket you&rsquo;ve chosen. When available, we upload the relevant seating chart or venue map.</p>\n" +
                "<p>Please consult it when rechecking the ticket categories for this event.<br /><br /><strong>TICKET DELIVERY</strong></p>\n" +
                "<p>One or more delivery options are available according to Event Organizer policy.</p>\n" +
                "<p>When only one delivery option is available, at page 1 of the order form you get a short description and delivery fee (if there is one) together with the summary of your purchase.</p>\n" +
                "<p>When two or more delivery options are available, at page 1 of the order form you get a summary of your order. At page 2 of the order form we will specify the delivery options &amp; fees for you to choose from.</p>\n" +
                "<p>The delivery fee (valid only for paper tickets or season cards) will be charged once per event and not once per order.</p>\n" +
                "<p>There is always a delivery option we can provide for !</p>\n" +
                "<h4>Etickets</h4>\n" +
                "<p>Tickets will be delivered as etickets to your email address in the week of the event or once they are released by the event organizer. These e-tickets will need to be printed out on a paper to access the event venue. In some countries (i.e. Italy) tickets might be printed with name and surname of the ticket purchaser: no worries about that. Together with the original tickets you will receive transfer tickets with name and surname of the person attending the event.</p>\n" +
                "<p>Do not forget to print all the documents you will receive by email.</p>\n" +
                "<h4>Paper tickets</h4>\n" +
                "<h5>Hotel delivery</h5>\n" +
                "<p>Delivery will be done to clients hotel. Please provide for the following information when place the order:</p>\n" +
                "<ul>\n" +
                "<li>Hotel name and address</li>\n" +
                "<li>Lead booking name and check in date</li>\n" +
                "<li>Booking confirmation number if available</li>\n" +
                "<li>Telephone number of client in case of emergencies</li>\n" +
                "</ul>\n" +
                "<p>The lead booking name must correctly appear to secure delivery on time.</p>\n" +
                "<p>In most cases tickets are left to hotel during the night before the event day to avoid traffic problems.</p>\n" +
                "<h4>What If I do not have hotel details yet?</h4>\n" +
                "<p>You are most welcome to place your order and submit the hotel details at a later stage. In order to ensure proper delivery this must be done two weeks prior to the event.</p>\n" +
                "<p>Please pay attention: It is very important to inform your hotel that you are expecting an envelope. The hotel reception must receive the delivery and sign for it.</p>\n" +
                "<ul>\n" +
                "<li>Make sure the hotel is willing to sign and keep the envelope for you.</li>\n" +
                "<li>Make sure our sales team knows under which name the room has been booked.</li>\n" +
                "<li>Do not mention it is an envelope containing tickets in order to avoid potential theft.</li>\n" +
                "</ul>\n" +
                "<h5>Collection point</h5>\n" +
                "<p>If client does not provide for a hotel booking we can secure a ticket collection at the venue or a nearby spot approx. from 2 hours before the event takes place.</p>\n" +
                "<p>Pick-up instructions will be sent by e-mail together with the itinerary to reach the collection point.</p>\n" +
                "<h4>Member cards or season cards</h4>\n" +
                "<p>For some particular event, member cards or season cards might be delivered as well.</p>\n" +
                "<p>These cards are used for other future events, therefore we need the cards to be returned after the event. In order to arrange the delivery on time, we will require the following information when place the order:</p>\n" +
                "<p>&nbsp;</p>\n" +
                "<ul>\n" +
                "<li>Hotel name and address</li>\n" +
                "<li>Lead booking name and check in date</li>\n" +
                "<li>Booking confirmation number if available</li>\n" +
                "<li>Telephone number of client in case of emergencies</li>\n" +
                "</ul>\n" +
                "<p>The lead booking name must correctly appear to secure delivery on time.</p>\n" +
                "<p>In most cases cards are left to hotel during the night before the event day to avoid traffic problems</p>\n" +
                "<p>After the event, the member/season cards MUST be returned as soon as possible. Depending on the delivery address, client will be informed how to return the cards to the hotels reception or to send back the cards with a provided return envelope. Full instructions will be included together with the cards or even when the order is placed to correctly inform the client how to behave immediately after the event took place.</p>\n" +
                "<p>If for any reason the clients are unable to return the cards (lost or brought home as souvenir)&nbsp;<strong>an extra costs for replacement of cards or market value prices of the matches uploaded and valid on the cards will be applied.</strong></p>\n" +
                "<h4>Mobile tickets</h4>\n" +
                "<p>Mobile tickets need to be opened on a smartphone, ONE ticket per smartphone. A file by email will be sent. This must be opened on a smartphone (pkpass file). The barcode needs to be scanned by smartphone at venue gates.</p>\n" +
                "<p>Please contact our Team if you need more information regarding the ticket type or method of delivery.</p>";
    }

    private DefaultRecord.AvailTicket factoryAvailTicket(DefaultRecord.VersionProduct versionProduct) {
        return new DefaultRecord.AvailTicket(
                Integer.valueOf(versionProduct.id()),
                isAvailableTicket(versionProduct),
                returnTicketOptions(versionProduct),
                returnTicketImages(versionProduct)
        );
    }

    private List<DefaultRecord.TicketOption> returnTicketOptions(DefaultRecord.VersionProduct versionProduct) {
        List<DefaultRecord.TicketOption> ticketOptios = new ArrayList<>();

        DefaultRecord.TicketOption ticketOption = new DefaultRecord.TicketOption(
                Integer.valueOf(versionProduct.id()),
                0,
                versionProduct.version_name(),
                new BigDecimal(String.valueOf(versionProduct.price())),
                isAvailableTicketBoolean(versionProduct),
                Integer.valueOf(versionProduct.stock()),
                buildDeliveryMethod(versionProduct.shippings()),
                "",
                null
        );

        ticketOptios.add(ticketOption);
        return ticketOptios;
    }

    private List<Integer> buildDeliveryMethod(List<String> shippings) {
        if (!CollectionUtils.isEmpty(shippings)) {
            List<Integer> deliveryMethods = new ArrayList<>();
            shippings.forEach(shipping -> deliveryMethods.add(Integer.valueOf(shipping)));
            return deliveryMethods;
        }
        return Collections.emptyList();
    }

    private List<DefaultRecord.Image> returnTicketImages(DefaultRecord.VersionProduct versionProduct) {
        List<DefaultRecord.Image> images = new ArrayList<>();

        if (versionProduct.version_image_src() != null) {
            DefaultRecord.Image uimage = new DefaultRecord.Image(null, versionProduct.version_image_src());
            images.add(uimage);
        }
        return images;
    }

    private String isAvailableTicket(DefaultRecord.VersionProduct versionProduct) {
        if (Integer.valueOf(versionProduct.stock()) > 0) {
            return Constants.TicketStatus.AVAILABLE.name();
        }
        return Constants.TicketStatus.UNAVAILABLE.name();
    }

    private boolean isAvailableTicketBoolean(DefaultRecord.VersionProduct versionProduct) {
        if (Integer.valueOf(versionProduct.stock()) > 0) {
            return true;
        }
        return false;
    }

    private int getVenueIdFromOneClicket(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket.location_id() != null) {
            return Integer.parseInt(productResponseOneClicket.location_id());
        } else if (productResponseOneClicket.stadium_id() != null) {
            return Integer.parseInt(productResponseOneClicket.stadium_id());
        }
        return 0;
    }

    private List<DefaultRecord.IdAndName> factoryCategory(DefaultRecord.ProductResponseOneClicket
                                                                  productResponseOneClicket) {
        String category = null;
        if (productResponseOneClicket.category_id().equals("794")) {
            category = Constants.SportCategory.SOCCER.name();
        } else if (productResponseOneClicket.category_id().equals("852")) {
            category = Constants.SportCategory.OPERA.name();
        } else if (productResponseOneClicket.category_id().equals("802")) {
            category = Constants.SportCategory.RUGBY.name();
        } else if (productResponseOneClicket.category_id().equals("801")) {
            category = Constants.SportCategory.TENNIS.name();
        } else if (productResponseOneClicket.category_id().equals("851")) {
            category = Constants.SportCategory.THEATRE.name();
        } else if (productResponseOneClicket.category_id().equals("944")) {
            category = Constants.SportCategory.MUSEUMS.name();
        } else if (productResponseOneClicket.category_id().equals("946")) {
            category = Constants.SportCategory.MUSIC.name();
        }
        return List.of(new DefaultRecord.IdAndName(Integer.parseInt(productResponseOneClicket.category_id() != null ? productResponseOneClicket.category_id() : "0"), category != null ? category : productResponseOneClicket.category_name()));
    }

    private List<DefaultRecord.IdAndName> factoryCategory(DefaultRecord.ProductResponseOneClicket
                                                                  productResponseOneClicket, List<DefaultRecord.TicketCategory> categories) {

        List<DefaultRecord.IdAndName> idAndNames = new ArrayList<>();

        String category = null;
        String productType = null;
        String competitionName = null;

        if (categories != null && !categories.isEmpty()) {
            productType = categories.get(0).product_type();
            competitionName = categories.get(0).name();
        }

        if (productType != null) {
            if (productType.equals("794")) {
                category = Constants.SportCategory.SOCCER.name();
            } else if (productType.equals("852")) {
                category = Constants.SportCategory.OPERA.name();
            } else if (productType.equals("802")) {
                category = Constants.SportCategory.RUGBY.name();
            } else if (productType.equals("801")) {
                category = Constants.SportCategory.TENNIS.name();
            } else if (productType.equals("851")) {
                category = Constants.SportCategory.THEATRE.name();
            } else if (productType.equals("944")) {
                category = Constants.SportCategory.MUSEUMS.name();
            } else if (productType.equals("946")) {
                category = Constants.SportCategory.MUSIC.name();
            }

            idAndNames.add(new DefaultRecord.IdAndName(Integer.parseInt(productType), category));
            idAndNames.add(new DefaultRecord.IdAndName(1, competitionName));
        }
        return idAndNames;
    }


    private DefaultRecord.Match factoryMatch(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        return new DefaultRecord.Match(factoryStart(productResponseOneClicket), null, factoryTeamHome(productResponseOneClicket), factoryTeamAway(productResponseOneClicket), 0, "");
    }

    private int factoryTeamHome(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket != null && productResponseOneClicket.teams() != null && !productResponseOneClicket.teams().isEmpty())
            return Integer.parseInt(productResponseOneClicket.teams().getFirst().team_id());
        return 0;
    }

    private int factoryTeamAway(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket != null && productResponseOneClicket.teams() != null && !productResponseOneClicket.teams().isEmpty() && productResponseOneClicket.teams().size() >= 2)
            return Integer.parseInt(productResponseOneClicket.teams().get(1).team_id());
        return 0;
    }

    private DefaultRecord.Start factoryStart(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {

        return new DefaultRecord.Start(null, LocalDateTime.parse(productResponseOneClicket.date().
                replace(" ", "T")).atOffset(ZoneOffset.UTC),
                LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC),
                LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC).toEpochSecond());
    }

    public Object orderBooking(DefaultRecord.OrderBooking orderBookingRequest) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.OrderResponse> responseBooking = null;
        OneclickOrderBookingRequest oneclicketRequest = buildServiceBookingRQ(orderBookingRequest);

        String uri = String.format(this.connectionParameters.endPoint() + oneclicketRequest.getQueryParam());
        responseBooking = makeRequest(uri, headers, DefaultRecord.OrderResponse.class, HttpMethod.POST);

        if (responseBooking != null && responseBooking.getStatusCode().is2xxSuccessful() &&
                responseBooking.getBody() != null &&
                responseBooking.getBody().data() != null) {
            return buildOderBookingResponse(responseBooking.getBody());
        }
        return null;
    }

    private DefaultRecord.OrderBookingResponse buildOderBookingResponse(DefaultRecord.OrderResponse
                                                                                oneClickOrderResponse) {
        return new DefaultRecord.OrderBookingResponse(
                new DefaultRecord.OrderDetails(
                        String.valueOf(oneClickOrderResponse.data().order_id()),
                        0.0,
                        "EUR",
                        oneClickOrderResponse.meta().status(),
                        List.of(oneClickOrderResponse.data().order_code())
                )
        );
    }


    private OneclickOrderBookingRequest buildServiceBookingRQ(DefaultRecord.OrderBooking orderBookingRequest) {

        List<Ticket> tickets = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        orderBookingRequest.order().products().forEach(
                order -> {
                    order.guests().forEach(guest -> {
                        tickets.add(ticket()
                                .first_name(guest.first_name())
                                .last_name(guest.last_name())
                                .birth_date(guest.birthDay().format(dtf))
                                .nationality_iso(guest.nationality())
                                .nationality("")
                                .address("")
                                .fan_card_first("")
                                .fan_card_second("")
                                .build());
                    });
                });

        return oneclickOrderBookingRequest()
                .version_id(String.valueOf(orderBookingRequest.order().products().getFirst().ticket_option()))
                .qty(String.valueOf(orderBookingRequest.order().products().getFirst().quantity()))
                .tickets(tickets)
                .build();
    }
}
