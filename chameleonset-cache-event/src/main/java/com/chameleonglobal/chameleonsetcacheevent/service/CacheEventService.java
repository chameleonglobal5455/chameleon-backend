package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.LibraryCommons;
import com.chameleonglobal.chameleonsetcacheevent.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.AirportAir;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanymarketplaceCmp;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.*;
import com.chameleonglobal.chameleonsetcacheevent.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class CacheEventService {
    static final Logger logger = LoggerFactory.getLogger(CacheEventService.class);
    final CompanyComRepository companyComRepository;
    final CacheTravelConnection cacheTravelConnection;
    final CacheOneClicket cacheOneClicket;
    final CacheVitoryLive cacheVitoryLive;
    final CompanyintegratorCinRepository companyintegratorCinRepository;
    final EventEveRepository eventEveRepository;
    final CompanymarketplaceCmpRepository companymarketplaceCmpRepository;
    final EventRepository eventRepository;
    final EventService eventService;
    final CityRepository cityRepository;
    final CitiesRepository citiesRepository;
    final CompetitionsRepository competitionsRepository;
    final CompetitionsTeamRepository competitionsTeamRepository;
    final CompanySportRepository companySportRepository;
    final SportTeamRepository sportTeamRepository;
    final AirportAirRepository airportAirRepository;
    final AirportRepository airportRepository;
    final RedisTemplate<Object, Object> redisTemplate;

    @Autowired
    public CacheEventService(CompanyComRepository companyComRepository, CompanyintegratorCinRepository companyintegratorCinRepository,
                             CacheTravelConnection cacheTravelConnection, CacheOneClicket cacheOneClicket, CacheVitoryLive cacheVitoryLive, EventEveRepository eventEveRepository, CompanymarketplaceCmpRepository companymarketplaceCmpRepository, EventRepository eventRepository, EventService eventService, CityRepository cityRepository, CitiesRepository citiesRepository, CompetitionsRepository competitionsRepository, CompetitionsTeamRepository competitionsTeamRepository, CompanySportRepository companySportRepository, SportTeamRepository sportTeamRepository, AirportAirRepository airportAirRepository, AirportRepository airportRepository, RedisTemplate<Object, Object> redisTemplate) {
        this.companyComRepository = companyComRepository;
        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.cacheTravelConnection = cacheTravelConnection;
        this.cacheOneClicket = cacheOneClicket;
        this.cacheVitoryLive = cacheVitoryLive;
        this.eventEveRepository = eventEveRepository;
        this.companymarketplaceCmpRepository = companymarketplaceCmpRepository;
        this.eventRepository = eventRepository;
        this.eventService = eventService;
        this.cityRepository = cityRepository;
        this.citiesRepository = citiesRepository;
        this.competitionsRepository = competitionsRepository;
        this.competitionsTeamRepository = competitionsTeamRepository;
        this.companySportRepository = companySportRepository;
        this.sportTeamRepository = sportTeamRepository;
        this.airportAirRepository = airportAirRepository;
        this.airportRepository = airportRepository;
        this.redisTemplate = redisTemplate;
    }

    public void makeCacheEvent(boolean loadWithoutSearch, String companyId, String integratorID, String methodsToProcess) {
        //We need to know all CompanyCom with Sequence = 0 and if they have an CompanyintegratorCin
        List<CompanyCom> companyComs = null;
        if (StringUtils.hasText(companyId)) {
            companyComs = new ArrayList<>();
            companyComs.add(companyComRepository.findByCompanyCom(UUID.fromString(companyId), (long) 0));
        } else {
            companyComs = companyComRepository.findAllMasterCompanyAndEnabled();
        }

        if (!CollectionUtils.isEmpty(companyComs)) {
            Map<String, Set<String>> integratorAlreadyProcessed = new HashMap<>();

            companyComs.forEach(companyCom -> {
                logger.info("Start cache process to {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName());

                //We need to check if the company have any integrator
                if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
                    List<String> integratorList = List.of(integratorID.split(","));

                    companyCom.getCompanyintegratorCins()
                            .stream().filter(CompanyintegratorCin::getCinEnabled)
                            .forEach(companyintegratorCin -> {
                                logger.info("Start cache process to {} - {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName()
                                        , companyintegratorCin.getCinSupplierhubid());

                                if ((integratorList.contains("ALL")) || (integratorList.contains(companyintegratorCin.getCinSupplierhubid()))) {
                                    MainCacheIntegrator mainCacheIntegrator = null;
                                    if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.TRAVEL_CONNECTION.code))
                                        mainCacheIntegrator = this.cacheTravelConnection;
                                    else if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.ONE_CLICKET.code))
                                        mainCacheIntegrator = this.cacheOneClicket;
                                    else if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.VICTORYLIVE.code))
                                        mainCacheIntegrator = this.cacheVitoryLive;

                                    if (mainCacheIntegrator != null) {
                                        //We need to put all integrator processed
                                        Set<String> listIntegrator = integratorAlreadyProcessed.get(companyCom.getId().getComId().toString());
                                        if (listIntegrator == null)
                                            listIntegrator = new HashSet<>();

                                        listIntegrator.add(companyintegratorCin.getCinSupplierhubid());
                                        integratorAlreadyProcessed.put(companyCom.getId().getComId().toString(), listIntegrator);

                                        mainCacheIntegrator.companyId = companyCom.getId().getComId().toString();
                                        mainCacheIntegrator.integratorId = companyintegratorCin.getId().toString();

                                        logger.info("Call. cache process to {} - {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName()
                                                , companyintegratorCin.getCinSupplierhubid());

                                        //Let's call the integration for Country
                                        try {
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.COUNTRY.code))
                                                mainCacheIntegrator.cacheCountry();

                                            //Let's call the competition integration
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.COMPETITION.code))
                                                mainCacheIntegrator.cacheCompetition();

                                            //Let's call the team integration
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.TEAM.code))
                                                mainCacheIntegrator.cacheTeam();

                                            //Let's call the venue
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.VENUE.code))
                                                mainCacheIntegrator.cacheVenue(loadWithoutSearch);

                                            //Let's call the products
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.PRODUCTS.code))
                                                mainCacheIntegrator.cacheProducts();

                                            //Load Delivery
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.DELIVERY.code))
                                                mainCacheIntegrator.cacheDelivery();

                                            //Load Ticket Category
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.TICKET_CATEGORY.code))
                                                mainCacheIntegrator.cacheTicketCategory();

                                            //Load to Redis
                                            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.LOAD_TO_REDIS.code))
                                                mainCacheIntegrator.loadToRedis();
                                        } catch (Exception e) {
                                            throw new RuntimeException(e);
                                        }
                                    }
                                }
                            });
                }

                logger.info("Final cache process to {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName());
            });

            if (methodsToProcess.contains(Constants.METHODS_TO_PROCESS.MARKETPLACE.code))
                marketPlaceEventProducts(companyComs, integratorAlreadyProcessed);

            logger.info("Completed cache process");
        }
    }

    private void marketPlaceEventProducts(List<CompanyCom> companyComs, Map<String, Set<String>> integratorAlreadyProcessed) {
        //Now we need to process the marketplace integration
        companyComs.forEach(companyCom -> {
            List<CompanymarketplaceCmp> companymarketplaceCmps = companymarketplaceCmpRepository.findByCompanymarketplaceCmpOrigin(companyCom.getId().getComId(), companyCom.getId().getComSequence());
            if (!CollectionUtils.isEmpty(companymarketplaceCmps)) {
                companymarketplaceCmps.forEach(companymarketplaceCmp -> {
                    /*
                     * We need to get all products (events) on redis inside the DEST marketplace.
                     * With this products we will filter all integration that we didn't already processed and import to
                     * the origin with the new information
                     */
                    logger.info("Process marketplace - {} - {}", companymarketplaceCmp.getCompanyCom().getComName(), companymarketplaceCmp.getCompanyCom1().getComName());

                    List<Event> eventByDestinationCompany = eventRepository.findByCompanyCompanyId(companymarketplaceCmp.getId().getCmpCompanyDest().toString());
                    if (!CollectionUtils.isEmpty(eventByDestinationCompany)) {
                        logger.info("{} events found inside {}", eventByDestinationCompany.size(), companymarketplaceCmp.getCompanyCom1().getComName());

                        List<Event> eventToSave = new ArrayList<>();

                        Set<String> listIntegratorProcessed = integratorAlreadyProcessed.get(companymarketplaceCmp.getId().getCmpCompanyReq().toString());

                        Cities cities = citiesRepository.findByCompanyId(companymarketplaceCmp.getId().getCmpCompanyReq().toString());
                        if (cities == null) {
                            cities = new Cities();
                            cities.setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                            cities.setCities(new ArrayList<>());
                        }

                        Competitions competitions = competitionsRepository.findByCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                        if (competitions == null) {
                            competitions = new Competitions();
                            competitions.setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                            competitions.setCompetitions(new ArrayList<>());
                        }

                        CompetitionsTeam competitionsTeam = competitionsTeamRepository.findByCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                        if (competitionsTeam == null) {
                            competitionsTeam = new CompetitionsTeam();
                            competitionsTeam.setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                            competitionsTeam.setCompetitionTeams(new ArrayList<>());
                        }

                        CompanySport companySport = companySportRepository.findByCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                        if (companySport == null) {
                            companySport = new CompanySport();
                            companySport.setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                            companySport.setSports(new ArrayList<>());
                        }

                        SportTeam sportTeam = sportTeamRepository.findByCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                        if (sportTeam == null) {
                            sportTeam = new SportTeam();
                            sportTeam.setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                            sportTeam.setSportTeams(new ArrayList<>());
                        }

                        Cities finalCities = cities;
                        Competitions finalCompetitions = competitions;
                        CompetitionsTeam finalCompetitionsTeam = competitionsTeam;
                        CompanySport finalCompanySport = companySport;
                        SportTeam finalSportTeam = sportTeam;
                        eventByDestinationCompany.forEach(event -> {
                            boolean canProcess = true;

                            //We need to check if the request company already processed this supplier integrator
                            if (listIntegratorProcessed != null) {
                                if (listIntegratorProcessed.contains(event.getIntegrator().getName()))
                                    canProcess = false;
                            }

                            if (canProcess) {
                                logger.info("Marketplace event - {}", event.getNameEn());

                                //Now we need to rebuild the company and add the integrator information;
                                event.setId(UUID.randomUUID().toString());

                                event.getCompany().setCompanyId(companymarketplaceCmp.getCompanyCom().getId().getComId().toString());
                                event.getCompany().setCompanyName(companymarketplaceCmp.getCompanyCom().getComName());

                                event.getIntegrator().setCompanyId(companymarketplaceCmp.getCompanyCom1().getId().getComId().toString());

                                //City to Supplier
                                City cityItem = finalCities.getCities().stream().filter(city1 -> city1.getId().equals(event.getVenue().getCity().getId()))
                                        .findFirst().orElse(null);

                                if (cityItem == null)
                                    finalCities.getCities().add(new City(
                                            event.getVenue().getCity().getId(),
                                            companymarketplaceCmp.getCompanyCom().getId().getComId().toString(),
                                            event.getVenue().getCity().getNameEn(),
                                            event.getVenue().getCity().getNameEs(),
                                            event.getVenue().getCity().getNameFr(),
                                            event.getVenue().getCity().getNameIt(),
                                            event.getVenue().getCity().getNamePt(),
                                            event.getVenue().getCity().getProvinceEn(),
                                            event.getVenue().getCity().getProvinceEs(),
                                            event.getVenue().getCity().getProvinceFr(),
                                            event.getVenue().getCity().getProvinceIt(),
                                            event.getVenue().getCity().getProvincePt(),
                                            event.getVenue().getCity().getLongitude(),
                                            event.getVenue().getCity().getLatitude(),
                                            event.getVenue().getCity().getCountry()
                                    ));

                                //Competition to Supplier
                                Competition competition = finalCompetitions.getCompetitions().stream()
                                        .filter(competition1 -> competition1.getId().equals(event.getCompetition().getId()))
                                        .findFirst().orElse(null);

                                if (competition == null) {
                                    finalCompetitions.getCompetitions().add(new Competition(
                                            event.getCompetition().getId(),
                                            companymarketplaceCmp.getCompanyCom().getId().getComId().toString(),
                                            event.getCompetition().getNameEn(),
                                            event.getCompetition().getNameEs(),
                                            event.getCompetition().getNameFr(),
                                            event.getCompetition().getNameIt(),
                                            event.getCompetition().getNamePt(),
                                            event.getCompetition().getDescriptionEn(),
                                            event.getCompetition().getDescriptionEs(),
                                            event.getCompetition().getDescriptionFr(),
                                            event.getCompetition().getDescriptionIt(),
                                            event.getCompetition().getDescriptionPt(),
                                            event.getCompetition().getLogoPath()
                                    ));
                                }

                                //Competition Team
                                CompetitionTeam competitionTeam = finalCompetitionsTeam.getCompetitionTeams().stream()
                                        .filter(competitionTeamItem -> competitionTeamItem.getCompetitionId().equals(event.getCompetition().getId()))
                                        .findFirst().orElse(null);
                                if (competitionTeam == null) {
                                    competitionTeam = new CompetitionTeam(event.getCompetition().getId(), new ArrayList<>());
                                    finalCompetitionsTeam.getCompetitionTeams().add(competitionTeam);
                                }

                                Team team1 = competitionTeam.getTeams().stream().filter(team -> team.getId().equals(event.getHome().getId()))
                                        .findFirst().orElse(null);
                                if (team1 == null)
                                    competitionTeam.getTeams().add(event.getHome());

                                team1 = competitionTeam.getTeams().stream().filter(team -> team.getId().equals(event.getAway().getId()))
                                        .findFirst().orElse(null);
                                if (team1 == null)
                                    competitionTeam.getTeams().add(event.getAway());

                                //Company Sport
                                Sport sport = finalCompanySport.getSports().stream().filter(sport1 -> sport1.getId().equals(event.getSport().getId()))
                                        .findFirst().orElse(null);
                                if (sport == null) {
                                    finalCompanySport.getSports().add(new Sport(
                                            event.getSport().getId(),
                                            companymarketplaceCmp.getCompanyCom().getId().getComId().toString(),
                                            event.getSport().getNameEn(),
                                            event.getSport().getNameEs(),
                                            event.getSport().getNameFr(),
                                            event.getSport().getNameIt(),
                                            event.getSport().getNamePt(),
                                            event.getSport().getLogoPath(),
                                            event.getSport().isSport()
                                    ));
                                }

                                SportTeam.SportTeams sportTeams = finalSportTeam.getSportTeams().stream()
                                        .filter(sportTeamsItem -> sportTeamsItem.getSportId().equals(event.getSport().getId()))
                                        .findFirst().orElse(null);

                                if (sportTeams == null) {
                                    sportTeams = new SportTeam.SportTeams(
                                            event.getSport().getId(),
                                            event.getSport().isSport(),
                                            new ArrayList<>()
                                    );

                                    finalSportTeam.getSportTeams().add(sportTeams);
                                }

                                Team team = sportTeams.getTeams().stream().filter(teamItem -> teamItem.getId().equals(event.getHome().getId()))
                                        .findFirst().orElse(null);
                                if (team == null)
                                    sportTeams.getTeams().add(event.getHome());

                                team = sportTeams.getTeams().stream().filter(teamItem -> teamItem.getId().equals(event.getAway().getId()))
                                        .findFirst().orElse(null);
                                if (team == null)
                                    sportTeams.getTeams().add(event.getAway());

                                //Save Event
                                eventToSave.add(event);
                            } else {
                                logger.info("Marketplace event - {} already processed", event.getNameEn());
                            }
                        });

                        logger.info("Finalized");

                        if (!CollectionUtils.isEmpty(eventToSave))
                            eventService.saveEvents(eventToSave);

                        eventService.saveCities(cities);

                        eventService.saveCompetitions(competitions);

                        eventService.saveCompetitionsTeam(competitionsTeam);

                        eventService.saveCompanySport(companySport);

                        eventService.saveSportTeams(sportTeam);
                    } else {
                        logger.info("Didn't find any event for {}", companymarketplaceCmp.getId().getCmpCompanyDest());
                    }
                });
            }
        });

    }

    public void airportCache() {
        //Clear all Airports
        List<Airport> airports = airportRepository.findAll();
        if (!CollectionUtils.isEmpty(airports)) {
            airportRepository.deleteAll(airports);
        }

        //Get all Airport
        List<AirportAir> airportAirList = airportAirRepository.findAll();
        if (!CollectionUtils.isEmpty(airportAirList)) {
            List<Airport> airportListToLoad = new ArrayList<>();

            int totalAirports = airportAirList.size(); // Get total number of airports
            final int[] currentIndex = {0}; // Track current position

            airportAirList.forEach(airportAir -> {
                currentIndex[0]++; // Increment index for each iteration
                double progressPercentage = (currentIndex[0] * 100.0) / totalAirports; // Calculate percentage

                logger.info("Processing Airport [{}/{}] ({}%) - {} - {}",
                        currentIndex[0],
                        totalAirports,
                        String.format("%.1f", progressPercentage), // Format to 1 decimal place
                        airportAir.getAitIatacode(),
                        airportAir.getAirNameEn());

                airportListToLoad.add(new Airport(
                        airportAir.getId().toString(),
                        airportAir.getAirNameEn(),
                        airportAir.getAirNameEs(),
                        airportAir.getAirNameFr(),
                        airportAir.getAirNameIt(),
                        airportAir.getAirNamePt(),
                        airportAir.getAitIatacode(),
                        airportAir.getAitCity().getId().toString(),
                        airportAir.getAirOrder(),
                        new Airport.Address(
                                airportAir.getAirAddress1(),
                                airportAir.getAirAddress2(),
                                airportAir.getAirPostalcode(),
                                airportAir.getAirLatitude().toString(),
                                airportAir.getAirLongitude().toString(),
                                LibraryCommons.buildCityCit(airportAir.getAitCity(), "")
                        )
                ));
            });

            logger.info("Save Airport - {}", airportListToLoad.size());

            airportRepository.saveAll(airportListToLoad);

            logger.info("Finished Save Airport");
        }
    }
}
