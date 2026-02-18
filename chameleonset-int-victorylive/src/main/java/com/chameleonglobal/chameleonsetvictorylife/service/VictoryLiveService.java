package com.chameleonglobal.chameleonsetvictorylife.service;

import com.chameleonglobal.chameleonsetvictorylife.domain.dto.Constants;
import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetvictorylife.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetvictorylife.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Service
public class VictoryLiveService {
    final CompanyintegratorCinRepository companyintegratorCinRepository;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    private DefaultRecord.ConnectionParameters connectionParameters;

    @Autowired
    private RestTemplate restTemplate;

    @Setter
    private String companyId;

    public VictoryLiveService(CompanyintegratorCinRepository companyintegratorCinRepository) {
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

            Map<String, CompanyintegratorparamCip> cipMap = companyintegratorparamCips.stream()
                    .collect(Collectors.toMap(c -> c.getId().getCipCode(), Function.identity(), (a, b) -> a));

            CompanyintegratorparamCip cipENDPOINT = cipMap.get(Constants.CONNECTION_PARAMS.URL.code);
            CompanyintegratorparamCip cipKey = cipMap.get(Constants.CONNECTION_PARAMS.KEY.code);
            CompanyintegratorparamCip cipXTOKEN = cipMap.get(Constants.CONNECTION_PARAMS.XTOKEN.code);
            CompanyintegratorparamCip cipTypeSell = cipMap.get(Constants.CONNECTION_PARAMS.TYPE_SELL.code);
            CompanyintegratorparamCip cipSellerId = cipMap.get(Constants.CONNECTION_PARAMS.SELLER_ID.code);

            if (cipENDPOINT == null || cipKey == null || cipXTOKEN == null)
                throw new Exception("One or more connection parameters not informed");

            this.connectionParameters = new DefaultRecord.ConnectionParameters(
                    cipENDPOINT.getId().getCipValue(),
                    cipKey.getId().getCipValue(),
                    cipXTOKEN.getId().getCipValue(),
                    cipSellerId.getId().getCipValue(),
                    cipTypeSell.getId().getCipValue()
            );
        }
    }

    public List<DefaultRecord.Country> listCountry(String companyID, String timeout) throws Exception {
        int actualPage = 1;

        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "venues?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        // Gera assinatura HMAC
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveCountryThread> tasks = new ArrayList<>();

        ResponseEntity<DefaultRecord.VenuesResponse> responseCountries = null;

        List<DefaultRecord.VenueVictoryLife> responseLocationList = new ArrayList<>();

        List<DefaultRecord.Country> countries = new ArrayList<>();

        String uri = String.format(this.connectionParameters.endPoint() + "venues");
        responseCountries = makeRequest(uri, headers, DefaultRecord.VenuesResponse.class, HttpMethod.GET);

        if (responseCountries != null && responseCountries.getStatusCode().is2xxSuccessful() &&
                responseCountries.getBody() != null &&
                responseCountries.getBody().venues() != null &&
                !responseCountries.getBody().venues().isEmpty())
            responseLocationList.addAll(responseCountries.getBody().venues());

        int totalPages = (int) Math.ceil(
                (double) responseCountries.getBody().total_entries() / responseCountries.getBody().per_page()
        );

        while (actualPage <= totalPages) {
            uri = String.format(this.connectionParameters.endPoint() + "venues?page=%d", actualPage);
            signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), uri);
            tasks.add(new VictoryLiveCountryThread(actualPage + "/" + totalPages, companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate, signature));
            actualPage++;
        }

        tasks.forEach(task -> {
            try {
                task.call();

                if (task.getVenuesCountry() != null && !task.getVenuesCountry().isEmpty()) {
                    log.info("thread {} - total {}", task.getName(), task.getVenuesCountry().size());
                    countries.addAll(task.getVenuesCountry());
                }

                Thread.sleep(Integer.parseInt(timeout));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        return countries;
    }

    public List<DefaultRecord.TeamInfo> listPerformers(String companyID, String timeout) throws Exception {
        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "performers?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);
        HttpHeaders headers = buildHttpHeader(signature);
        String uri = this.connectionParameters.endPoint() + "performers";

        ResponseEntity<DefaultRecord.PerformersResponse> responseTeamsAPI =
                makeRequest(uri, headers, DefaultRecord.PerformersResponse.class, HttpMethod.GET);

        List<DefaultRecord.TeamInfo> teamsList = new ArrayList<>();

        if (responseTeamsAPI != null && responseTeamsAPI.getStatusCode().is2xxSuccessful()
                && responseTeamsAPI.getBody() != null
                && responseTeamsAPI.getBody().performers() != null
                && !responseTeamsAPI.getBody().performers().isEmpty()) {

            int totalPages = (int) Math.ceil(
                    (double) responseTeamsAPI.getBody().total_entries()
                            / responseTeamsAPI.getBody().per_page());

            List<Integer> allPages = IntStream.rangeClosed(1, totalPages).boxed().toList();

            RateLimiter rateLimiter = new RateLimiter(100);
            ExecutorService executor = Executors.newFixedThreadPool(99);
            List<Integer> failedPages = Collections.synchronizedList(new ArrayList<>());

            int batchSize = 90;
            for (int i = 0; i < allPages.size(); i += batchSize) {
                int end = Math.min(i + batchSize, allPages.size());
                List<Integer> batch = allPages.subList(i, end);

                List<Callable<List<DefaultRecord.Performer>>> tasks = batch.stream()
                        .map(pageNum -> (Callable<List<DefaultRecord.Performer>>)
                                () -> fetchPerformersPage(pageNum, method, totalPages, failedPages, rateLimiter))
                        .toList();

                try {
                    List<Future<List<DefaultRecord.Performer>>> futures = executor.invokeAll(tasks);
                    for (Future<List<DefaultRecord.Performer>> future : futures) {
                        List<DefaultRecord.TeamInfo> newTeams = future.get().stream()
                                .filter(this::hasValidCategoryAndParent)
                                .map(this::factoryTeam)
                                .toList();
                        teamsList.addAll(newTeams);
                    }
                } catch (Exception e) {
                    log.error("Error processing performer batch (pages {} to {}): {}",
                            batch.getFirst(), batch.getLast(), e.getMessage(), e);
                }
            }

            if (!failedPages.isEmpty()) {
                log.warn("Retrying {} failed pages...", failedPages.size());
                List<Callable<List<DefaultRecord.Performer>>> retryTasks = failedPages.stream()
                        .map(pageNum -> (Callable<List<DefaultRecord.Performer>>)
                                () -> fetchPerformersPage(pageNum, method, totalPages, new ArrayList<>(), rateLimiter))
                        .toList();

                try {
                    List<Future<List<DefaultRecord.Performer>>> retryFutures = executor.invokeAll(retryTasks);
                    for (Future<List<DefaultRecord.Performer>> future : retryFutures) {
                        List<DefaultRecord.TeamInfo> newTeams = future.get().stream()
                                .filter(this::hasValidCategoryAndParent)
                                .map(this::factoryTeam)
                                .toList();
                        teamsList.addAll(newTeams);
                    }
                } catch (Exception e) {
                    log.error("Error processing retries: {}", e.getMessage(), e);
                }
            }

            executor.shutdown();
        }

        return teamsList;
    }

    private List<DefaultRecord.Performer> fetchPerformersPage(int pageNum, String method, int totalPages,
                                                              List<Integer> failedPages, RateLimiter rateLimiter) {
        try {
            String pageUri = String.format(this.connectionParameters.endPoint() + "performers?page=%d", pageNum);
            String pagePath = "performers?page=" + pageNum;
            String pageSignatureInput = method + " " + pagePath;
            String pageSignature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), pageSignatureInput);
            HttpHeaders pageHeaders = buildHttpHeader(pageSignature);

            rateLimiter.acquire();

            log.info("[{}] Fetching performers page {}/{}",
                    Thread.currentThread().getName(), pageNum, totalPages);

            ResponseEntity<DefaultRecord.PerformersResponse> pageResponse =
                    restTemplate.exchange(pageUri, HttpMethod.GET, buildHttpEntity(pageHeaders), DefaultRecord.PerformersResponse.class);

            if (pageResponse != null && pageResponse.getStatusCode().is2xxSuccessful()
                    && pageResponse.getBody() != null
                    && pageResponse.getBody().performers() != null) {
                return pageResponse.getBody().performers();
            } else {
                log.error("Unexpected response for page {}: {}", pageNum,
                        pageResponse != null ? pageResponse.getStatusCode() : "null");
            }
        } catch (HttpStatusCodeException ex){
            if (ex.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS) {
                failedPages.add(pageNum);
                log.warn("Page {} marked for retry later (HTTP 429)", pageNum);
            }
        } catch (Exception e) {
            log.error("Error fetching page {}: {}", pageNum, e.getMessage());
        }
        return Collections.emptyList();
    }

    public DefaultRecord.TeamInfo factoryTeam(DefaultRecord.Performer performer) {
        DefaultRecord.IdAndName category = null;
        DefaultRecord.IdAndName parentCategory = null;
        if (performer.category() != null) {
            category = new DefaultRecord.IdAndName(performer.category().id(), performer.category().name());

            if (performer.category().parent() != null) {
                parentCategory = new DefaultRecord.IdAndName(performer.category().parent().id(), performer.category().parent().name());
            }
        }

        return new DefaultRecord.TeamInfo(new DefaultRecord.IdAndName(performer.id(), performer.name()), category, parentCategory);
    }

    public boolean hasValidCategoryAndParent(DefaultRecord.Performer performer) {
        return performer.category() != null && performer.category().parent() != null;
    }

    public List<DefaultRecord.Venue> listVenues(String companyID, String timeout) throws Exception {
        int actualPage = 1;
        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "venues?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        // Gera assinatura HMAC
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);
        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveVenueThread> tasks = new ArrayList<>();

        ResponseEntity<DefaultRecord.VenuesResponse> responseLocation = null;

        List<DefaultRecord.VenueVictoryLife> responseLocationList = new ArrayList<>();

        List<DefaultRecord.Venue> venues = new ArrayList<>();

        String uri = String.format(this.connectionParameters.endPoint() + "venues");
        responseLocation = makeRequest(uri, headers, DefaultRecord.VenuesResponse.class, HttpMethod.GET);

        if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                responseLocation.getBody() != null &&
                responseLocation.getBody().venues() != null &&
                !responseLocation.getBody().venues().isEmpty())
            responseLocationList.addAll(responseLocation.getBody().venues());

        int totalPages = (int) Math.ceil(
                (double) responseLocation.getBody().total_entries() / responseLocation.getBody().per_page()
        );

        while (actualPage <= totalPages) {
            uri = String.format(this.connectionParameters.endPoint() + "venues?page=%d", actualPage);
            signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), uri);
            tasks.add(new VictoryLiveVenueThread(actualPage + "/" + totalPages, companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate, signature));

            actualPage++;
        }
        //List<DefaultRecord.Country> countries = listCountry(companyID);

        tasks.forEach(task -> {
            try {
                task.call(null);

                if (task.getVenues() != null && !task.getVenues().isEmpty()) {
                    venues.addAll(task.getVenues());
                }

                Thread.sleep(Integer.parseInt(timeout));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        List<DefaultRecord.Venue> venueListResponse = new ArrayList<>();

        log.info("Total of venues processed - {}", venues.size());

        List<DefaultRecord.Venue> venuesSorted = venues.stream().sorted((o1, o2) -> String.valueOf(o1.id()).compareTo(String.valueOf(o2.id()))).collect(Collectors.toList());

        // Initialize rate limiter for 100 calls per minute
        RateLimiter rateLimiter = new RateLimiter(100);
        ExecutorService executor = Executors.newFixedThreadPool(99);
        AtomicInteger currentLine = new AtomicInteger(0);
        int batchSize = 98;

        List<DefaultRecord.Venue> failedVenues = new ArrayList<>();

        for (int i = 0; i < venuesSorted.size(); i += batchSize) {
            int end = Math.min(i + batchSize, venuesSorted.size());
            List<DefaultRecord.Venue> batch = venuesSorted.subList(i, end);

            List<Callable<DefaultRecord.Venue>> callableTasks = new ArrayList<>();

            for (DefaultRecord.Venue venue : batch) {
                callableTasks.add(() -> {
                    int line = currentLine.getAndIncrement();
                    log.info("[{}/{}] Call venue configuration: {}", line, venues.size(), venue.name());

                    // Acquire a permit from the rate limiter before making the API call
                    rateLimiter.acquire();

                    try {
                        DefaultRecord.ConfigurationVenueResponse venueConfiguration = venueConfiguration(companyID, String.valueOf(venue.id()));
                        if (venueConfiguration != null) {
                            return factoryVenueWithIntegrator(venue, venueConfiguration);
                        }
                        return null;
                    } catch (Exception e) {
                        log.error("Error processing venue {}: {}", venue.id(), e.getMessage());
                        return null;
                    }
                });
            }

            try {
                List<Future<DefaultRecord.Venue>> futures = executor.invokeAll(callableTasks);

                for (int j = 0; j < futures.size(); j++) {
                    Future<DefaultRecord.Venue> future = futures.get(j);
                    try {
                        DefaultRecord.Venue res = future.get();
                        if (res != null) {
                            venueListResponse.add(res);
                        } else {
                            failedVenues.add(batch.get(j));
                        }
                    } catch (Exception e) {
                        log.error("Error getting future result for venue {}: {}", batch.get(j).id(), e.getMessage());
                        failedVenues.add(batch.get(j));
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        // Retry failed venues
        int maxRetries = 3;
        int retryCount = 0;
        while (!failedVenues.isEmpty() && retryCount < maxRetries) {
            retryCount++;
            log.info("Retrying {} failed venues, attempt {}", failedVenues.size(), retryCount);

            List<DefaultRecord.Venue> currentFailed = new ArrayList<>(failedVenues);
            failedVenues.clear();

            currentLine.set(0);

            for (int i = 0; i < currentFailed.size(); i += batchSize) {
                int end = Math.min(i + batchSize, currentFailed.size());
                List<DefaultRecord.Venue> batch = currentFailed.subList(i, end);

                List<Callable<DefaultRecord.Venue>> retryTasks = new ArrayList<>();

                for (DefaultRecord.Venue venue : batch) {
                    retryTasks.add(() -> {
                        int line = currentLine.getAndIncrement();
                        log.info("[{}/{}] Retrying venue configuration: {}", line, currentFailed.size(), venue.name());

                        // Acquire a permit from the rate limiter before making the API call
                        rateLimiter.acquire();

                        try {
                            DefaultRecord.ConfigurationVenueResponse venueConfiguration = venueConfiguration(companyID, String.valueOf(venue.id()));
                            if (venueConfiguration != null) {
                                return factoryVenueWithIntegrator(venue, venueConfiguration);
                            }
                            return null;
                        } catch (Exception e) {
                            log.error("Error retrying venue {}: {}", venue.id(), e.getMessage());
                            return null;
                        }
                    });
                }

                try {
                    List<Future<DefaultRecord.Venue>> futures = executor.invokeAll(retryTasks);

                    for (int j = 0; j < futures.size(); j++) {
                        Future<DefaultRecord.Venue> future = futures.get(j);
                        try {
                            DefaultRecord.Venue res = future.get();
                            if (res != null) {
                                venueListResponse.add(res);
                            } else {
                                failedVenues.add(batch.get(j));
                            }
                        } catch (Exception e) {
                            log.error("Error getting retry future result for venue {}: {}", batch.get(j).id(), e.getMessage());
                            failedVenues.add(batch.get(j));
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }

        if (!failedVenues.isEmpty()) {
            log.warn("Failed to process {} venues after {} retries", failedVenues.size(), maxRetries);
            // Optionally throw exception or handle remaining failures
        }

        executor.shutdown();

        return venueListResponse;
    }

    public DefaultRecord.ConfigurationVenueResponse venueConfiguration(String companyID, String venueId) throws Exception {
        int actualPage = 1;
        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "configurations?venue_id=" + venueId;
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        // Gera assinatura HMAC
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);
        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveVenueConfigurationThread> tasks = new ArrayList<>();

        ResponseEntity<DefaultRecord.ConfigurationVenueResponse> responseLocation = null;

        List<DefaultRecord.Venue> venues = new ArrayList<>();

        String uri = String.format(this.connectionParameters.endPoint() + "configurations?venue_id=%s", venueId);
        responseLocation = makeRequest(uri, headers, DefaultRecord.ConfigurationVenueResponse.class, HttpMethod.GET);

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                responseLocation.getBody() != null &&
                responseLocation.getBody().configurations() != null &&
                !responseLocation.getBody().configurations().isEmpty()) {
            return responseLocation.getBody();
        }


        return null;
    }

    public Set<DefaultRecord.TicketCategory> listsCategories(String companyID, String timeout) throws Exception {

        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "categories?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        // Gera assinatura HMAC
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);
        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveCategoriesThread> tasks = new ArrayList<>();
        ResponseEntity<DefaultRecord.CategoryResponse> responseCategories = null;
        List<DefaultRecord.Category> responseCategoryList = new ArrayList<>();
        Set<DefaultRecord.TicketCategory> categories = new HashSet<>();
        int actualPage = 1;

        String uri = String.format(this.connectionParameters.endPoint() + "categories");
        responseCategories = makeRequest(uri, headers, DefaultRecord.CategoryResponse.class, HttpMethod.GET);

        if (responseCategories != null && responseCategories.getStatusCode().is2xxSuccessful() &&
                responseCategories.getBody() != null &&
                responseCategories.getBody().categories() != null &&
                !responseCategories.getBody().categories().isEmpty())
            responseCategoryList.addAll(responseCategories.getBody().categories());

        int totalPages = (int) Math.ceil(
                (double) responseCategories.getBody().total_entries() / responseCategories.getBody().per_page()
        );

        while (actualPage <= totalPages) {
            uri = String.format(this.connectionParameters.endPoint() + "categories?page=%d", actualPage);
            signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), uri);
            tasks.add(new VictoryLiveCategoriesThread(companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate, signature));
            actualPage++;
        }

        tasks.forEach(task -> {
            try {
                task.call();
                if (task.getCategories() != null && !task.getCategories().isEmpty()) {
                    categories.addAll(task.getCategories());
                }
                Thread.sleep(Integer.parseInt(timeout));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        return categories;
    }

    public List<DefaultRecord.TicketCategory> listsCompetitions(String companyID, String timeout) throws Exception {

        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "categories?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;

        // Gera assinatura HMAC
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);
        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveCompetitionsThread> tasks = new ArrayList<>();
        ResponseEntity<DefaultRecord.CategoryResponse> responseCategories = null;
        List<DefaultRecord.Category> responseCategoryList = new ArrayList<>();
        List<DefaultRecord.TicketCategory> categories = new ArrayList<>();
        int actualPage = 1;

        String uri = String.format(this.connectionParameters.endPoint() + "categories");
        responseCategories = makeRequest(uri, headers, DefaultRecord.CategoryResponse.class, HttpMethod.GET);

        if (responseCategories != null && responseCategories.getStatusCode().is2xxSuccessful() &&
                responseCategories.getBody() != null &&
                responseCategories.getBody().categories() != null &&
                !responseCategories.getBody().categories().isEmpty())
            responseCategoryList.addAll(responseCategories.getBody().categories());

        int totalPages = (int) Math.ceil(
                (double) responseCategories.getBody().total_entries() / responseCategories.getBody().per_page()
        );

        while (actualPage <= totalPages) {
            uri = String.format(this.connectionParameters.endPoint() + "categories?page=%d", actualPage);
            signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), uri);
            tasks.add(new VictoryLiveCompetitionsThread(companyintegratorCinRepository, uri, companyID, this.connectionParameters, this.restTemplate, signature));
            actualPage++;
        }

        tasks.forEach(task -> {
            try {
                task.call();
                if (task.getCategories() != null && !task.getCategories().isEmpty()) {
                    categories.addAll(task.getCategories());
                }
                Thread.sleep(Integer.parseInt(timeout));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

//        Set<String> allowedCategories = Set.of(
//                "Soccer", "Auto Racing", "Concerts", "Entertainment Shows", "Special Events",
//                "Softball", "Tennis", "Sports", "Golf", "International Games", "Baseball",
//                "Extreme Sports", "Skating", "Lacrosse", "Fighting", "Basketball",
//                "Movies", "Hockey", "Football", "Theatre"
//        );

//        categories.removeIf(category -> !allowedCategories.contains(category.name()));

        return categories;
    }

    public DefaultRecord.TicketCategory listsCategoriesById(String companyID, String categoryId, String timeout) throws Exception {

        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "categories/" + categoryId;
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        ResponseEntity<DefaultRecord.Category> responseLocation = null;

        DefaultRecord.TicketCategory category = null;

        String url = this.connectionParameters.endPoint() + "categories/" + categoryId;

        responseLocation = makeRequest(url, headers, DefaultRecord.Category.class, HttpMethod.GET);

        if (responseLocation.getStatusCode().is2xxSuccessful() && responseLocation.getBody() != null)
            category = factoryTicketCategory(responseLocation.getBody());

        return category;
    }

    private DefaultRecord.TicketCategory factoryTicketCategory(DefaultRecord.Category body) {
        return null;
    }

    public List<DefaultRecord.TicketCategory> categories() throws Exception {

        loadConnectionParameters();
        int actualPage = 1;

        String path = String.format(this.connectionParameters.endPoint().replace("https://", "") + "getCategories?page=%d", actualPage);

        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        ResponseEntity<DefaultRecord.ListOneclicketCategories> responseLocation = null;
        List<DefaultRecord.OneclicketCategories> responseCategoryList = new ArrayList<>();
        List<DefaultRecord.TicketCategory> categories = new ArrayList<>();

        do {
            String uri = String.format(this.connectionParameters.endPoint() + "getCategories?page=%d", actualPage);
            responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);
            actualPage++;

            if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                    responseLocation.getBody() != null &&
                    responseLocation.getBody().data() != null &&
                    !responseLocation.getBody().data().isEmpty())
                responseCategoryList.addAll(responseLocation.getBody().data());
        }
        while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages());

        if (responseCategoryList != null && !responseCategoryList.isEmpty())
            responseCategoryList.forEach(categorie -> categories.add(factoryCategorie(categorie)));

        return categories;
    }

    public DefaultRecord.Venue venueById(long venueId, String timeout) throws Exception {

        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "venues/" + venueId;
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        ResponseEntity<DefaultRecord.VenueVictoryLife> responseLocation = null;

        DefaultRecord.Venue venue = null;

        String url = this.connectionParameters.endPoint() + "venues/" + venueId;

        responseLocation = makeRequest(url, headers, DefaultRecord.VenueVictoryLife.class, HttpMethod.GET);

        if (responseLocation.getStatusCode().is2xxSuccessful() && responseLocation.getBody() != null)
            venue = factoryVenue(responseLocation.getBody());

        return venue;
    }

    public List<DefaultRecord.Product> listProducts(String companyID, String timeout) throws Exception {
        loadConnectionParameters();
        int actualPage = 1;
        String path = this.connectionParameters.endPoint().replace("https://", "") + "events?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        List<VictoryLiveEventThread> tasks = new ArrayList<>();
        List<DefaultRecord.Product> products = new ArrayList<>();
        ResponseEntity<DefaultRecord.EventResponse> responseProductAPI = null;
        List<DefaultRecord.Product> responseProducts = new ArrayList<>();

        String uri = String.format(this.connectionParameters.endPoint() + "events");
        responseProductAPI = makeRequest(uri,
                headers,
                DefaultRecord.EventResponse.class,
                HttpMethod.GET);

        if (responseProductAPI != null && responseProductAPI.getStatusCode().is2xxSuccessful() &&
                responseProductAPI.getBody() != null &&
                responseProductAPI.getBody().events() != null &&
                !responseProductAPI.getBody().events().isEmpty()) {
            List<DefaultRecord.Event> responseEvents = responseProductAPI.getBody().events();

            responseEvents.forEach(eventResponse -> {
                responseProducts.add(factoryProduct(eventResponse));
            });
        }

        int totalPages = (int) Math.ceil(
                (double) responseProductAPI.getBody().total_entries() / responseProductAPI.getBody().per_page()
        );

        while (actualPage <= totalPages) {
            uri = String.format(this.connectionParameters.endPoint() + "events?page=%d", actualPage);
            signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), uri);
            tasks.add(new VictoryLiveEventThread(actualPage + "/" + totalPages, this.companyintegratorCinRepository, uri, this.companyId, this.connectionParameters, restTemplate, signature));
            actualPage++;
        }

        tasks.forEach(task -> {
            try {
                task.call();
                if (task.getProducts() != null && !task.getProducts().isEmpty()) {
                    products.addAll(task.getProducts());
                }
                Thread.sleep(Integer.parseInt(timeout));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        List<DefaultRecord.Product> productsFiltered = products.stream().filter(product -> product.match() != null).toList();

        log.info("Total of products processed - {}", productsFiltered.size());

        return productsFiltered;
    }

    public List<DefaultRecord.AvailTicket> availableTikets(String productId, String timeout) throws Exception {
        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "listings?event_id=" + productId;
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        List<DefaultRecord.AvailTicket> availTickets = new ArrayList<>();

        String url = this.connectionParameters.endPoint() + "listings?event_id=" + productId;

        ResponseEntity<DefaultRecord.TicketResponse> productResponseById = makeRequest(url,
                headers, DefaultRecord.TicketResponse.class, HttpMethod.GET);

        if (productResponseById.getStatusCode().is2xxSuccessful() && productResponseById.getBody() != null &&
                productResponseById.getBody().ticket_groups() != null && !productResponseById.getBody().ticket_groups().isEmpty())
            productResponseById.getBody().ticket_groups().forEach(ticketGroup -> {
                DefaultRecord.TicketQuoteResponse ticketQuoteResponse = null;
                availTickets.add(factoryAvailTicket(ticketGroup, ticketQuoteResponse));
            });

        //We need to mask some item
        if (companyId.equalsIgnoreCase("60530ce4-dbe7-47bb-bce6-6f1543fe2f9f") && productId.equalsIgnoreCase("3150149")) {
            if (availTickets.size() > 3) {
                availTickets.removeIf(event -> availTickets.indexOf(event) >= 3);

                List<DefaultRecord.AvailTicket> renewList = new ArrayList<>();

                List<String> namesTickets = List.of("Early Bird!", "Advanced Rate", "Standard Rate");
                List<BigDecimal> valueTickets = List.of(BigDecimal.valueOf(1295), BigDecimal.valueOf(1495), BigDecimal.valueOf(1695));

                availTickets.forEach(availTicket -> {
                    int index = availTickets.indexOf(availTicket);

                    DefaultRecord.TicketOption ticketOptionDefault = availTicket.ticket_options().getFirst();

                    List<DefaultRecord.TicketOption> renew_ticket_options = new ArrayList<>();
                    renew_ticket_options.add(new DefaultRecord.TicketOption(
                            ticketOptionDefault.id(),
                            ticketOptionDefault.ticket_category(),
                            namesTickets.get(index),
                            valueTickets.get(index),
                            ticketOptionDefault.available(),
                            ticketOptionDefault.max_purchase_qty(),
                            ticketOptionDefault.delivery_methods(),
                            ticketOptionDefault.notes(),
                            ticketOptionDefault.session_name()
                    ));

                    renewList.add(new DefaultRecord.AvailTicket(
                            availTicket.id(),
                            availTicket.status(),
                            renew_ticket_options,
                            List.of(new DefaultRecord.Image("IMG", "https://staydium-travel.s3.us-east-2.amazonaws.com/images/venues/hotel_alba/Hotel+Alba.jpg"))
                    ));
                });

                availTickets.clear();
                availTickets.addAll(renewList);
            }
        }

        return availTickets.stream()
                .sorted(Comparator.comparing(option -> option.ticket_options().getFirst().name()))
                .collect(Collectors.toList());
    }

    public DefaultRecord.Product product(long productId, String timeout) throws Exception {
        loadConnectionParameters();
        String path = this.connectionParameters.endPoint().replace("https://", "") + "events/" + productId;
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        String url = this.connectionParameters.endPoint() + "events/" + productId;

        ResponseEntity<DefaultRecord.Event> productResponseById = makeRequest(url,
                headers, DefaultRecord.Event.class, HttpMethod.GET);

        if (productResponseById.getStatusCode().is2xxSuccessful() && productResponseById.getBody() != null)
            if (productResponseById.getBody() != null)
                return factoryProduct(productResponseById.getBody());

        return null;
    }

    public DefaultRecord.ClientResponse clients(List<DefaultRecord.GuestIntegrations> guests) throws Exception {
        loadConnectionParameters();

        DefaultRecord.ClientsRequest clientsRequest = buildClientRequest(guests);
        String requestBody = new ObjectMapper().writeValueAsString(clientsRequest);

        String path = this.connectionParameters.endPoint().replace("https://", "") + "clients?" + requestBody;
        String method = "POST";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);

        String url = this.connectionParameters.endPoint() + "clients?";

        try {
            ResponseEntity<DefaultRecord.ClientResponse> clientsResponse = makeRequest(url,
                    requestBody, headers, DefaultRecord.ClientResponse.class, HttpMethod.POST);
            if (clientsResponse != null && clientsResponse.hasBody()) {
                return clientsResponse.getBody();
            }
        } catch (Exception e) {
            throw new RuntimeException("Client not inserted");
        }
        return null;

    }

    public DefaultRecord.TicketQuoteResponse taxQuotes(DefaultRecord.ProductBookingRequest productBookingRequest) throws Exception {
        loadConnectionParameters();
        DefaultRecord.TaxQuoteRequest taxQuoteRequest = buildTaxQuoteRequest(productBookingRequest);
        String requestBody = new ObjectMapper().writeValueAsString(taxQuoteRequest);
        String path = this.connectionParameters.endPoint().replace("https://", "") + "tax_quotes?" + requestBody;
        String method = "POST";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        String url = this.connectionParameters.endPoint() + "tax_quotes?";

        try {
            ResponseEntity<DefaultRecord.TicketQuoteResponse> ticketQuoteResponseResponseEntity = makeRequest(url,
                    requestBody, headers, DefaultRecord.TicketQuoteResponse.class, HttpMethod.POST);

            if (ticketQuoteResponseResponseEntity != null && ticketQuoteResponseResponseEntity.hasBody()) {
                return ticketQuoteResponseResponseEntity.getBody();
            }
        } catch (Exception e) {
            throw new RuntimeException("Tax Quote do not exists");
        }
        return null;

    }

    public DefaultRecord.TicketQuoteResponse deliverySuggests(DefaultRecord.ProductBookingRequest productBookingRequest) throws Exception {
        loadConnectionParameters();
        DefaultRecord.TaxQuoteRequest taxQuoteRequestRequest = buildTaxQuoteRequest(productBookingRequest);
        String requestBody = new ObjectMapper().writeValueAsString(taxQuoteRequestRequest);
        String path = this.connectionParameters.endPoint().replace("https://", "") + "/shipments/suggestion?" + requestBody;
        String method = "POST";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        String url = this.connectionParameters.endPoint() + "tax_quotes?";

        try {
            ResponseEntity<DefaultRecord.TicketQuoteResponse> ticketQuoteResponseResponseEntity = makeRequest(url,
                    requestBody, headers, DefaultRecord.TicketQuoteResponse.class, HttpMethod.POST);

            if (ticketQuoteResponseResponseEntity != null && ticketQuoteResponseResponseEntity.hasBody()) {
                return ticketQuoteResponseResponseEntity.getBody();
            }
        } catch (Exception e) {
            throw new RuntimeException("Tax Quote do not exists");
        }
        return null;

    }

    private DefaultRecord.ClientsRequest buildClientRequest(List<DefaultRecord.GuestIntegrations> guests) {
        if (!CollectionUtils.isEmpty(guests)) {
            List<DefaultRecord.PhoneNumberGuest> phones = new ArrayList<>();
            List<DefaultRecord.EmailAddressGuest> emails = new ArrayList<>();
            DefaultRecord.ClientsRequest clientsRequest = new DefaultRecord.ClientsRequest(new ArrayList<>());
            DefaultRecord.GuestIntegrations guestFirst = guests.getFirst();
            if (guestFirst.phone() != null && !guestFirst.phone().isEmpty())
                phones.add(new DefaultRecord.PhoneNumberGuest("principal", "5", guestFirst.phone(), "", true));

            if (guestFirst.email() != null && !guestFirst.email().isEmpty())
                emails.add(new DefaultRecord.EmailAddressGuest(guestFirst.email(), "primary", true));

            guests.forEach(guest -> {
                clientsRequest.clients().add(new DefaultRecord.Client(guest.first_name(), emails, phones));
            });

            return clientsRequest;
        }
        return null;
    }

    private DefaultRecord.TaxQuoteRequest buildTaxQuoteRequest(DefaultRecord.ProductBookingRequest productBookingRequest) {
        if (productBookingRequest != null) {
            DefaultRecord.TaxQuoteRequest taxQuoteRequest = new DefaultRecord.TaxQuoteRequest(
                    productBookingRequest.ticket_option(),
                    productBookingRequest.quantity(),
                    null
            );
            return taxQuoteRequest;
        }
        return null;
    }

    private DefaultRecord.TaxQuoteRequest buildDeliverySuggest(DefaultRecord.ProductBookingRequest productBookingRequest) {
        if (productBookingRequest != null) {
            DefaultRecord.TaxQuoteRequest taxQuoteRequest = new DefaultRecord.TaxQuoteRequest(
                    productBookingRequest.ticket_option(),
                    productBookingRequest.quantity(),
                    null
            );
            return taxQuoteRequest;
        }
        return null;
    }

    private HttpHeaders buildHttpHeader(String xSignature) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("X-Signature", xSignature);
        headers.add("X-Token", connectionParameters.xToken());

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

    private DefaultRecord.Venue factoryVenue(DefaultRecord.VenueVictoryLife venueVictoryLife) {
        return new DefaultRecord.Venue(venueVictoryLife.id(), venueVictoryLife.name(), venueVictoryLife.address().extended_address(), venueVictoryLife.location(), new DefaultRecord.Coordinates(BigDecimal.valueOf(venueVictoryLife.address().latitude()), BigDecimal.valueOf(venueVictoryLife.address().longitude())), venueVictoryLife.address().postal_code(), venueVictoryLife.address().location(), 0, null, null);
    }

    private DefaultRecord.Venue factoryVenueWithIntegrator(DefaultRecord.Venue venue, DefaultRecord.ConfigurationVenueResponse configurationVenueResponse) {
        String address = venue.address();
        if ((!StringUtils.hasText(address)) && (!CollectionUtils.isEmpty(configurationVenueResponse.configurations())))
            if (StringUtils.hasText(configurationVenueResponse.configurations().getFirst().venue().street_address()))
                address = configurationVenueResponse.configurations().getFirst().venue().street_address();

        return new DefaultRecord.Venue(venue.id(), venue.name(), address,
                venue.description(), venue.coordinates(), venue.postcode(), venue.city(), venue.country(), venue.images(),
                buildIntegrator(venue, configurationVenueResponse));
    }

    private DefaultRecord.IntegrationInfo buildIntegrator(DefaultRecord.Venue venue, DefaultRecord.ConfigurationVenueResponse configurationVenueResponse) {
        return new DefaultRecord.IntegrationInfo(Constants.INTEGRATOR.VICTORYLIVE, configurationVenueResponse.configurations().getFirst().id(), venue.id());
    }

    private DefaultRecord.TicketCategory factoryCategorie(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.TicketCategory(Integer.valueOf(oneclicketCategory.id()), oneclicketCategory.parent_id(), 0, oneclicketCategory.name(), null, null, null);
    }

    private DefaultRecord.ProductImage factoryImage(DefaultRecord.Event event) {
        if (event.configuration().seating_chart() != null && event.configuration().seating_chart().medium() != null && !event.configuration().seating_chart().medium().equalsIgnoreCase("null")) {
            return new DefaultRecord.ProductImage(event.configuration().seating_chart().medium(), null);
        }
        return null;
    }

    private DefaultRecord.AvailTicket factoryAvailTicket(DefaultRecord.TicketGroup ticket, DefaultRecord.TicketQuoteResponse ticketQuoteResponse) {
        return new DefaultRecord.AvailTicket(
                ticket.id(),
                isAvailableTicket(ticket),
                returnTicketOptions(ticket, ticketQuoteResponse),
                null
        );
    }

    private List<DefaultRecord.TicketOption> returnTicketOptions(DefaultRecord.TicketGroup versionProduct, DefaultRecord.TicketQuoteResponse ticketQuoteResponse) {
        List<DefaultRecord.TicketOption> ticketOptios = new ArrayList<>();
        List<Integer> deliveryMethods = new ArrayList<>();

        if (versionProduct != null) {
            Constants.DELIVERY_METHOD deliveryMethod = null;
            if (versionProduct.format() != null) {
                if (versionProduct.format().equalsIgnoreCase(Constants.DELIVERY_METHOD.TM_MOBILE.label))
                    deliveryMethod = Constants.DELIVERY_METHOD.TM_MOBILE;

                if (versionProduct.format().equalsIgnoreCase(Constants.DELIVERY_METHOD.PHYSICAL.label))
                    deliveryMethod = Constants.DELIVERY_METHOD.PHYSICAL;

                if (versionProduct.format().equalsIgnoreCase(Constants.DELIVERY_METHOD.FLASH_SEATS.label))
                    deliveryMethod = Constants.DELIVERY_METHOD.FLASH_SEATS;

                if (versionProduct.format().equalsIgnoreCase(Constants.DELIVERY_METHOD.ETICKET.label))
                    deliveryMethod = Constants.DELIVERY_METHOD.ETICKET;


                if (versionProduct.format().equalsIgnoreCase(Constants.DELIVERY_METHOD.AXS.label))
                    deliveryMethod = Constants.DELIVERY_METHOD.AXS;
                if (deliveryMethod != null) {
                    switch (deliveryMethod) {
                        case TM_MOBILE ->
                                deliveryMethods.add(Constants.DELIVERY_METHOD.TM_MOBILE.value);
                        case PHYSICAL ->
                                deliveryMethods.add(Constants.DELIVERY_METHOD.PHYSICAL.value);
                        case FLASH_SEATS ->
                                deliveryMethods.add(Constants.DELIVERY_METHOD.FLASH_SEATS.value);
                        case ETICKET ->
                                deliveryMethods.add(Constants.DELIVERY_METHOD.ETICKET.value);
                        case AXS -> deliveryMethods.add(Constants.DELIVERY_METHOD.AXS.value);
                        default ->
                                throw new IllegalStateException("Unexpected value: " + Constants.DELIVERY_METHOD.values());
                    }
                }

                String ticketName = (versionProduct.section() != null ? "Section " + versionProduct.section() + " - " : "") +
                        (versionProduct.row() != null ? "Row " + versionProduct.row() : "") +
                        (versionProduct.seat_numbers() != null ? "Seat Number " + versionProduct.seat_numbers() : "");

                DefaultRecord.TicketOption ticketOption = new DefaultRecord.TicketOption(
                        versionProduct.id(),
                        0,
                        ticketName,
                        versionProduct.wholesale_price() > 0 ? BigDecimal.valueOf(versionProduct.wholesale_price()) : null,
                        isAvailableTicketBoolean(versionProduct),
                        versionProduct.available_quantity(),
                        deliveryMethods,
                        versionProduct.public_notes() != null ? versionProduct.public_notes() : "",
                        versionProduct.session_name() != null ? versionProduct.session_name() : ""
                );

                if (ticketOption.price() != null) {
                    ticketOptios.add(ticketOption);
                }
                return ticketOptios;
            }
        }
        return null;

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

    private String isAvailableTicket(DefaultRecord.TicketGroup versionProduct) {
        if (Integer.valueOf(versionProduct.available_quantity()) > 0) {
            return Constants.TicketStatus.AVAILABLE.name();
        }
        return Constants.TicketStatus.UNAVAILABLE.name();
    }

    private boolean isAvailableTicketBoolean(DefaultRecord.TicketGroup ticketDetails) {
        if (Integer.valueOf(ticketDetails.available_quantity()) > 0) {
            return true;
        }
        return false;
    }

    private DefaultRecord.Start factoryStart(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {

        return new DefaultRecord.Start(null, LocalDateTime.parse(productResponseOneClicket.date().
                replace(" ", "T")).atOffset(ZoneOffset.UTC),
                LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC),
                LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC).toEpochSecond());
    }

    public Object orderBooking(DefaultRecord.OrderBooking orderBookingRequest, String timeout) throws Exception {
        loadConnectionParameters();

        Constants.DELIVERY_METHOD deliveredMethod = Arrays.stream(Constants.DELIVERY_METHOD.values()).filter(deliveryMethod -> deliveryMethod.value == orderBookingRequest.order().products().getFirst().delivery_method()).findFirst().orElse(null);

        DefaultRecord.ClientResponse clientResponse = clients(orderBookingRequest.order().products().getFirst().guests());
        DefaultRecord.TicketQuoteResponse ticketQuoteResponse = taxQuotes(orderBookingRequest.order().products().getFirst());
        DefaultRecord.OrdersRequest ordersRequest = buildOrderRequest(clientResponse, ticketQuoteResponse, deliveredMethod);
        String requestBody = new ObjectMapper().writeValueAsString(ordersRequest);


        String path = this.connectionParameters.endPoint().replace("https://", "") + "orders?" + requestBody;
        String method = "POST";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        ResponseEntity<DefaultRecord.OrderResponse> responseBooking = null;
        try {
            String uri = this.connectionParameters.endPoint() + "orders?";

            responseBooking = makeRequest(uri, requestBody, headers, DefaultRecord.OrderResponse.class, HttpMethod.POST);

            if (responseBooking != null && responseBooking.getStatusCode().is2xxSuccessful() &&
                    responseBooking.getBody() != null &&
                    responseBooking.getBody().orders() != null && !responseBooking.getBody().orders().isEmpty()) {
                return buildOderBookingResponse(responseBooking.getBody().orders().getFirst());
            }
        } catch (Exception e) {
            throw new RuntimeException("Booking Failled on VIctoryLiveService", e);
        }
        return null;
    }

    public DefaultRecord.OrderRead findOrder(String orderId) throws Exception {
        loadConnectionParameters();

        String path = this.connectionParameters.endPoint().replace("https://", "") + "orders/" + orderId + "?";
        String method = "GET";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        ResponseEntity<DefaultRecord.OrderRead> responseBooking = null;
        try {
            String uri = this.connectionParameters.endPoint() + "orders/" + orderId + "?";
            responseBooking = makeRequest(uri, headers, DefaultRecord.OrderRead.class, HttpMethod.GET);

            if (responseBooking != null && responseBooking.getStatusCode().is2xxSuccessful() &&
                    responseBooking.getBody() != null) {
                return responseBooking.getBody();
            }

        } catch (Exception e) {
            throw new RuntimeException("Booking Failled on VIctoryLiveService", e);
        }

        return null;
    }

    public Object orderBookingCancel(DefaultRecord.CancelBookingRequest cancelBookingRequest, String timeout) throws Exception {
        loadConnectionParameters();


        DefaultRecord.OrderRead readOrder = findOrder(cancelBookingRequest.bookingRecordId());

        DefaultRecord.OrdersRequestCancel ordersRequest = buildOrderCancelRequest(readOrder);
        String requestBody = new ObjectMapper().writeValueAsString(ordersRequest);

        String path = this.connectionParameters.endPoint().replace("https://", "") + "orders/" + cancelBookingRequest.bookingRecordId() + "/cancel?" + requestBody;
        String method = "POST";
        String requestSignatureInput = method + " " + path;
        String signature = LibraryCommons.generateHmacSha256Signature(connectionParameters.key(), requestSignatureInput);

        HttpHeaders headers = buildHttpHeader(signature);
        ResponseEntity<DefaultRecord.OrderRead> responseBooking = null;

        try {
            String uri = this.connectionParameters.endPoint() + "orders/" + cancelBookingRequest.bookingRecordId() + "/cancel?";

            responseBooking = makeRequest(uri, requestBody, headers, DefaultRecord.OrderRead.class, HttpMethod.POST);

            if (responseBooking != null && responseBooking.getStatusCode().is2xxSuccessful() &&
                    responseBooking.getBody() != null) {
                if (responseBooking.getBody().seller_state().equalsIgnoreCase(Constants.OrderStatus.CANCELED.name())) {
                    return responseBooking.getBody();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Booking Failled on VIctoryLiveService", e);
        }
        return null;
    }

    private DefaultRecord.OrdersRequest buildOrderRequest(DefaultRecord.ClientResponse clientResponse, DefaultRecord.TicketQuoteResponse ticketQuoteResponse, Constants.DELIVERY_METHOD deliveredMethod) {
        if (clientResponse != null && ticketQuoteResponse != null) {
            DefaultRecord.OrdersRequest ordersRequest = new DefaultRecord.OrdersRequest(new ArrayList<>());
            ordersRequest.orders().add(createOrder(clientResponse, ticketQuoteResponse, deliveredMethod));

            return ordersRequest;
        }

        return null;
    }

    private DefaultRecord.OrdersRequestCancel buildOrderCancelRequest(DefaultRecord.OrderRead cancelBookingRequest) throws Exception {
        if (cancelBookingRequest != null &&
                cancelBookingRequest.buyer() != null && cancelBookingRequest.created_by() != null && cancelBookingRequest.created_by().brokerage_id() != null) {
            DefaultRecord.OrdersRequestCancel ordersRequestCancel = new DefaultRecord.OrdersRequestCancel(
                    "Other",
                    cancelBookingRequest.items().getFirst().ticket_group().brokerage_id()
            );
            return ordersRequestCancel;
        }
        return null;
    }

    private DefaultRecord.Order createOrder(DefaultRecord.ClientResponse clientResponse, DefaultRecord.TicketQuoteResponse ticketQuoteResponse, Constants.DELIVERY_METHOD deliveredMethod) {
        List<DefaultRecord.ShippedItem> shippedItemList = buildShippedItem(clientResponse, ticketQuoteResponse, deliveredMethod);

        if (!CollectionUtils.isEmpty(shippedItemList)) {
            return new DefaultRecord.Order(
                    shippedItemList,
                    buildPaymentType(calculateTotalOfShippedItems(shippedItemList)),
                    ticketQuoteResponse.wholesale().service_fee(),
                    ticketQuoteResponse.wholesale().tax(),
                    ticketQuoteResponse.tax_signature(),
                    Long.parseLong(clientResponse.clients().getFirst().id()),
                    clientResponse.clients().getFirst().primary_phone_number().number(),
                    "Booked by stadium",
                    "Booked by stadium",
                    Long.parseLong(connectionParameters.sellerId())
            );
        }

        return null;
    }

    private double calculateTotalOfShippedItems(List<DefaultRecord.ShippedItem> shippedItems) {
        return shippedItems.stream()
                .filter(shippedItem -> shippedItem != null && shippedItem.items() != null && !shippedItem.items().isEmpty())
                .flatMap(shippedItem -> shippedItem.items().stream())
                .filter(Objects::nonNull)
                .mapToDouble(item -> item.price() * item.quantity())
                .sum();
    }

    private List<DefaultRecord.Payment> buildPaymentType(double total) {
        return new ArrayList<>(List.of(new DefaultRecord.Payment("offline", true, total)));
    }

    private List<DefaultRecord.ShippedItem> buildShippedItem(DefaultRecord.ClientResponse clientResponse, DefaultRecord.TicketQuoteResponse ticketQuoteResponse, Constants.DELIVERY_METHOD deliveredMethod) {
        List<DefaultRecord.ShippedItem> shippedItems = new ArrayList<>();
        if (deliveredMethod != null && !deliveredMethod.equals(Constants.DELIVERY_METHOD.PHYSICAL) && !deliveredMethod.equals(Constants.DELIVERY_METHOD.FLASH_SEATS)) {
            shippedItems.add(new DefaultRecord.ShippedItem(buildItem(ticketQuoteResponse), deliveredMethod.label, null, null, null, clientResponse.clients().getFirst().name(), createEmailAddressAtributtes(clientResponse.clients().getFirst().primary_email_address())));
            return shippedItems;
        } else if (deliveredMethod.equals(Constants.DELIVERY_METHOD.FLASH_SEATS)) {
            shippedItems.add(new DefaultRecord.ShippedItem(buildItem(ticketQuoteResponse), "FlashSeats", null, buildAddressAtribute(), buildPhoneNumberAtributes(), "Staydium Travel", null));
            return shippedItems;
        } else if (deliveredMethod.equals(Constants.DELIVERY_METHOD.PHYSICAL)) {
            shippedItems.add(new DefaultRecord.ShippedItem(buildItem(ticketQuoteResponse), "FedEx", "FedEx", buildAddressAtribute(), buildPhoneNumberAtributes(), "Staydium Travel", null));
            return shippedItems;
        }
        return null;
    }

    private DefaultRecord.PhoneNumberAttributes buildPhoneNumberAtributes() {
        return new DefaultRecord.PhoneNumberAttributes("44", "7717 771853", false);
    }

    private DefaultRecord.AddressAttributes buildAddressAtribute() {
        return new DefaultRecord.AddressAttributes(
                "70 Middle Neck Road",
                "Suite 8",
                "Great Neck Road",
                "NY",
                "11021",
                "US",
                "Work",
                true
        );
    }

    private DefaultRecord.EmailAddressAtributes createEmailAddressAtributtes(DefaultRecord.EmailAddress emailAddress) {
        return new DefaultRecord.EmailAddressAtributes(emailAddress.address());
    }

    private List<DefaultRecord.Item> buildItem(DefaultRecord.TicketQuoteResponse ticketQuoteResponse) {
        List<DefaultRecord.Item> ticketItems = new ArrayList<>();
        ticketItems.add(new DefaultRecord.Item(ticketQuoteResponse.ticket_group_id(), ticketQuoteResponse.quantity(), ticketQuoteResponse.wholesale().total()));
        return ticketItems;
    }

    private DefaultRecord.OrderBookingResponse buildOderBookingResponse(DefaultRecord.OrderBookedResponse victoryLiveBookingResponse) {
        return new DefaultRecord.OrderBookingResponse(
                new DefaultRecord.OrderDetails(
                        String.valueOf(victoryLiveBookingResponse.id()),
                        victoryLiveBookingResponse.balance() != null ? Double.valueOf(victoryLiveBookingResponse.balance()) : 0.0,
                        "USD",
                        victoryLiveBookingResponse.buyer_state() != null ? victoryLiveBookingResponse.buyer_state() : "",
                        (victoryLiveBookingResponse.items() != null && !victoryLiveBookingResponse.items().isEmpty() &&
                                victoryLiveBookingResponse.items().getFirst().ticket_group() != null &&
                                victoryLiveBookingResponse.items().getFirst().ticket_group().external_notes() != null)
                                ? List.of(victoryLiveBookingResponse.items().getFirst().ticket_group().external_notes())
                                : List.of()
                )
        );
    }

    private String buildServiceBookingRQ(DefaultRecord.OrderBooking orderBookingRequest) {

        List<String> tickets = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        orderBookingRequest.order().products().forEach(
                order -> {
                    order.guests().forEach(guest -> {
                        tickets.add(null);
                    });
                });

        return null;
    }

    private DefaultRecord.Product factoryProduct(DefaultRecord.Event event) {
        return new DefaultRecord.Product(
                (int) event.id(),
                event.name(),
                event.category().name(),
                event.category().slug(),
                event.performances().size() > 1 ? factoryMatch(event) : factoryMatchWithoutTeam(event),
                StringUtils.hasText(event.notes()) ? event.notes() : "",
                StringUtils.hasText(event.notes()) ? event.notes() : buildNotes(),
                buildEventEve(event),
                null,
                null,
                event.products_eticket_count(),
                event.products_count(),
                event.venue().id(),
                factoryCategory(event.category()),
                event.configuration() != null ? factoryImage(event) : null);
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

    private DefaultRecord.EventItem buildEventEve(DefaultRecord.Event event) {
        return new DefaultRecord.EventItem(buildEventSubItem(event));
    }

    private DefaultRecord.EventSubItem buildEventSubItem(DefaultRecord.Event event) {
        return new DefaultRecord.EventSubItem(factoryStart(event), factoryStart(event));
    }

    private DefaultRecord.Match factoryMatchWithoutTeam(DefaultRecord.Event event) {
        return new DefaultRecord.Match(factoryStart(event), null, 0, 0, Integer.valueOf(event.category().id()), event.state());
    }


    private DefaultRecord.Match factoryMatch(DefaultRecord.Event event) {
        return new DefaultRecord.Match(factoryStart(event),
                null,
                event.performances().getFirst().performer().id(),
                event.performances().get(1).performer().id(),
                Integer.valueOf(event.category().id()), event.state());
    }

    private List<DefaultRecord.IdAndName> factoryCategory(DefaultRecord.Category categories) {

        List<DefaultRecord.IdAndName> idAndNames = new ArrayList<>();

        idAndNames.add(new DefaultRecord.IdAndName(categories.id(), categories.name()));

        return idAndNames;
    }

    private DefaultRecord.Start factoryStart(DefaultRecord.Event eventDates) {
        return new DefaultRecord.Start(null, eventDates.occurs_at_local(), eventDates.occurs_at(), eventDates.occurs_at().toEpochSecond());
    }

    public static class RateLimiter {
        private final int maxCallsPerMinute;
        private final Queue<Long> callTimestamps;
        private final long windowMillis;

        public RateLimiter(int maxCallsPerMinute) {
            this.maxCallsPerMinute = maxCallsPerMinute;
            this.callTimestamps = new ConcurrentLinkedQueue<>();
            this.windowMillis = TimeUnit.MINUTES.toMillis(1);
        }

        public synchronized void acquire() throws InterruptedException {
            long now = Instant.now().toEpochMilli();
            // Remove timestamps older than 1 minute
            while (!callTimestamps.isEmpty() && (now - callTimestamps.peek() > windowMillis)) {
                callTimestamps.poll();
            }

            // If we've made maxCallsPerMinute calls in the last minute, wait
            if (callTimestamps.size() >= maxCallsPerMinute) {
                long oldestCall = callTimestamps.peek();
                long timeToWait = (oldestCall + windowMillis) - now;
                if (timeToWait > 0) {
                    log.info("Waiting for {}ms before trying to acquire again. ", timeToWait);
                    Thread.sleep(timeToWait);
                }
                // Clean up again after waiting
                while (!callTimestamps.isEmpty() && (Instant.now().toEpochMilli() - callTimestamps.peek() > windowMillis)) {
                    callTimestamps.poll();
                }
            }

            // Record the new call
            callTimestamps.offer(now);
        }
    }
}