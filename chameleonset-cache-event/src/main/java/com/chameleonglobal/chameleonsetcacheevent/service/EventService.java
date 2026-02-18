package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcacheevent.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.*;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.*;
import com.chameleonglobal.chameleonsetcacheevent.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcacheevent.repository.*;
import com.redis.om.spring.search.stream.EntityStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.*;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class EventService {
    private static final Logger logger = LoggerFactory.getLogger(EventService.class);

    final EventRepository eventRepository;
    final CitiesRepository citiesRepository;
    final CompetitionsRepository competitionsRepository;
    final RedisTemplate<Object, Object> redisTemplate;
    final EntityStream entityStream;
    final CompetitionsTeamRepository competitionsTeamRepository;
    final CompanySportRepository companySportRepository;
    final SportTeamRepository sportTeamRepository;
    final CompanyuserCouRepository companyuserCouRepository;
    final CompanymarketplaceCmpRepository companymarketplaceCmpRepository;
    final CalculatedPriceRepository calculatedPriceRepository;
    final CompanyComRepository companyComRepository;
    final VwTeamRepository vwTeamRepository;
    final VenueVenRepository venueVenRepository;
    final EventEveRepository eventEveRepository;

    @Lazy
    @Autowired
    private CacheTravelConnection cacheTravelConnection;

    @Lazy
    @Autowired
    private CacheVitoryLive cacheVitoryLive;

    @Lazy
    @Autowired
    private CacheOneClicket cacheOneClicket;
    @Autowired
    private CalculatePrice calculatePrice;
    @Autowired
    private AirportRepository airportRepository;

    public EventService(EventRepository eventRepository, CitiesRepository citiesRepository,
            CompetitionsRepository competitionsRepository, RedisTemplate<Object, Object> redisTemplate,
            EntityStream entityStream, CompetitionsTeamRepository competitionsTeamRepository,
            CompanySportRepository companySportRepository, SportTeamRepository sportTeamRepository,
            CompanyuserCouRepository companyuserCouRepository,
            CompanymarketplaceCmpRepository companymarketplaceCmpRepository,
            CalculatedPriceRepository calculatedPriceRepository, CompanyComRepository companyComRepository,
            VwTeamRepository vwTeamRepository, VenueVenRepository venueVenRepository,
            EventEveRepository eventEveRepository) {
        this.eventRepository = eventRepository;
        this.citiesRepository = citiesRepository;
        this.competitionsRepository = competitionsRepository;
        this.competitionsTeamRepository = competitionsTeamRepository;
        this.redisTemplate = redisTemplate;
        this.entityStream = entityStream;
        this.companySportRepository = companySportRepository;
        this.sportTeamRepository = sportTeamRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.companymarketplaceCmpRepository = companymarketplaceCmpRepository;
        this.calculatedPriceRepository = calculatedPriceRepository;
        this.companyComRepository = companyComRepository;
        this.vwTeamRepository = vwTeamRepository;
        this.venueVenRepository = venueVenRepository;
        this.eventEveRepository = eventEveRepository;
    }

    public void saveEvents(List<Event> events) {
        int totalEvents = events.size(); // Get total number of airports
        final int[] currentIndex = { 0 }; // Track current position

        events.forEach(event -> {
            currentIndex[0]++; // Increment index for each iteration
            double progressPercentage = (currentIndex[0] * 100.0) / totalEvents; // Calculate percentage

            logger.info("Save event [{}/{}] ({}%) - {} - {} - {}",
                    currentIndex[0],
                    totalEvents,
                    String.format("%.1f", progressPercentage), // Format to 1 decimal place
                    event.getCompany().getCompanyId(),
                    event.getId(),
                    event.getNameEn());

            eventRepository.save(event);

            // Set TTL for 6 days
            redisTemplate.expire("event:" + event.getId(), 6, TimeUnit.DAYS);
        });
    }

    public void saveCompetitions(Competitions competitions) {
        logger.info("Save competition: {}", competitions.getCompanyId());

        competitionsRepository.save(competitions);

        // Set TTL for 6 days
        redisTemplate.expire("competitions:" + competitions.getCompanyId(), 6, TimeUnit.DAYS);
    }

    public void saveCities(Cities cities) {
        logger.info("Save cities: {}", cities.getCompanyId());

        citiesRepository.save(cities);

        // Set TTL for 6 days
        redisTemplate.expire("cities:" + cities.getCompanyId(), 6, TimeUnit.DAYS);
    }

    public void saveCompetitionsTeam(CompetitionsTeam competitionsTeam) {
        logger.info("Save competitionTeam: {}", competitionsTeam.getCompanyId());

        competitionsTeamRepository.save(competitionsTeam);

        // Set TTL for 6 days
        redisTemplate.expire("competitionsTeam:" + competitionsTeam.getCompanyId(), 6, TimeUnit.DAYS);
    }

    public void saveCompanySport(CompanySport companySport) {
        logger.info("Save companySport: {}", companySport.getCompanyId());

        companySportRepository.save(companySport);

        // Set TTL for 6 days
        redisTemplate.expire("companySport:" + companySport.getCompanyId(), 6, TimeUnit.DAYS);
    }

    public void saveSportTeams(SportTeam sportTeam) {
        logger.info("Save sportTeam: {}", sportTeam.getCompanyId());

        sportTeamRepository.save(sportTeam);

        // Set TTL for 6 days
        redisTemplate.expire("sportTeam:" + sportTeam.getCompanyId(), 6, TimeUnit.DAYS);
    }

    public Page<Event> filterEvents(String companyID, String sportID, String teamID, String venueID, String eventID,
            LocalDate startDate, LocalDate endDate, Pageable pageable) {
        long today = LocalDate.now().plusDays(-3650)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();

        long startDateLong = 0;
        long endDateLong = 0;
        if ((startDate != null) && (endDate != null)) {
            startDateLong = startDate
                    .atStartOfDay(ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli();
            endDateLong = endDate
                    .atStartOfDay(ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli();
        }

        if ((!StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfter(companyID, sportID, today,
                    pageable);
        } else if ((StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport and TeamID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndHomeIdOrAwayId(companyID, sportID,
                    today, teamID, teamID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport and venueID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndVenueVenueId(companyID, sportID,
                    today, venueID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport and eventID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndId(companyID, sportID, today,
                    eventID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport and Dates
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetween(companyID, sportID, startDateLong,
                    endDateLong, pageable);
        } else if ((StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport and TeamID and VenueID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndHomeIdOrAwayIdAndVenueVenueId(
                    companyID, sportID, today, teamID, teamID, venueID, pageable);
        } else if ((StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport and TeamID and Dates
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndHomeIdOrAwayId(companyID,
                    sportID, startDateLong, endDateLong, teamID, teamID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (StringUtils.hasText(eventID))
                && (startDate == null) && (endDate == null)) {
            // Search by Company and Sport and VenueID and EventID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndVenueVenueIdAndId(companyID, sportID, venueID,
                    eventID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueId(companyID, sportID,
                    startDateLong, endDateLong, venueID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (!StringUtils.hasText(venueID)) && (StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport EventId and Dates
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndId(companyID, sportID,
                    startDateLong, endDateLong, eventID, pageable);
        } else if ((StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (!StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueIdAndHomeIdOrAwayId(
                    companyID, sportID, startDateLong, endDateLong, venueID, teamID, teamID, pageable);
        } else if ((!StringUtils.hasText(teamID)) && (StringUtils.hasText(venueID)) && (StringUtils.hasText(eventID))
                && (startDate != null) && (endDate != null)) {
            // Search by Company and Sport and VenueID and EventID
            return eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueIdAndId(companyID,
                    sportID, startDateLong, endDateLong, venueID, eventID, pageable);
        }

        return null;
    }

    public Page<Event> searchEvents(String companyId, String searchTerm1, String searchTerm2, String searchTerm3,
            String searchType, Constants.LANGUAGES_CODE language, Pageable pageable) {

        long today = LocalDate.now().plusDays(-3650)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();

        return switch (searchType) {
            case "team" ->
                eventRepository.findByCompanyCompanyIdAndHomeIdOrAwayId(companyId, searchTerm1, searchTerm1, pageable);
            case "principal" ->
                eventRepository.findByCompanyCompanyIdAndDateTimeAfterAndPrincipalEvent(companyId, today, true,
                        pageable);
            case "sportTicket" ->
                eventRepository.findByCompanyCompanyIdAndDateTimeAfterAndSportTicket(companyId, today, true, pageable);
            case "sport" ->
                eventRepository.findByCompanyCompanyIdAndSportIdAndDateTimeAfter(companyId, searchTerm1, today,
                        pageable);
            case "searchEngine" ->
                searchEventToEngine(companyId, searchTerm1, searchTerm2, searchTerm3, language, today, pageable);
            case "competition" ->
                eventRepository.findByCompanyCompanyIdAndCompetitionIdAndDateTimeAfter(companyId, searchTerm1, today,
                        pageable);
            case "name_contain" ->
                eventRepository.findByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndDateTimeAfter(companyId,
                        searchTerm1, today, pageable);

            default -> throw new IllegalArgumentException("Invalid search type");
        };
    }

    private Page<Event> searchEventToEngine(String companyId, String searchTerm1, String searchTerm2,
            String searchTerm3, Constants.LANGUAGES_CODE language, long today, Pageable pageable) {

        long startDate = 0;
        long endDate = 0;
        if (StringUtils.hasText(searchTerm3)) {
            String[] dates = searchTerm3.split("#");
            if (dates.length > 1) {
                startDate = LocalDate.parse(dates[0]).atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli();

                endDate = LocalDate.parse(dates[1]).atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli();
            }
        }

        Page<Event> eventPage = null;
        // Use the findAll method that accepts Example and Pageable to get a Page<Event>
        if (StringUtils.hasText(searchTerm1) && !StringUtils.hasText(searchTerm2)
                && !StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndDateTimeAfter(companyId,
                    searchTerm1, today, pageable);
        } else if (!StringUtils.hasText(searchTerm1) && StringUtils.hasText(searchTerm2)
                && !StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findAllByCityAndDateTimeAfter(searchTerm2, today, pageable);
        } else if (!StringUtils.hasText(searchTerm1) && !StringUtils.hasText(searchTerm2)
                && StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findAllByCompanyCompanyIdAndDateTimeBetween(companyId, startDate, endDate,
                    pageable);
        } else if (StringUtils.hasText(searchTerm1) && StringUtils.hasText(searchTerm2)
                && !StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findAllByNameEnAndCityAndDateTimeAfter(searchTerm1, searchTerm2, today,
                    pageable);
        } else if (!StringUtils.hasText(searchTerm1) && StringUtils.hasText(searchTerm2)
                && StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findAllByCompanyCompanyIdAndCityAndDateTimeBetween(companyId, searchTerm2,
                    startDate, endDate, pageable);
        } else if (StringUtils.hasText(searchTerm1) && !StringUtils.hasText(searchTerm2)
                && StringUtils.hasText(searchTerm3)) {
            eventPage = eventRepository.findAllByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndDateTimeBetween(
                    companyId, searchTerm1, startDate, endDate, pageable);
        } else if (StringUtils.hasText(searchTerm1) && StringUtils.hasText(searchTerm2)
                && StringUtils.hasText(searchTerm3)) {
            // aqui
            eventPage = eventRepository.findAllByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndCityAndDateTimeBetween(
                    companyId, searchTerm1, searchTerm2, startDate, endDate, pageable);
        } else {
            eventPage = eventRepository.findAllByDateTimeIsAfter(today, pageable);
        }

        if (eventPage.hasContent()) {
            logger.info("Found {} events", eventPage.getTotalElements());
        } else {
            throw new ChameleonException(HttpStatus.NOT_FOUND, "No events found.");
        }

        return eventPage;
    }

    public Competitions searchCompetition(String companyId) {
        return competitionsRepository.findById(companyId).orElse(null);
    }

    public Cities searchCity(String companyId) {
        return citiesRepository.findById(companyId).orElse(null);
    }

    public Event eventInfo(String companyId, String eventId, String ipAddress, Constants.LANGUAGES_CODE language)
            throws Exception {
        // First we need to get the event
        Page<Event> eventSearch = eventRepository.findByCompanyCompanyIdAndId(companyId, eventId, PageRequest.of(0, 1));

        if (!eventSearch.hasContent())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "No events found.");

        MainCacheIntegrator mainCacheIntegrator = getMainCacheIntegrator(eventSearch);

        Event eventResult = null;
        if (mainCacheIntegrator != null)
            eventResult = mainCacheIntegrator.productInfo(eventSearch.getContent().getFirst(), ipAddress);

        return eventResult;
    }

    private MainCacheIntegrator getMainCacheIntegrator(Page<Event> eventSearch) {
        Event eventSearchResult = eventSearch.getContent().getFirst();

        // We will check the integrator to process the integration and get all
        // information
        MainCacheIntegrator mainCacheIntegrator = null;
        if (eventSearchResult.getIntegrator().getName().equals(Constants.INTEGRATOR.TRAVEL_CONNECTION.code))
            mainCacheIntegrator = this.cacheTravelConnection;
        else if (eventSearchResult.getIntegrator().getName().equals(Constants.INTEGRATOR.ONE_CLICKET.code))
            mainCacheIntegrator = this.cacheOneClicket;
        else if (eventSearchResult.getIntegrator().getName().equals(Constants.INTEGRATOR.VICTORYLIVE.code))
            mainCacheIntegrator = this.cacheVitoryLive;
        return mainCacheIntegrator;
    }

    public CompetitionsTeam competitionTeam(String companyId, String competitionId) {
        CompetitionsTeam competitionsTeam = competitionsTeamRepository.findById(companyId).orElse(null);

        if (competitionsTeam != null) {
            CompetitionTeam competitionTeam = competitionsTeam.getCompetitionTeams().stream()
                    .filter(competitionTeam1 -> competitionTeam1.getCompetitionId().equals(competitionId))
                    .findFirst().orElse(null);

            if (competitionTeam != null) {
                competitionsTeam.getCompetitionTeams().clear();
                competitionsTeam.getCompetitionTeams().add(competitionTeam);
            }
        }

        return competitionsTeam;
    }

    public CompanySport companySport(String companyId) {
        return companySportRepository.findById(companyId).orElse(null);
    }

    public SportTeam sportTeam(String companyId, String sportId) {
        SportTeam sportTeam = sportTeamRepository.findByCompanyId(companyId);

        if (sportTeam != null) {
            SportTeam.SportTeams sportTeams = sportTeam.getSportTeams().stream()
                    .filter(sportTeams1 -> sportTeams1.getSportId().equals(sportId)).findFirst().orElse(null);

            if (sportTeams != null) {
                sportTeam.getSportTeams().clear();
                sportTeam.getSportTeams().add(sportTeams);
            }
        }

        return sportTeam;
    }

    public EventTicket eventTicket(EventTicketRequest event) throws Exception {
        // First we need to get the event
        Page<Event> eventSearch = eventRepository.findByCompanyCompanyIdAndId(event.getCompanyId().toString(),
                event.getEvent().getId().toString(), PageRequest.of(0, 1));

        if (!eventSearch.hasContent())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "No events found.");

        CompanyuserCou companyuserCou = null;
        if (event.getUserId() != null) {
            companyuserCou = this.companyuserCouRepository.findByCouId(event.getUserId());
            if (companyuserCou == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "User not found.");
        }

        MainCacheIntegrator mainCacheIntegrator = getMainCacheIntegrator(eventSearch);

        // We need to check if the company.id it's the same of integrator.company
        Event eventSearchItem = eventSearch.getContent().getFirst();

        EventTicket eventResultIntegrator = null;
        if (!eventSearchItem.getCompany().getCompanyId().equals(eventSearchItem.getIntegrator().getCompanyId())) {
            // We need to get the price with the supplier of the product
            if (mainCacheIntegrator != null) {
                eventResultIntegrator = mainCacheIntegrator.eventTicket(eventSearchItem.getIntegrator().getCompanyId(),
                        event.getEvent().getMoney().getCurrency(), eventSearch.getContent().getFirst(), null);

                if (eventResultIntegrator != null) {
                    logger.info("Event ticket found for Supplier Integrator");
                }
            }

            CompanymarketplaceCmp companymarketplaceCmp = companymarketplaceCmpRepository.findCompanymarketplaceCmp(
                    UUID.fromString(eventSearchItem.getCompany().getCompanyId()),
                    0,
                    UUID.fromString(eventSearchItem.getIntegrator().getCompanyId()),
                    0);

            if (companymarketplaceCmp == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "CompanymarketplaceCmp not found.");

            DefaultRecord.MarkupConfig markupConfig = calculatePrice.commissionMarkupConfig(companymarketplaceCmp);

            // We need to get all tickets
            eventResultIntegrator.getTickets().forEach(ticket -> {
                double finalPrice = ticket.getMoney().getAmount();

                // Add the Markup on MarketPlace
                finalPrice = calculatePrice.calculatedPrice(eventSearchItem.getCompany().getCompanyId(), markupConfig,
                        finalPrice, Constants.CALCULATED_TYPE.MARKUP.code);

                double amountDiff = finalPrice - ticket.getMoney().getAmount();

                ticket.getMoney().setAmount(finalPrice);

                // get The REDIS rate ID and update it
                Optional<CalculatedPrice> calculatedPrice = this.calculatedPriceRepository
                        .findById(ticket.getMoney().getRateId());
                if (calculatedPrice.isPresent()) {
                    calculatedPrice.get().getSales().setAmount(finalPrice);

                    calculatedPrice.get().getCompositions().add(new CalculatedPrice.Composition(
                            eventSearchItem.getCompany().getCompanyId(),
                            Constants.CALCULATED_TYPE.MARKETPLACE.code,
                            markupConfig.mkpType(),
                            markupConfig.mkpValue().doubleValue(),
                            amountDiff));

                    this.calculatedPriceRepository.update(calculatedPrice.get());
                    this.calculatedPriceRepository.setExpiration(calculatedPrice.get().getId(), (long) 1,
                            TimeUnit.DAYS);
                }
            });

            // Now we need to get hte company information to get all markup values to the
            // client
            CompanyCom companyCom = companyComRepository
                    .findByCompanyCom(UUID.fromString(eventSearchItem.getCompany().getCompanyId()), (long) 0);
            if (companyCom == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found.");

            DefaultRecord.MarkupConfig markupConfigCompanyCom;
            DefaultRecord.MarkupConfig commissionConfigCompanyCom = calculatePrice.commissionMarkupConfig(companyCom);

            // Get the markup B2C or Company Markup
            if (event.getUserId() == null) {
                markupConfigCompanyCom = new DefaultRecord.MarkupConfig(
                        companyCom.getComMkpB2CTicketType(),
                        companyCom.getComMkpB2CTicketValue());
            } else {
                markupConfigCompanyCom = calculatePrice.commissionMarkupConfig(companyCom);
            }

            // Commission by User
            DefaultRecord.MarkupConfig commissionUser;
            if (companyuserCou != null)
                commissionUser = calculatePrice.commissionMarkupConfig(companyuserCou);
            else {
                commissionUser = null;
            }

            // Calculate the new value markup company
            eventResultIntegrator.getTickets().forEach(ticket -> {
                // get The REDIS rate ID and update it
                Optional<CalculatedPrice> calculatedPrice = this.calculatedPriceRepository
                        .findById(ticket.getMoney().getRateId());

                // Calculate the markup by company
                double finalPrice = ticket.getMoney().getAmount();

                if (markupConfigCompanyCom.mkpValue().doubleValue() > 0) {
                    // Calculate the Markup by Company
                    finalPrice = calculatePrice.calculatedPrice(eventSearchItem.getCompany().getCompanyId(),
                            markupConfigCompanyCom, finalPrice, Constants.CALCULATED_TYPE.MARKUP.code);

                    double amountDiff = finalPrice - ticket.getMoney().getAmount();

                    ticket.getMoney().setAmount(finalPrice);

                    if (calculatedPrice.isPresent()) {
                        calculatedPrice.get().getSales().setAmount(finalPrice);

                        calculatedPrice.get().getCompositions().add(new CalculatedPrice.Composition(
                                eventSearchItem.getCompany().getCompanyId(),
                                Constants.CALCULATED_TYPE.MARKUP.code,
                                markupConfigCompanyCom.mkpType(),
                                markupConfigCompanyCom.mkpValue().doubleValue(),
                                amountDiff));
                    }
                }

                // Calculate the commission by Company
                if (commissionConfigCompanyCom != null) {
                    if (commissionConfigCompanyCom.mkpValue().doubleValue() > 0) {
                        // Calculate the Commission by Company
                        finalPrice = calculatePrice.calculatedPrice(eventSearchItem.getCompany().getCompanyId(),
                                commissionConfigCompanyCom, finalPrice, Constants.CALCULATED_TYPE.COMMISSION.code);

                        double amountDiff = finalPrice - ticket.getMoney().getAmount();

                        ticket.getMoney().setAmount(finalPrice);

                        if (calculatedPrice.isPresent()) {
                            calculatedPrice.get().getSales().setAmount(finalPrice);

                            calculatedPrice.get().getCompositions().add(new CalculatedPrice.Composition(
                                    eventSearchItem.getCompany().getCompanyId(),
                                    Constants.CALCULATED_TYPE.COMMISSION.code,
                                    commissionConfigCompanyCom.mkpType(),
                                    commissionConfigCompanyCom.mkpValue().doubleValue(),
                                    amountDiff));
                        }
                    }
                }

                if (commissionUser != null) {
                    if (commissionUser.mkpValue().doubleValue() > 0) {
                        // Calculate the Commission by Company
                        finalPrice = calculatePrice.calculatedPrice(eventSearchItem.getCompany().getCompanyId(),
                                commissionUser, finalPrice, Constants.CALCULATED_TYPE.COMMISSION.code);

                        double amountDiff = finalPrice - ticket.getMoney().getAmount();

                        ticket.getMoney().setAmount(finalPrice);

                        if (calculatedPrice.isPresent()) {
                            calculatedPrice.get().getSales().setAmount(finalPrice);

                            calculatedPrice.get().getCompositions().add(new CalculatedPrice.Composition(
                                    eventSearchItem.getCompany().getCompanyId(),
                                    Constants.CALCULATED_TYPE.COMMISSION_USER.code,
                                    commissionUser.mkpType(),
                                    commissionUser.mkpValue().doubleValue(),
                                    amountDiff));
                        }
                    }
                }

                if (calculatedPrice.isPresent()) {
                    this.calculatedPriceRepository.update(calculatedPrice.get());
                    this.calculatedPriceRepository.setExpiration(calculatedPrice.get().getId(), (long) 1,
                            TimeUnit.DAYS);
                }
            });
        } else {
            eventResultIntegrator = mainCacheIntegrator.eventTicket(eventSearchItem.getCompany().getCompanyId(),
                    event.getEvent().getMoney().getCurrency(), eventSearch.getContent().getFirst(), companyuserCou);
        }

        return eventResultIntegrator;
    }

    public List<Airport> searchAirport(String term, Constants.LANGUAGES_CODE language) {
        Airport airport = switch (language) {
            case EN -> Airport.builder().nameEn(term).build();
            case ES -> Airport.builder().nameEs(term).build();
            case FR -> Airport.builder().nameFr(term).build();
            case IT -> Airport.builder().nameIt(term).build();
            case PT -> Airport.builder().namePt(term).build();
        };

        City city = switch (language) {
            case EN -> City.builder().nameEn(term).build();
            case ES -> City.builder().nameEs(term).build();
            case FR -> City.builder().nameFr(term).build();
            case IT -> City.builder().nameIt(term).build();
            case PT -> City.builder().namePt(term).build();
        };

        Airport.Address address = Airport.Address.builder().city(city).build();

        airport.setAddress(address);

        ExampleMatcher matcher = ExampleMatcher.matchingAny()
                .withMatcher("nameEn", ExampleMatcher.GenericPropertyMatchers.contains().caseSensitive())
                .withMatcher("address.city.nameEn", ExampleMatcher.GenericPropertyMatchers.contains().caseSensitive())
                .withIgnorePaths("id", "iata", "nameEs", "nameFr", "nameIt", "namePt",
                        "address.address1", "address.address2", "address.postalCode",
                        "address.latitude", "address.longitude");

        Example<Airport> eventExample = Example.of(airport, matcher);

        Iterable<Airport> eventPage = airportRepository.findAll(eventExample);

        if (!eventPage.iterator().hasNext()) {
            throw new ChameleonException(HttpStatus.NOT_FOUND, "No airport found.");
        }

        List<Airport> airportListResult = new ArrayList<>();
        eventPage.forEach(airportListResult::add);

        airportListResult.sort(Comparator.comparing(Airport::getOrder));

        return airportListResult;
    }

    public List<DefaultRecord.TeamAutoComplete> autoCompleteTeam(UUID sportID, String team) {
        List<DefaultRecord.TeamAutoComplete> listResult = null;
        List<VwTeam> vwTeamList = vwTeamRepository.findDistinctByEveSportAndTeaNameContainingIgnoreCase(sportID, team);
        if (!CollectionUtils.isEmpty(vwTeamList)) {
            listResult = new ArrayList<>(vwTeamList.stream().map(this::convertToTeamAutoComplete).toList());
        }

        return listResult;
    }

    private DefaultRecord.TeamAutoComplete convertToTeamAutoComplete(VwTeam vwTeam) {
        return new DefaultRecord.TeamAutoComplete(
                vwTeam.getId().getEveSport(),
                vwTeam.getId().getTeaId(),
                vwTeam.getTeaName());
    }

    public List<DefaultRecord.VenueAutoComplete> autoCompleteVenue(UUID sportID, String venueName) {
        List<DefaultRecord.VenueAutoComplete> listResult = null;
        List<VenueVen> venueVenList = venueVenRepository.findVenueVenAutoComplete(sportID, venueName);
        if (!CollectionUtils.isEmpty(venueVenList)) {
            listResult = new ArrayList<>(venueVenList.stream().map(this::convertToVenueAutoComplete).toList());
        }

        return listResult;
    }

    private DefaultRecord.VenueAutoComplete convertToVenueAutoComplete(VenueVen venueVen) {
        return new DefaultRecord.VenueAutoComplete(
                venueVen.getId(),
                venueVen.getVenNameEn());
    }

    public List<DefaultRecord.EventAutoComplete> autoCompleteEvent(UUID sportID, String eventName) {
        List<DefaultRecord.EventAutoComplete> listResult = null;
        List<EventEve> eventEvenAutoComplete = eventEveRepository.findEventEvenAutoComplete(sportID, eventName);
        if (!CollectionUtils.isEmpty(eventEvenAutoComplete)) {
            listResult = new ArrayList<>(eventEvenAutoComplete.stream().map(this::convertToEventAutoComplete).toList());
        }

        return listResult;
    }

    private DefaultRecord.EventAutoComplete convertToEventAutoComplete(EventEve eventEve) {
        return new DefaultRecord.EventAutoComplete(
                eventEve.getId(),
                eventEve.getEveNameEn());
    }
}
