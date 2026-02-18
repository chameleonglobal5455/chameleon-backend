package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.LibraryCommons;
import com.chameleonglobal.chameleonsetcacheevent.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcacheevent.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.*;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.*;
import com.chameleonglobal.chameleonsetcacheevent.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class CacheTravelConnection extends MainCacheIntegrator {
    private static final Logger logger = LoggerFactory.getLogger(CacheTravelConnection.class);

    final CompanyintegratorCinRepository companyintegratorCinRepository;
    private final RestTemplate restTemplate;
    private final SuppliercountrySctRepository suppliercountrySctRepository;
    private final SuppliercountrymapScmRepository suppliercountrymapScmRepository;
    private final CountryCtrRepository countryCtrRepository;
    private final SuppliercompetitionScoRepository suppliercompetitionScoRepository;
    private final SuppliercompetitionmapScmRepository suppliercompetitionmapScmRepository;
    private final CompetitionConRepository competitionConRepository;
    private final SupplierteamSteRepository supplierteamSteRepository;
    private final SupplierteammapStmRepository supplierteammapStmRepository;
    private final TeamTeaRepository teamTeaRepository;
    private final SuppliervenueSveRepository suppliervenueSveRepository;
    private final SuppliervenuemapSvmRepository suppliervenuemapSvmRepository;
    private final VenueVenRepository venueVenRepository;
    private final CityCitRepository cityCitRepository;
    private final EventEveRepository eventEveRepository;
    private final CompetitionRepository competitionRepository;
    private final EventmediaEvmRepository eventmediaEvmRepository;
    private final SupplierdeliverySudRepository supplierdeliverySudRepository;
    private final SupplierticketcategoryStcRepository supplierticketcategoryStcRepository;
    private final SupplierticketcategoryDeliveryStdRepository supplierticketcategoryDeliveryStdRepository;
    private final EventRepository eventRepository;

    private final EventService eventService;
    private final RedisTemplate<Object, Object> redisTemplate;
    private final CalculatePrice calculatePrice;
    private final AirportRepository airportRepository;
    private final GeoCalculate geoCalculate;
    private final SportTeamRepository sportTeamRepository;
    private final CompanySportRepository companySportRepository;
    private final CompetitionsTeamRepository competitionsTeamRepository;
    private final CityRepository cityRepository;
    private final CompetitionsRepository competitionsRepository;
    private final CitiesRepository citiesRepository;

    @Value("${spring.key.travel-connection}")
    private String travelConnectionKey = "http://chameleonset-int-travelconnection/travel-connection/v1";

    @Autowired
    public CacheTravelConnection(CompanyintegratorCinRepository companyintegratorCinRepository, RestTemplate restTemplate,
                                 SuppliercountrySctRepository suppliercountrySctRepository,
                                 SuppliercountrymapScmRepository suppliercountrymapScmRepository,
                                 CountryCtrRepository countryCtrRepository, SuppliercompetitionScoRepository suppliercompetitionScoRepository,
                                 SuppliercompetitionmapScmRepository suppliercompetitionmapScmRepository,
                                 CompetitionConRepository competitionConRepository, SupplierteammapStmRepository supplierteammapStmRepository,
                                 SupplierteamSteRepository supplierteamSteRepository, TeamTeaRepository teamTeaRepository,
                                 SuppliervenueSveRepository suppliervenueSveRepository, SuppliervenuemapSvmRepository suppliervenuemapSvmRepository,
                                 VenueVenRepository venueVenRepository, CityCitRepository cityCitRepository, EventEveRepository eventEveRepository,
                                 CompetitionRepository competitionRepository, EventmediaEvmRepository eventmediaEvmRepository,
                                 SupplierdeliverySudRepository supplierdeliverySudRepository, SupplierticketcategoryStcRepository supplierticketcategoryStcRepository,
                                 SupplierticketcategoryDeliveryStdRepository supplierticketcategoryDeliveryStdRepository,
                                 EventRepository eventRepository, EventService eventService, RedisTemplate<Object, Object> redisTemplate,
                                 CalculatePrice calculatePrice, AirportRepository airportRepository, GeoCalculate geoCalculate,
                                 GeoCalculate geoCalculate1, SportTeamRepository sportTeamRepository, CompanySportRepository companySportRepository, CompetitionsTeamRepository competitionsTeamRepository, CityRepository cityRepository, CompetitionsRepository competitionsRepository, CitiesRepository citiesRepository) {
        super(companyintegratorCinRepository);

        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.restTemplate = restTemplate;
        this.suppliercountrySctRepository = suppliercountrySctRepository;
        this.suppliercountrymapScmRepository = suppliercountrymapScmRepository;
        this.countryCtrRepository = countryCtrRepository;
        this.suppliercompetitionScoRepository = suppliercompetitionScoRepository;
        this.suppliercompetitionmapScmRepository = suppliercompetitionmapScmRepository;
        this.competitionConRepository = competitionConRepository;
        this.supplierteammapStmRepository = supplierteammapStmRepository;
        this.supplierteamSteRepository = supplierteamSteRepository;
        this.teamTeaRepository = teamTeaRepository;
        this.suppliervenueSveRepository = suppliervenueSveRepository;
        this.suppliervenuemapSvmRepository = suppliervenuemapSvmRepository;
        this.venueVenRepository = venueVenRepository;
        this.cityCitRepository = cityCitRepository;
        this.eventEveRepository = eventEveRepository;
        this.competitionRepository = competitionRepository;
        this.eventmediaEvmRepository = eventmediaEvmRepository;
        this.supplierdeliverySudRepository = supplierdeliverySudRepository;
        this.supplierticketcategoryStcRepository = supplierticketcategoryStcRepository;
        this.supplierticketcategoryDeliveryStdRepository = supplierticketcategoryDeliveryStdRepository;
        this.eventRepository = eventRepository;
        this.eventService = eventService;
        this.geoCalculate = geoCalculate1;
        this.supplierHubId = Constants.INTEGRATOR.TRAVEL_CONNECTION.code;
        this.redisTemplate = redisTemplate;
        this.calculatePrice = calculatePrice;
        this.airportRepository = airportRepository;
        this.sportTeamRepository = sportTeamRepository;
        this.companySportRepository = companySportRepository;
        this.competitionsTeamRepository = competitionsTeamRepository;
        this.cityRepository = cityRepository;
        this.competitionsRepository = competitionsRepository;
        this.citiesRepository = citiesRepository;
    }

    @Override
    public void cacheCountry() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.Country>> countryResponseEntity = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/country?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.Country>>() {
                });

        if (countryResponseEntity.getStatusCode() == HttpStatus.OK && countryResponseEntity.getBody() != null) {
            List<DefaultRecord.Country> countryList = countryResponseEntity.getBody();
            if (!CollectionUtils.isEmpty(countryList)) {
                logger.info("{} - Country list returned with {} lines.", this.supplierHubId, countryList.size());

                countryList.forEach(country -> {
                    SuppliercountrySct suppliercountrySct = this.suppliercountrySctRepository
                            .findBySctCountry(UUID.fromString(this.companyId), country.code());
                    if (suppliercountrySct == null) {
                        //We need to check if we have lines on suppliercountrymapScmRepository
                        SuppliercountrymapScm suppliercountrymapScm = this.suppliercountrymapScmRepository
                                .findSuppliercountrymapScm(UUID.fromString(companyId), country.code());

                        if (suppliercountrymapScm == null) {
                            CountryCtr countryCtr = this.countryCtrRepository.findByCtrIso2(country.code().toUpperCase());
                            if (countryCtr != null) {
                                logger.info("{} - Save country - {}", this.supplierHubId, countryCtr.getCtrIso2());

                                suppliercountrySctRepository.saveAndFlush(new SuppliercountrySct(
                                        new SuppliercountrySctId(
                                                this.companyintegratorCin.getId(),
                                                country.code(),
                                                countryCtr.getCtrIso2()),
                                        String.valueOf(country.id()),
                                        this.companyintegratorCin,
                                        new CountryCtr(countryCtr.getCtrIso2())));
                            } else {
                                suppliercountrymapScmRepository.saveAndFlush(new SuppliercountrymapScm(
                                        new SuppliercountrymapScmId(this.companyintegratorCin.getId(), country.code()),
                                        String.valueOf(country.id()),
                                        null,
                                        this.companyintegratorCin
                                ));

                                logger.error("Country {} not found, inserted on SuppliercountrymapScm", country.code());
                            }
                        } else {
                            if (suppliercountrymapScm.getScmCountry() != null)
                                suppliercountrySctRepository.saveAndFlush(new SuppliercountrySct(new SuppliercountrySctId(this.companyintegratorCin.getId(),
                                        country.code(), suppliercountrymapScm.getScmCountry().getCtrIso2()),
                                        String.valueOf(country.id()),
                                        this.companyintegratorCin,
                                        new CountryCtr(suppliercountrymapScm.getScmCountry().getCtrIso2())));
                        }
                    } else {
                        logger.info("{} - Country {} already mapped.", this.supplierHubId, country.code());
                    }
                });
            }
        }
    }

    @Override
    public void cacheCompetition() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.IdAndName>> competitionResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/competitions?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.IdAndName>>() {
                });

        if (competitionResponse.getStatusCode() == HttpStatus.OK && competitionResponse.getBody() != null) {
            List<DefaultRecord.IdAndName> competitionList = competitionResponse.getBody();

            logger.info("{} - Competition list returned with {} lines.", this.supplierHubId, competitionList.size());

            List<SuppliercompetitionSco> suppliercompetitionScos = this.suppliercompetitionScoRepository.findAll();
            List<SuppliercompetitionmapScm> suppliercompetitionmapScms = this.suppliercompetitionmapScmRepository.findSuppliercompetitionsmapScm(this.companyintegratorCin.getId());

            competitionList.forEach(competition -> {

                SuppliercompetitionSco suppliercompetitionSco = suppliercompetitionScos.stream()
                        .filter(competitionSco -> competitionSco.getId().getScoCompetition().equals(this.companyintegratorCin.getId()) &&
                                competitionSco.getScoCompetition().getConNameEn().equalsIgnoreCase(competition.name()))
                        .findFirst()
                        .orElse(null);

                if (suppliercompetitionSco == null) {
                    //We need to check if we have lines on suppliercountrymapScmRepository
                    SuppliercompetitionmapScm suppliercompetitionmapScm = null;

                    suppliercompetitionmapScm = suppliercompetitionmapScms.stream()
                            .filter(competitionScoMap -> competitionScoMap.getId().getScmCompanyIntegrator().equals(this.companyintegratorCin.getId()) && competitionScoMap.getId().getScmSuppliercompetition().equals(competition.name().toUpperCase()))
                            .findFirst()
                            .orElse(null);


                    if (suppliercompetitionmapScm != null && suppliercompetitionmapScm.getScmCompetition() != null) {
                        this.suppliercompetitionScoRepository.saveAndFlush(new SuppliercompetitionSco(
                                new SuppliercompetitionScoId(
                                        this.companyintegratorCin.getId(),
                                        String.valueOf(competition.id()),
                                        suppliercompetitionmapScm.getScmCompetition().getId()
                                ),
                                new CompetitionCon(suppliercompetitionmapScm.getScmCompetition().getId()),
                                this.companyintegratorCin
                        ));

                    } else {
                        CompetitionCon competitionCon = this.competitionConRepository.findByCompetitionCon(competition.name().toUpperCase());
                        if (competitionCon != null) {
                            logger.info("{} - Save competition - {}", this.supplierHubId, competition.name());

                            this.suppliercompetitionScoRepository.saveAndFlush(new SuppliercompetitionSco(
                                    new SuppliercompetitionScoId(
                                            this.companyintegratorCin.getId(),
                                            String.valueOf(competition.id()),
                                            competitionCon.getId()
                                    ),
                                    new CompetitionCon(competitionCon.getId()),
                                    this.companyintegratorCin
                            ));
                        } else {
                            this.suppliercompetitionmapScmRepository.saveAndFlush(new SuppliercompetitionmapScm(
                                    new SuppliercompetitionmapScmId(
                                            this.companyintegratorCin.getId(),
                                            competition.name().toUpperCase()
                                    ),
                                    this.companyintegratorCin,
                                    null
                            ));

                            logger.error("Competition {} not found, inserted on SuppliercompetitionSco", competition.name().toUpperCase());
                        }
                    }
                } else {
                    logger.info("{} - Competition {} already mapped.", this.supplierHubId, competition.name().toUpperCase());
                }
            });
        }
    }

    @Override
    public void cacheTeam() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.IdAndName>> teamsResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/teams?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.IdAndName>>() {
                });

        if (teamsResponse.getStatusCode() == HttpStatus.OK && teamsResponse.getBody() != null) {
            List<DefaultRecord.IdAndName> teamList = teamsResponse.getBody();
            List<SupplierteamSte> supplierteamStes = this.supplierteamSteRepository.findAll();
            List<SupplierteammapStm> supplierteammapStms = this.supplierteammapStmRepository.findAll();

            logger.info("{} - Team list returned with {} lines.", this.supplierHubId, teamList.size());

            int totalTeams = teamList.size(); // Get total number of airports
            final int[] currentIndex = {0}; // Track current position

            teamList.forEach(team -> {
                currentIndex[0]++; // Increment index for each iteration
                double progressPercentage = (currentIndex[0] * 100.0) / totalTeams; // Calculate percentage

                //Search to check if we already have the mapping
                SupplierteamSte supplierteamSte = supplierteamStes.stream()
                        .filter(teamSup -> teamSup.getId().getSteCompanyIntegrator().equals(UUID.fromString(this.companyId)) &&
                                teamSup.getId().getSteSupplierteam().equalsIgnoreCase(String.valueOf(team.id())))
                        .findFirst()
                        .orElse(null);

                if (supplierteamSte == null) {
                    //If we don't have the mapping we need to check if we have the SupplierteammapStm

                    SupplierteammapStm supplierteammapStm = supplierteammapStms.stream()
                            .filter(teamSupMap -> teamSupMap.getId().getStmCompanyIntegrator().equals(UUID.fromString(this.companyintegratorCin.getId().toString())) &&
                                    teamSupMap.getId().getStmSupplierteam().equalsIgnoreCase(team.name())).findFirst().orElse(null);

                    //If find on map table, check if we already mapped manually
                    if (supplierteammapStm != null) {
                        if (supplierteammapStm.getStmTeam() != null) {
                            logger.info("Save team [{}/{}] ({}%) - {}: {} ",
                                    currentIndex[0],
                                    totalTeams,
                                    String.format("%.1f", progressPercentage), // Format to 1 decimal place
                                    team.id(),
                                    team.name());

                            this.supplierteamSteRepository.saveAndFlush(new SupplierteamSte(
                                    new SupplierteamSteId(
                                            this.companyintegratorCin.getId(),
                                            String.valueOf(team.id()),
                                            supplierteammapStm.getStmTeam().getId()
                                    ),
                                    new TeamTea(supplierteammapStm.getStmTeam().getId()),
                                    this.companyintegratorCin
                            ));
                        }
                    } else {
                        //We need to check inside TeamTem if we already have this team inside SET DB;
                        List<TeamTea> teamTea = this.teamTeaRepository.findTeamTea(team.name().toUpperCase());
                        if (!CollectionUtils.isEmpty(teamTea)) {
                            logger.info("Save team [{}/{}] ({}%) - {}: {}",
                                    currentIndex[0],
                                    totalTeams,
                                    String.format("%.1f", progressPercentage), // Format to 1 decimal place
                                    team.id(),
                                    team.name());

                            this.supplierteamSteRepository.saveAndFlush(new SupplierteamSte(
                                    new SupplierteamSteId(
                                            this.companyintegratorCin.getId(),
                                            String.valueOf(team.id()),
                                            teamTea.getFirst().getId()
                                    ),
                                    new TeamTea(teamTea.getFirst().getId()),
                                    this.companyintegratorCin
                            ));
                        } else {
                            logger.info("Team not found, inserted on SupplierteammapStm [{}/{}] ({}%) - {}: {}",
                                    currentIndex[0],
                                    totalTeams,
                                    String.format("%.1f", progressPercentage), // Format to 1 decimal place
                                    team.id(),
                                    team.name());

                            this.supplierteammapStmRepository.saveAndFlush(new SupplierteammapStm(
                                    new SupplierteammapStmId(
                                            this.companyintegratorCin.getId(),
                                            team.name()
                                    ),
                                    null,
                                    null,
                                    null,
                                    this.companyintegratorCin
                            ));
                        }
                    }
                } else {
                    logger.info("Team already mapped [{}/{}] ({}%) - {}: {}",
                            currentIndex[0],
                            totalTeams,
                            String.format("%.1f", progressPercentage), // Format to 1 decimal place
                            team.id(),
                            team.name());
                }
            });
        }
    }

    @Override
    public void cacheVenue(boolean loadWithoutSearch) throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.Venue>> venueResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/venues?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.Venue>>() {
                });

        if (venueResponse.getStatusCode() == HttpStatus.OK && venueResponse.getBody() != null) {

            List<DefaultRecord.Venue> venueList = venueResponse.getBody();

            logger.info("{} - Venue list returned with {} lines.", this.supplierHubId, venueList.size());

            List<SuppliervenueSve> suppliervenueSves = this.suppliervenueSveRepository.findAll();
            List<SuppliervenuemapSvm> suppliervenueSvesMap = this.suppliervenuemapSvmRepository.findAll();

            venueList.forEach(venue -> {

                SuppliervenueSve venueSveRepository = suppliervenueSves.stream()
                        .filter(venueVen -> venueVen.getId().getSveCompanyIntegrator()
                                .equals(UUID.fromString(this.companyintegratorCin.getId().toString())) &&
                                venueVen.getId().getSveSuppliervenue().equalsIgnoreCase(String.valueOf(venue.id())))
                        .findFirst()
                        .orElse(null);

                if (venueSveRepository == null) {

                    SuppliervenuemapSvm suppliervenuemapSvm = suppliervenueSvesMap.stream()
                            .filter(venueVenMap -> venueVenMap.getId().getSvmCompanyIntegrator()
                                    .equals(UUID.fromString(this.companyintegratorCin.getId().toString())) &&
                                    venueVenMap.getId().getSvmSuppliervenue().equalsIgnoreCase(venue.name().toUpperCase()))
                            .findFirst()
                            .orElse(null);

                    if (suppliervenuemapSvm != null) {
                        if (suppliervenuemapSvm.getSvmVenue() != null) {

                            logger.info("{} - Save Venue - {}", this.supplierHubId, venue.name());

                            this.suppliervenueSveRepository.saveAndFlush(new SuppliervenueSve(
                                    new SuppliervenueSveId(
                                            this.companyintegratorCin.getId(),
                                            String.valueOf(venue.id()),
                                            suppliervenuemapSvm.getSvmVenue().getId()),
                                    this.companyintegratorCin,
                                    new VenueVen(suppliervenuemapSvm.getSvmVenue().getId()),
                                    venue.integrator() != null ? String.valueOf(venue.integrator().venueConfigurationId()) : ""
                            ));
                        }
                    } else {
                        List<VenueVen> venueVen = this.venueVenRepository.findVenueVen(venue.name().toUpperCase());

                        if (!CollectionUtils.isEmpty(venueVen)) {
                            logger.info("{} - Venue {} already mapped.", this.supplierHubId, venue.name());

                            this.suppliervenueSveRepository.saveAndFlush(new SuppliervenueSve(
                                    new SuppliervenueSveId(
                                            this.companyintegratorCin.getId(),
                                            String.valueOf(venue.id()),
                                            venueVen.getFirst().getId()),
                                    this.companyintegratorCin,
                                    new VenueVen(venueVen.getFirst().getId()),
                                    venue.integrator() != null ? String.valueOf(venue.integrator().venueConfigurationId()) : ""
                            ));
                        } else {
                            if (loadWithoutSearch) {
                                SuppliercountrySct suppliercountrySct = this.suppliercountrySctRepository
                                        .findBySctCountryByID2(this.companyintegratorCin.getId(), String.valueOf(venue.country()));
                                if (suppliercountrySct != null) {
                                    CityCit cityCit = this.cityCitRepository.findByCityCit(suppliercountrySct.getSctCountry().getCtrIso2(), venue.city().toUpperCase());

                                    if (cityCit != null) {
                                        double lat = 33.9318798080875;
                                        double lng = -84.34534597264067;

                                        if (venue.coordinates() != null) {

                                            if (venue.coordinates().lat() != null)
                                                lat = venue.coordinates().lat().doubleValue();

                                            if (venue.coordinates().lng() != null)
                                                lng = venue.coordinates().lng().doubleValue();
                                        }

                                        VenueVen venueVenInsert = new VenueVen(
                                                UUID.randomUUID(),
                                                venue.name(),
                                                venue.description() != null ? venue.description() : "Not informed.",
                                                9999,
                                                venue.address() != null ? venue.address() : "Not informed.",
                                                cityCit,
                                                venue.postcode() != null ? venue.postcode().toUpperCase() : "--",
                                                lat,
                                                lng,
                                                Instant.now()
                                        );
                                        logger.info("{} - Save Venue - onLoad - {}", this.supplierHubId, venue.name());

                                        this.venueVenRepository.saveAndFlush(venueVenInsert);

                                        this.suppliervenueSveRepository.saveAndFlush(new SuppliervenueSve(
                                                new SuppliervenueSveId(
                                                        this.companyintegratorCin.getId(),
                                                        String.valueOf(venue.id()),
                                                        venueVen.getFirst().getId()),
                                                this.companyintegratorCin,
                                                new VenueVen(venueVen.getFirst().getId()),
                                                venue.integrator() != null ? String.valueOf(venue.integrator().venueConfigurationId()) : ""
                                        ));
                                    }
                                }
                            } else {
                                this.suppliervenuemapSvmRepository.saveAndFlush(new SuppliervenuemapSvm(
                                        new SuppliervenuemapSvmId(
                                                this.companyintegratorCin.getId(),
                                                venue.name()
                                        ),
                                        this.companyintegratorCin,
                                        null
                                ));

                                logger.error("Venue {} not found, inserted on SuppliervenuemapSvm", venue.name());
                            }
                        }

                    }
                }
            });
        }
    }

    @Override
    public void cacheProducts() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.Product>> productResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/products?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.Product>>() {
                });

        if (productResponse.getStatusCode() == HttpStatus.OK && productResponse.getBody() != null) {
            List<DefaultRecord.Product> productList = productResponse.getBody();

            int totalRecords = productList.size();
            AtomicInteger currentRecord = new AtomicInteger();

            logger.info("{} - Product list returned with {} lines.", this.supplierHubId, productList.size());

            productList.forEach(product -> {
                currentRecord.incrementAndGet();

                SupplierteamSte steHome = null;
                SupplierteamSte steAway = null;
                SuppliercompetitionSco scoCompetition = null;
                if (product.match() != null) {
                    steHome = this.supplierteamSteRepository.findSupplierteamSte(companyintegratorCin.getId(), String.valueOf(product.match().home()));
                    steAway = this.supplierteamSteRepository.findSupplierteamSte(companyintegratorCin.getId(), String.valueOf(product.match().away()));
                    scoCompetition = this.suppliercompetitionScoRepository.findBySuppliercompetitionSco(companyintegratorCin.getId(), String.valueOf(product.match().competition()));
                }

                //We need to check if we have all item mapped
                SuppliervenueSve sveVenue = this.suppliervenueSveRepository.findBySveVenue(companyintegratorCin.getId(), String.valueOf(product.venue()));

                //Home, Away, Start, Venue
                if (steHome != null && steAway != null && scoCompetition != null && sveVenue != null) {
                    EventEve event = this.eventEveRepository.findEventEve(
                            UUID.fromString(this.companyId),
                            steHome.getSteTeam().getId(),
                            steAway.getSteTeam().getId(),
                            scoCompetition.getScoCompetition().getId(),
                            sveVenue.getSveVenue().getId(),
                            product.match().start().local().toLocalDateTime()
                    );

                    if (event == null) {
                        UUID eventUUID = UUID.randomUUID();

                        Set<EventmediaEvm> eventmediaEvms = null;

                        if (product.images() != null) {
                            if (StringUtils.hasText(product.images().main()) || StringUtils.hasText(product.images().thumb())) {
                                eventmediaEvms = new HashSet<>();

                                if (StringUtils.hasText(product.images().main())) {
                                    eventmediaEvms.add(new EventmediaEvm(
                                            new EventmediaEvmId(
                                                    eventUUID,
                                                    0
                                            ),
                                            new EventEve(
                                                    eventUUID
                                            ),
                                            Constants.MEDIA_TYPE.IMAGE.label,
                                            product.images().main()
                                    ));
                                }

                                if (StringUtils.hasText(product.images().thumb())) {
                                    eventmediaEvms.add(new EventmediaEvm(
                                            new EventmediaEvmId(
                                                    eventUUID,
                                                    eventmediaEvms.size()
                                            ),
                                            new EventEve(
                                                    eventUUID
                                            ),
                                            Constants.MEDIA_TYPE.THUMB.label,
                                            product.images().thumb()
                                    ));
                                }
                            }
                        }

                        //Now we will add this event informed
                        this.eventEveRepository.saveAndFlush(new EventEve(
                                eventUUID,
                                this.companyintegratorCin.getCompanyCom(),
                                this.companyintegratorCin,
                                String.valueOf(product.id()),
                                new CompetitionCon(scoCompetition.getScoCompetition().getId()),
                                new SportSpo(UUID.fromString("64aed4e6-f617-4aa3-b366-b9d36fbce86b")),
                                product.name(),
                                product.match().start().tz(),
                                product.match().start().local().toLocalDateTime(),
                                product.match().start().utc().toLocalDateTime(),
                                new TeamTea(steHome.getId().getSteTeam()),
                                new TeamTea(steAway.getId().getSteTeam()),
                                new VenueVen(sveVenue.getId().getSveVenue()),
                                product.min_order(),
                                product.max_order(),
                                false,
                                false,
                                true,
                                LocalDateTime.now(),
                                product.notes() != null ? product.notes() : ""
                        ));

                        if (!CollectionUtils.isEmpty(eventmediaEvms))
                            this.eventmediaEvmRepository.saveAllAndFlush(eventmediaEvms);

                        logger.info("[{}/{}] - {} - Save event - {}", currentRecord.get(), totalRecords, this.supplierHubId, product.name());
                    } else {
                        logger.info("[{}/{}] - {} - Event already imported - {} - {}", currentRecord.get(), totalRecords, this.companyId, this.supplierHubId, product.name());
                    }
                } else {
                    String home = steHome != null ? steHome.getSteTeam().getTeaName() : "null";
                    String away = steAway != null ? steAway.getSteTeam().getTeaName() : "null";
                    String competition = scoCompetition != null ? scoCompetition.getScoCompetition().getConNameEn() : "null";
                    String venue = sveVenue != null ? sveVenue.getSveVenue().getVenNameEn() : "null - " + product.venue();

                    logger.info("[{}/{}] - Event not imported - {} - {} - {} - Home: {} - Away: {} - Com: {} - Ven: {}",
                            currentRecord.get(), totalRecords, this.companyId, this.supplierHubId,
                            product.name(), home, away, competition, venue);
                }
            });

            //After that we will check inside all event's data if we have all, otherwise we will disable the event.
            //By example: the supplier disable the product, in this case we need to disable too.
            List<String> eveListOfProducts = this.eventEveRepository.findIntegratorId(this.companyintegratorCin.getId());
            List<String> productsProcessed = productList.stream()
                    .map(product -> String.valueOf(product.id()))
                    .toList();

            if (!CollectionUtils.isEmpty(eveListOfProducts) && !CollectionUtils.isEmpty(productsProcessed)) {
                List<String> missingProducts = eveListOfProducts.stream()
                        .filter(id -> !productsProcessed.contains(id))
                        .toList();

                //Now we need to update the Event to disable the Event that we have inside the list
                if (!CollectionUtils.isEmpty(missingProducts)) {
                    missingProducts.forEach(id -> {
                        this.eventEveRepository.disableEventByIntegrator(this.companyintegratorCin.getId(), id);
                    });
                }
            }
        }
    }

    @Override
    public void loadToRedis() throws Exception {
        if ((StringUtils.hasText(this.companyId)) && (StringUtils.hasText(this.integratorId))) {
            List<Event> eventsToDelete = eventRepository.findByCompanyCompanyIdAndIntegratorId(this.companyId, this.integratorId);
            if (!CollectionUtils.isEmpty(eventsToDelete))
                eventRepository.deleteAll(eventsToDelete);

            List<EventEve> eventEveList = eventEveRepository.findEvents(UUID.fromString(this.companyId), UUID.fromString(this.integratorId), LocalDateTime.now());
            if (!CollectionUtils.isEmpty(eventEveList)) {
                logger.info("EventEve count {} - {}", this.companyId, eventEveList.size());

                List<Event> eventToRedis = new ArrayList<>();

                Cities cities = citiesRepository.findByCompanyId(this.companyId);
                if (Objects.isNull(cities)) {
                    cities = new Cities();
                    cities.setCompanyId(this.companyId);
                    cities.setCities(new ArrayList<>());
                }

                Competitions competitions = competitionsRepository.findByCompanyId(this.companyId);
                if (Objects.isNull(competitions)) {
                    competitions = new Competitions();
                    competitions.setCompanyId(this.companyId);
                    competitions.setCompetitions(new ArrayList<>());
                }

                CompetitionsTeam competitionsTeam = competitionsTeamRepository.findByCompanyId(this.companyId);
                if (Objects.isNull(competitionsTeam)) {
                    competitionsTeam = new CompetitionsTeam();
                    competitionsTeam.setCompanyId(this.companyId);
                    competitionsTeam.setCompetitionTeams(new ArrayList<>());
                }

                CompanySport companySport = companySportRepository.findByCompanyId(this.companyId);
                if (Objects.isNull(companySport)){
                    companySport = new CompanySport();
                    companySport.setCompanyId(this.companyId);
                    companySport.setSports(new ArrayList<>());
                }

                SportTeam sportTeam = sportTeamRepository.findByCompanyId(this.companyId);
                if (Objects.isNull(sportTeam)){
                    sportTeam = new SportTeam();
                    sportTeam.setCompanyId(this.companyId);
                    sportTeam.setSportTeams(new ArrayList<>());
                }

                AtomicReference<Team> teamHome = new AtomicReference<>();
                AtomicReference<Team> teamAway = new AtomicReference<>();

                int totalEvents = eventEveList.size(); // Get total number of airports
                final int[] currentIndex = {0}; // Track current position

                CompetitionsTeam finalCompetitionsTeam = competitionsTeam;
                CompanySport finalCompanySport = companySport;
                SportTeam finalSportTeam = sportTeam;
                Competitions finalCompetitions = competitions;
                Cities finalCities = cities;
                eventEveList.forEach(eventEve -> {
                    currentIndex[0]++; // Increment index for each iteration
                    double progressPercentage = (currentIndex[0] * 100.0) / totalEvents; // Calculate percentage

                    logger.info("Load event [{}/{}] ({}%) - {} - {} - {} - {}",
                            currentIndex[0],
                            totalEvents,
                            String.format("%.1f", progressPercentage), // Format to 1 decimal place
                            eventEve.getEveCompanyIntegrator().getCompanyCom().getComName(),
                            eventEve.getEveCompanyIntegrator().getCinSupplierhubid(),
                            eventEve.getId(),
                            eventEve.getEveNameEn());

                    if (eventEve.getEveTeam1() != null
                            && eventEve.getEveTeam1().getId() != null
                            && eventEve.getEveTeam1() != null
                            && eventEve.getEveTeam1().getId() != null
                            && eventEve.getEveTeam1().getTeaLogopath() != null) {

                        teamHome.set(new Team(
                                eventEve.getEveTeam1().getId().toString(),
                                eventEve.getEveTeam1().getTeaName(),
                                eventEve.getEveTeam1().getTeaLogopath()
                        ));
                    }

                    if (eventEve.getEveTeam2() != null
                            && eventEve.getEveTeam2().getId() != null
                            && eventEve.getEveTeam2() != null
                            && eventEve.getEveTeam2().getId() != null
                            && eventEve.getEveTeam2().getTeaLogopath() != null) {

                        teamAway.set(new Team(
                                eventEve.getEveTeam2().getId().toString(),
                                eventEve.getEveTeam2().getTeaName(),
                                eventEve.getEveTeam2().getTeaLogopath()
                        ));
                    }

                    Sport sport = new Sport(eventEve.getEveSport().getId().toString(),
                            eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                            eventEve.getEveSport().getSpoNameEn(),
                            eventEve.getEveSport().getSpoNameEs(),
                            eventEve.getEveSport().getSpoNameFr(),
                            eventEve.getEveSport().getSpoNameIt(),
                            eventEve.getEveSport().getSpoNamePt(),
                            eventEve.getEveSport().getSpoLogopath(),
                            eventEve.getEveSport().getIsSport());

                    //CompetitionTeam
                    if (eventEve.getEveCompetition() != null) {
                        CompetitionTeam competitionTeam = finalCompetitionsTeam.getCompetitionTeams().stream()
                                .filter(competitionTeamItem -> competitionTeamItem.getCompetitionId().equals(eventEve.getEveCompetition().getId().toString()))
                                .findFirst().orElse(null);

                        if (competitionTeam == null) {
                            competitionTeam = new CompetitionTeam(eventEve.getEveCompetition().getId().toString(), new ArrayList<>());

                            finalCompetitionsTeam.getCompetitionTeams().add(competitionTeam);
                        }

                        Team team1 = competitionTeam.getTeams().stream().filter(team -> team.getId().equals(teamHome.get().getId()))
                                .findFirst().orElse(null);
                        if (team1 == null)
                            competitionTeam.getTeams().add(teamHome.get());

                        team1 = competitionTeam.getTeams().stream().filter(team -> team.getId().equals(teamAway.get().getId()))
                                .findFirst().orElse(null);
                        if (team1 == null)
                            competitionTeam.getTeams().add(teamAway.get());
                    }

                    //Company Sport
                    Sport sportCompany = finalCompanySport.getSports().stream().filter(sport1 -> sport1.getId().equals(eventEve.getEveSport().getId().toString()))
                            .findFirst().orElse(null);

                    if (sportCompany == null)
                        finalCompanySport.getSports().add(sport);

                    //SportTeam
                    SportTeam.SportTeams sportTeamItem = finalSportTeam.getSportTeams().stream().filter(sportTeams -> sportTeams.getSportId().equals(eventEve.getEveSport().getId().toString()))
                            .findFirst().orElse(null);

                    if (sportTeamItem == null) {
                        sportTeamItem = new SportTeam.SportTeams(
                                eventEve.getEveSport().getId().toString(),
                                eventEve.getEveSport().getIsSport(),
                                new ArrayList<>()
                        );

                        finalSportTeam.getSportTeams().add(sportTeamItem);
                    }

                    Team sportTeam1 = sportTeamItem.getTeams().stream().filter(team -> team.getId().equals(teamHome.get().getId()))
                            .findFirst().orElse(null);
                    if (sportTeam1 == null)
                        sportTeamItem.getTeams().add(teamHome.get());

                    sportTeam1 = sportTeamItem.getTeams().stream().filter(team -> team.getId().equals(teamAway.get().getId()))
                            .findFirst().orElse(null);
                    if (sportTeam1 == null)
                        sportTeamItem.getTeams().add(teamAway.get());

                    Competition competition = null;
                    if (eventEve.getEveCompetition() != null) {
                        competition = new Competition(
                                eventEve.getEveCompetition().getId().toString(),
                                eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                                eventEve.getEveCompetition().getConNameEn(),
                                eventEve.getEveCompetition().getConNameEs(),
                                eventEve.getEveCompetition().getConNameFr(),
                                eventEve.getEveCompetition().getConNameIt(),
                                eventEve.getEveCompetition().getConNamePt(),
                                null,
                                null,
                                null,
                                null,
                                null,
                                eventEve.getEveCompetition().getConLogopath()
                        );

                        Competition competitionItem = finalCompetitions.getCompetitions().stream()
                                .filter(competition1 -> competition1.getId().equals(eventEve.getEveCompetition().getId().toString()))
                                .findFirst().orElse(null);

                        if (competitionItem == null)
                            finalCompetitions.getCompetitions().add(new Competition(
                                    eventEve.getEveCompetition().getId().toString(),
                                    eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                                    eventEve.getEveCompetition().getConNameEn(),
                                    eventEve.getEveCompetition().getConNameEs(),
                                    eventEve.getEveCompetition().getConNameFr(),
                                    eventEve.getEveCompetition().getConNameIt(),
                                    eventEve.getEveCompetition().getConNamePt(),
                                    eventEve.getEveCompetition().getConDescriptionEn(),
                                    eventEve.getEveCompetition().getConDescriptionEs(),
                                    eventEve.getEveCompetition().getConDescriptionFr(),
                                    eventEve.getEveCompetition().getConDescriptionIt(),
                                    eventEve.getEveCompetition().getConDescriptionPt(),
                                    eventEve.getEveCompetition().getConLogopath()
                            ));
                    }

                    Company company = new Company(eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                            eventEve.getEveCompanyIntegrator().getCompanyCom().getComName());

                    City city = LibraryCommons.buildCityCit(eventEve.getEveVenue().getVenCity(), company.getCompanyId());

                    //Cache City
                    City cityItem = finalCities.getCities().stream().filter(city1 -> city1.getId().equals(city.getId()))
                            .findFirst().orElse(null);
                    if (cityItem == null)
                        finalCities.getCities().add(city);

                    if(eventEve.getEveDate().isAfter(LocalDateTime.now()) && eventEve.getEveEnabled()) {
                        eventToRedis.add(new Event(
                                eventEve.getId().toString(),
                                eventEve.getEveNameEn(),
                                eventEve.getEveNameEs(),
                                eventEve.getEveNameFr(),
                                eventEve.getEveNameIt(),
                                eventEve.getEveNamePt(),
                                eventEve.getEveDescriptionEn(),
                                eventEve.getEveDescriptionEs(),
                                eventEve.getEveDescriptionFr(),
                                eventEve.getEveDescriptionIt(),
                                eventEve.getEveDescriptionPt(),
                                eventEve.getEveNotesEn(),
                                eventEve.getEveNotesEs(),
                                eventEve.getEveNotesFr(),
                                eventEve.getEveNotesIt(),
                                eventEve.getEveNotesPt(),
                                eventEve.getEveTimezone(),
                                eventEve.getEveDate(),
                                eventEve.getEveDate().toLocalDate().toString(),
                                eventEve.getEveUtc().toInstant(ZoneOffset.UTC),
                                company,
                                new Integrator(
                                        eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                                        eventEve.getEveCompanyIntegrator().getId().toString(),
                                        eventEve.getEveCompanyIntegrator().getCinSupplierhubid(),
                                        eventEve.getEveCompanyIntegratorProdid()
                                ),
                                competition,
                                sport,
                                teamHome.get(),
                                teamAway.get(),
                                new Event.Venue(
                                        eventEve.getEveVenue().getId().toString(),
                                        eventEve.getEveVenue().getVenNameEn(),
                                        eventEve.getEveVenue().getVenNameEs(),
                                        eventEve.getEveVenue().getVenNameFr(),
                                        eventEve.getEveVenue().getVenNameIt(),
                                        eventEve.getEveVenue().getVenNamePt(),
                                        eventEve.getEveVenue().getVenLatitude(),
                                        eventEve.getEveVenue().getVenLongitude(),
                                        eventEve.getEveVenue().getVenAddress1(),
                                        eventEve.getEveVenue().getVenAddress2(),
                                        city,
                                        null,
                                        null
                                ),
                                eventEve.getEveVenue().getVenCity().getId().toString(),
                                null,
                                null,
                                eventEve.getEveMinorder(),
                                eventEve.getEveMaxorder(),
                                eventEve.getEvePrincipalEvent(),
                                eventEve.getEveSportTicket(),
                                null,
                                null
                        ));
                    }

                });

                if (!CollectionUtils.isEmpty(eventToRedis))
                    eventService.saveEvents(eventToRedis);

                eventService.saveCities(cities);

                eventService.saveCompetitions(competitions);

                eventService.saveCompetitionsTeam(competitionsTeam);

                eventService.saveCompanySport(companySport);

                eventService.saveSportTeams(sportTeam);
            }
        }
    }

    @Override
    public Event productInfo(Event eventCache, String ipAddress) throws Exception {
        this.companyId = eventCache.getIntegrator().getCompanyId();

        //Now we need
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<DefaultRecord.Product> productResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/products/" + eventCache.getIntegrator().getProductId()
                        + "?company-id=" + this.companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<>() {
                });

        if (productResponse.getStatusCode() == HttpStatus.OK && productResponse.getBody() != null) {
            DefaultRecord.Product product = productResponse.getBody();

            logger.info("Product list found. - {}", product.name());

            eventCache.setDescriptionEn(product.information());
            eventCache.setNotesEn(product.notes());
            eventCache.setMoney(new Money(product.currency(), null));

            EventEve eventEve = eventEveRepository.findEventEveById(UUID.fromString(eventCache.getId()));
            if (eventEve != null) {
                List<Airport> airports = null;
                if (eventEve.getEveAirport() != null) {
                    airports = new ArrayList<>();
                    airports.add(new Airport(
                                    eventEve.getEveAirport().getId().toString(),
                                    eventEve.getEveAirport().getAirNameEn(),
                                    eventEve.getEveAirport().getAirNameEs(),
                                    eventEve.getEveAirport().getAirNameFr(),
                                    eventEve.getEveAirport().getAirNameIt(),
                                    eventEve.getEveAirport().getAirNamePt(),
                                    eventEve.getEveAirport().getAitIatacode(),
                                    eventEve.getEveAirport().getAitCity().getId().toString(),
                                    eventEve.getEveAirport().getAirOrder(),
                                    new Airport.Address(
                                            eventEve.getEveAirport().getAirAddress1(),
                                            eventEve.getEveAirport().getAirAddress2(),
                                            eventEve.getEveAirport().getAirPostalcode(),
                                            eventEve.getEveAirport().getAirLatitude().toString(),
                                            eventEve.getEveAirport().getAirLongitude().toString(),
                                            LibraryCommons.buildCityCit(eventEve.getEveAirport().getAitCity(), "")
                                    )
                            )
                    );
                }

                List<Airport> airportList = airportRepository.findByCity(eventEve.getEveVenue().getVenCity().getId().toString());
                if (!CollectionUtils.isEmpty(airportList)) {
                    logger.info("Airport list found. - {}", airportList.size());

                    List<Airport> airportFiltered = airportList;
                    if (!CollectionUtils.isEmpty(airports)) {
                        List<Airport> finalAirports = airports;
                        airportFiltered = airportList.stream().filter(airport -> {
                            return !airport.getId().equals(finalAirports.getFirst().getId());
                        }).toList();
                    }

                    if (!CollectionUtils.isEmpty(airportFiltered)) {
                        logger.info("City. - {}", eventEve.getEveVenue().getVenCity().getCitNameEn());

                        double latitude = eventEve.getEveVenue().getVenCity().getCitLatitude();
                        double longitude = eventEve.getEveVenue().getVenCity().getCitLongitude();

                        //Now we need to know if the airport it's based on 25KM
                        List<Airport> airportRadius = new ArrayList<>();
                        airportFiltered.forEach(airport -> {
                            double distanceCalculated = geoCalculate.calculateDistance(latitude, longitude,
                                    Double.parseDouble(airport.getAddress().getLatitude()),
                                    Double.parseDouble(airport.getAddress().getLongitude()));

                            if (distanceCalculated <= 25) {
                                airportRadius.add(airport);
                            }
                        });

                        //We will check if we didn't find we need to improve the size of km
                        if ((airports == null) && (CollectionUtils.isEmpty(airportRadius))) {
                            airportFiltered.forEach(airport -> {
                                double distanceCalculated = geoCalculate.calculateDistance(latitude, longitude,
                                        Double.parseDouble(airport.getAddress().getLatitude()),
                                        Double.parseDouble(airport.getAddress().getLongitude()));

                                if (distanceCalculated <= 50) {
                                    airportRadius.add(airport);
                                }
                            });
                        }

                        if (airports == null)
                            airports = airportRadius;
                        else if (!CollectionUtils.isEmpty(airportRadius)) {
                            airports.addAll(airportRadius);
                        }
                    }
                }

                eventCache.setAirport(airports);
            }

            Optional<Competition> competition = competitionRepository.findById(eventCache.getCompetition().getId());
            competition.ifPresent(eventCache::setCompetition);

            if (product.images() != null) {
                eventCache.setImages(new ArrayList<>());

                if (StringUtils.hasText(product.images().thumb()))
                    eventCache.getImages().add(new Event.Image(Constants.MEDIA_TYPE.THUMB.label, product.images().thumb()));

                if (StringUtils.hasText(product.images().main()))
                    eventCache.getImages().add(new Event.Image(Constants.MEDIA_TYPE.IMAGE.label, product.images().main()));
            }
        }

        return eventCache;
    }

    @Override
    public void cacheDelivery() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.Delivery>> deliveryResponseEntity = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/delivery?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.Delivery>>() {
                });

        if (deliveryResponseEntity.getStatusCode() == HttpStatus.OK && deliveryResponseEntity.getBody() != null) {
            List<DefaultRecord.Delivery> deliveryList = deliveryResponseEntity.getBody();
            if (!CollectionUtils.isEmpty(deliveryList)) {
                logger.info("{} - Delivery list returned with {} lines.", this.supplierHubId, deliveryList.size());

                deliveryList.forEach(delivery -> {
                    supplierdeliverySudRepository.saveAndFlush(new SupplierdeliverySud(
                            new SupplierdeliverySudId(
                                    this.companyintegratorCin.getId(),
                                    UUID.randomUUID()
                            ),
                            this.companyintegratorCin,
                            String.valueOf(delivery.id()),
                            StringUtils.hasText(delivery.name()) ? delivery.name() : "Not informed",
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            Double.parseDouble(StringUtils.hasText(delivery.price()) ? delivery.price() : "0.0"),
                            delivery.requires_delivery(),
                            null,
                            null,
                            null
                    ));
                });
            }
        }
    }

    @Override
    public void cacheTicketCategory() throws Exception {
        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.TicketCategory>> ticketCategoryResponseEntity = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/ticket/categories?company-id=" + companyId).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.TicketCategory>>() {
                });

        if (ticketCategoryResponseEntity.getStatusCode() == HttpStatus.OK && ticketCategoryResponseEntity.getBody() != null) {
            List<DefaultRecord.TicketCategory> ticketCategoryList = ticketCategoryResponseEntity.getBody();
            if (!CollectionUtils.isEmpty(ticketCategoryList)) {
                logger.info("{} - Ticket Category list returned with {} lines.", this.supplierHubId, ticketCategoryList.size());

                List<SupplierdeliverySud> supplierdeliverySudList = supplierdeliverySudRepository.findBySupplierdeliverySud(
                        this.companyintegratorCin.getId()
                );

                ticketCategoryList.forEach(ticketCategory -> {
                    Set<SupplierticketcategoryDeliveryStd> supplierticketcategoryDeliveryStds;

                    UUID uuidSTC = UUID.randomUUID();

                    SupplierticketcategoryStc supplierticketcategoryStc = new SupplierticketcategoryStc(
                            new SupplierticketcategoryStcId(
                                    this.companyintegratorCin.getId(),
                                    uuidSTC
                            ),
                            this.companyintegratorCin,
                            String.valueOf(ticketCategory.id()),
                            ticketCategory.product_type(),
                            StringUtils.hasText(ticketCategory.name()) ? ticketCategory.name() : "Not informed",
                            null,
                            null,
                            null,
                            null,
                            StringUtils.hasText(ticketCategory.description()) ? ticketCategory.description() : "Not informed",
                            null,
                            null,
                            null,
                            null,
                            null
                    );

                    if (!CollectionUtils.isEmpty(ticketCategory.delivery_methods())) {
                        supplierticketcategoryDeliveryStds = new HashSet<>();

                        ticketCategory.delivery_methods().forEach(delivery_method -> {
                            supplierdeliverySudList.stream()
                                    .filter(supplierdeliverySud1 -> supplierdeliverySud1.getSudSupplierid().equals(String.valueOf(delivery_method)))
                                    .findFirst().ifPresent(supplierdeliverySud -> supplierticketcategoryDeliveryStds.add(
                                            new SupplierticketcategoryDeliveryStd(
                                                    new SupplierticketcategoryDeliveryStdId(
                                                            supplierticketcategoryStc.getId().getStcCompanyIntegrator(),
                                                            supplierticketcategoryStc.getId().getStcId(),
                                                            supplierdeliverySud.getId().getSudCompanyIntegrator(),
                                                            supplierdeliverySud.getId().getSudId()
                                                    ),
                                                    supplierticketcategoryStc,
                                                    supplierdeliverySud,
                                                    true
                                            )
                                    ));

                        });
                    } else {
                        supplierticketcategoryDeliveryStds = null;
                    }

                    this.supplierticketcategoryStcRepository.saveAndFlush(supplierticketcategoryStc);

                    if (!CollectionUtils.isEmpty(supplierticketcategoryDeliveryStds))
                        supplierticketcategoryDeliveryStds.forEach(supplierticketcategoryDeliveryStdRepository::saveAndFlush);
                });
            }
        }
    }

    @Override
    public EventTicket eventTicket(String companyId, String currencyNet, Event event, CompanyuserCou companyuserCou) throws Exception {
        this.companyId = companyId;

        loadCompanyIntegrator();

        returnKeyCloakToken();

        ResponseEntity<List<DefaultRecord.AvailTicket>> availTicketResponse = this.restTemplate.exchange(
                UriComponentsBuilder.fromHttpUrl(travelConnectionKey + "/ticket?company-id=" + this.companyId +
                        "&products=" + event.getIntegrator().getProductId()).toUriString(),
                HttpMethod.GET,
                createEntity(),
                new ParameterizedTypeReference<List<DefaultRecord.AvailTicket>>() {
                });

        EventTicket eventTicketResponse;
        if (availTicketResponse.getStatusCode() == HttpStatus.OK && availTicketResponse.getBody() != null) {
            List<DefaultRecord.AvailTicket> availTicketList = availTicketResponse.getBody();
            if (!CollectionUtils.isEmpty(availTicketList)) {
                //We need to get the company to process
                CompanyCom companyToProcessCalculation = new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0));

                if (companyuserCou != null) {
                    companyToProcessCalculation = companyuserCou.getCompanyCom();
                    calculatePrice.setUserId(companyuserCou.getId().getCouId());
                }

                calculatePrice.setProductType(Constants.PRODUCT_TYPE.TICKET);
                calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

                eventTicketResponse = new EventTicket(
                        UUID.fromString(event.getId()),
                        event.getIntegrator(),
                        new ArrayList<>()
                );

                //We need to load all Delivery and Ticket Category
                Map<String, SupplierdeliverySud> mapTicketDelivery = new HashMap<>();
                Map<String, SupplierticketcategoryStc> mapTicketCategoryStc = new HashMap<>();

                availTicketList.forEach(availTicket -> {
                    if (availTicket.ticket_options() != null) {
                        availTicket.ticket_options().forEach(option -> {
                            Ticket ticket = new Ticket();
                            ticket.setId(String.valueOf(option.id()));
                            ticket.setNameEn(option.name());
                            ticket.setMaxPurchaseQuantity(option.max_purchase_qty());

                            calculatePrice.setNet(new Money(currencyNet, option.price().doubleValue()));
                            calculatePrice.calculate();

                            ticket.setMoney(new MoneyWithRate(
                                    calculatePrice.getCalculatedPrice().getId(),
                                    calculatePrice.getCalculatedPrice().getSales().getCurrency(),
                                    calculatePrice.getCalculatedPrice().getSales().getAmount()
                            ));

                            //Ticket Category
                            SupplierticketcategoryStc supplierticketcategoryStc = null;
                            if (mapTicketCategoryStc.containsKey(String.valueOf(option.ticket_category()))) {
                                supplierticketcategoryStc = mapTicketCategoryStc.get(String.valueOf(option.ticket_category()));
                            } else {
                                supplierticketcategoryStc = supplierticketcategoryStcRepository.findSupplierticketcategoryStc(this.companyintegratorCin.getId(), String.valueOf(option.ticket_category()));

                                if (supplierticketcategoryStc != null) {
                                    mapTicketCategoryStc.put(String.valueOf(option.ticket_category()), supplierticketcategoryStc);
                                }
                            }

                            if (option.delivery_methods() != null) {
                                ticket.setDeliveries(new ArrayList<>());

                                option.delivery_methods().forEach(delivery_method -> {
                                    SupplierdeliverySud supplierdeliverySud = null;

                                    if (mapTicketDelivery.containsKey(String.valueOf(delivery_method))) {
                                        supplierdeliverySud = mapTicketDelivery.get(String.valueOf(delivery_method));
                                    } else {
                                        supplierdeliverySud = supplierdeliverySudRepository.findBySupplierdeliverySud(this.companyintegratorCin.getId(), String.valueOf(delivery_method));

                                        if (supplierdeliverySud != null)
                                            mapTicketDelivery.put(String.valueOf(delivery_method), supplierdeliverySud);
                                    }

                                    if (supplierdeliverySud != null) {
                                        ticket.getDeliveries().add(new Delivery(
                                                supplierdeliverySud.getId().getSudId(),
                                                supplierdeliverySud.getSudNameEn(),
                                                supplierdeliverySud.getSudNameEs(),
                                                supplierdeliverySud.getSudNameFr(),
                                                supplierdeliverySud.getSudNameIt(),
                                                supplierdeliverySud.getSudNamePt(),
                                                supplierdeliverySud.getSudDescriptionEn(),
                                                supplierdeliverySud.getSudDescriptionEs(),
                                                supplierdeliverySud.getSudDescriptionFr(),
                                                supplierdeliverySud.getSudDescriptionIt(),
                                                supplierdeliverySud.getSudDescriptionPt(),
                                                new Money(
                                                        null,
                                                        supplierdeliverySud.getSudAmount()
                                                ),
                                                supplierdeliverySud.getSud_required()
                                        ));
                                    }
                                });
                            }

                            if (supplierticketcategoryStc != null) {
                                ticket.setTicketCategory(new TicketCategory(
                                        supplierticketcategoryStc.getId().getStcId(),
                                        supplierticketcategoryStc.getStcProductType(),
                                        supplierticketcategoryStc.getStcNameEn(),
                                        supplierticketcategoryStc.getStcNameEs(),
                                        supplierticketcategoryStc.getStcNameFr(),
                                        supplierticketcategoryStc.getStcNameIt(),
                                        supplierticketcategoryStc.getStcNamePt(),
                                        supplierticketcategoryStc.getStcDescriptionEn(),
                                        supplierticketcategoryStc.getStcDescriptionEs(),
                                        supplierticketcategoryStc.getStcDescriptionFr(),
                                        supplierticketcategoryStc.getStcDescriptionIt(),
                                        supplierticketcategoryStc.getStcDescriptionPt()
                                ));
                            }

                            eventTicketResponse.getTickets().add(ticket);
                        });
                    }
                });
            } else {
                eventTicketResponse = null;
            }
        } else {
            eventTicketResponse = null;
        }

        return eventTicketResponse;
    }
}