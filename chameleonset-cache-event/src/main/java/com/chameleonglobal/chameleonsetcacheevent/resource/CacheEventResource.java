package com.chameleonglobal.chameleonsetcacheevent.resource;

import com.chameleonglobal.chameleonsetcacheevent.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcacheevent.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.*;
import com.chameleonglobal.chameleonsetcacheevent.service.CacheEventService;
import com.chameleonglobal.chameleonsetcacheevent.service.CurrencyConvertService;
import com.chameleonglobal.chameleonsetcacheevent.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cache-event/v1")
public class CacheEventResource {

        final CacheEventService cacheEventService;
        final CurrencyConvertService currencyConvertService;
        final EventService eventService;

        public CacheEventResource(CacheEventService cacheEventService, CurrencyConvertService currencyConvertService,
                        EventService eventService) {
                this.cacheEventService = cacheEventService;
                this.currencyConvertService = currencyConvertService;
                this.eventService = eventService;
        }

        @Operation(summary = "generate cache of events", description = "Adds generated cache of events")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Event cache generated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
                        @ApiResponse(responseCode = "400", description = "Invalid event cache request input data")
        })
        @PostMapping("/generate-cache")
        public ResponseEntity<?> generateCache(@RequestParam(value = "load-without-search") boolean loadWithoutSearch,
                        @RequestParam(value = "companyId") String companyId,
                        @RequestParam(value = "integratorId") String integratorID,
                        @RequestParam(value = "methods-to-process") String methodsToProcess) {
                cacheEventService.makeCacheEvent(loadWithoutSearch, companyId, integratorID, methodsToProcess);

                return ResponseEntity.ok().build();
        }

        @Operation(summary = "search list of events", description = "Returns a list of events response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Events found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class))),
                        @ApiResponse(responseCode = "404", description = "Events not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/search")
        public ResponseEntity<Page<Event>> searchEvents(
                        @RequestParam(value = "company-id") String companyID,
                        @RequestParam String searchTerm1,
                        @RequestParam String searchTerm2,
                        @RequestParam String searchTerm3,
                        @RequestParam String searchType,
                        @RequestParam Constants.LANGUAGES_CODE language,
                        @RequestParam(defaultValue = "0") @Min(0) int page,
                        @RequestParam(defaultValue = "10") @Max(100) int size) {

                Page<Event> events = eventService.searchEvents(
                                companyID,
                                searchTerm1,
                                searchTerm2,
                                searchTerm3,
                                searchType,
                                language,
                                PageRequest.of(page, size, Sort.Direction.ASC, "dateTime"));

                return ResponseEntity.ok(events);
        }

        @Operation(summary = "search list of filtered events", description = "Returns a list of filtered events response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Filtered events found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class))),
                        @ApiResponse(responseCode = "404", description = "Filtered events not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/filter-event")
        public ResponseEntity<Page<Event>> searchEvents(
                        @RequestParam(value = "company-id") String companyID,
                        @RequestParam(value = "sport-id") String sportID,
                        @RequestParam(value = "team-id", required = false) String teamID,
                        @RequestParam(value = "venue-id", required = false) String venueID,
                        @RequestParam(value = "event-id", required = false) String eventID,
                        @RequestParam(value = "start-date", required = false) LocalDate startDate,
                        @RequestParam(value = "end-date", required = false) LocalDate endDate,
                        @RequestParam(defaultValue = "0") @Min(0) int page,
                        @RequestParam(defaultValue = "10") @Max(100) int size) {

                Page<Event> events = eventService.filterEvents(
                                companyID,
                                sportID,
                                teamID,
                                venueID,
                                eventID,
                                startDate,
                                endDate,
                                PageRequest.of(page, size, Sort.Direction.ASC, "dateTime"));

                return ResponseEntity.ok(events);
        }

        @Operation(summary = "search list of autocomplete team", description = "Returns a list of autocomplete team response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "list of autocomplete Team found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
                        @ApiResponse(responseCode = "404", description = "Team not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/auto-complete/team")
        public ResponseEntity<?> autoCompleteTeam(@RequestParam(value = "sport-id") UUID sportID,
                        @RequestParam(value = "team") String team) {
                List<DefaultRecord.TeamAutoComplete> teamAutoCompleteList = eventService.autoCompleteTeam(sportID,
                                team);

                return ResponseEntity.ok(teamAutoCompleteList);
        }

        @Operation(summary = "search list of autocomplete venue", description = "Returns a list of autocomplete venue response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "list of autocomplete venue found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
                        @ApiResponse(responseCode = "404", description = "venue not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/auto-complete/venue")
        public ResponseEntity<?> autoCompleteVenue(@RequestParam(value = "sport-id") UUID sportID,
                        @RequestParam(value = "venue") String venue) {
                List<DefaultRecord.VenueAutoComplete> teamAutoCompleteList = eventService.autoCompleteVenue(sportID,
                                venue);

                return ResponseEntity.ok(teamAutoCompleteList);
        }

        @Operation(summary = "search list of autocomplete event", description = "Returns a list of autocomplete event response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "list of autocomplete event found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
                        @ApiResponse(responseCode = "404", description = "event not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/auto-complete/event")
        public ResponseEntity<?> autoCompleteEvent(@RequestParam(value = "sport-id") UUID sportID,
                        @RequestParam(value = "event-name") String eventName) {
                List<DefaultRecord.EventAutoComplete> teamAutoCompleteList = eventService.autoCompleteEvent(sportID,
                                eventName);

                return ResponseEntity.ok(teamAutoCompleteList);
        }

        @Operation(summary = "search list of city", description = "Returns a list of cities response based on company id")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "cities found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Cities.class))),
                        @ApiResponse(responseCode = "404", description = "cities not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid ID supplied")
        })
        @GetMapping("/search-city")
        public ResponseEntity<Cities> searchCity(@RequestParam(value = "company-id") String companyID) {
                return ResponseEntity.ok(eventService.searchCity(companyID));
        }

        @Operation(summary = "search list of competition", description = "Returns a list of competition response based on company id")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "competitions found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Competitions.class))),
                        @ApiResponse(responseCode = "404", description = "competitions not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid ID supplied")
        })
        @GetMapping("/search-competition")
        public ResponseEntity<Competitions> searchCompetition(@RequestParam(value = "company-id") String companyID) {
                return ResponseEntity.ok(eventService.searchCompetition(companyID));
        }

        @Operation(summary = "search list of competition team", description = "Returns a list of competition team response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "competitions team found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompetitionsTeam.class))),
                        @ApiResponse(responseCode = "404", description = "competitions team not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/competition-team")
        public ResponseEntity<CompetitionsTeam> competitionTeams(@RequestParam(value = "company-id") String companyId,
                        @RequestParam(value = "competition-id") String competitionId) {
                CompetitionsTeam competitionTeam = eventService.competitionTeam(companyId, competitionId);

                return ResponseEntity.ok(competitionTeam);
        }

        @Operation(summary = "search list of competition sport", description = "Returns a list of competition sport response based on company id")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "competitions sport found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanySport.class))),
                        @ApiResponse(responseCode = "404", description = "competitions sport not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid ID supplied")
        })
        @GetMapping("/company-sport")
        public ResponseEntity<CompanySport> companySport(@RequestParam(value = "company-id") String companyId) {
                CompanySport sport = eventService.companySport(companyId);
                if (sport == null)
                        return ResponseEntity.notFound().build();
                return ResponseEntity.ok(sport);
        }

        @Operation(summary = "search list of SportTeam", description = "Returns a list of SportTeam response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "SportTeams found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SportTeam.class))),
                        @ApiResponse(responseCode = "404", description = "SportTeams not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/sport-team")
        public ResponseEntity<SportTeam> sportTeam(@RequestParam(value = "company-id") String companyId,
                        @RequestParam(value = "sport-id") String sportId) {
                return ResponseEntity.ok(eventService.sportTeam(companyId, sportId));
        }

        @Operation(summary = "search event info", description = "Returns a event info response based on their unique IDs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "event info found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Event.class))),
                        @ApiResponse(responseCode = "404", description = "event info not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
        })
        @GetMapping("/event-info")
        public ResponseEntity<Event> eventInfo(@RequestParam(value = "company-id") String companyId,
                        @RequestParam(value = "event-id") String eventId,
                        @RequestParam(value = "ip-address", required = false) String ipAddress,
                        @RequestParam Constants.LANGUAGES_CODE language) throws Exception {
                Event event = eventService.eventInfo(companyId, eventId, ipAddress, language);

                return ResponseEntity.ok(event);
        }

        @Operation(summary = "add a new event ticket", description = "Adds a new event ticket to the system")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "event ticket created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventTicket.class))),
                        @ApiResponse(responseCode = "400", description = "Invalid event ticket request input data")
        })
        @PostMapping("/event-ticket")
        public ResponseEntity<EventTicket> eventTicket(@RequestBody EventTicketRequest event) throws Exception {
                EventTicket eventTicket = eventService.eventTicket(event);

                return ResponseEntity.ok(eventTicket);
        }

        @Operation(summary = "converts currency", description = "Returns a converted currency info response based on different currencies")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "currency found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Event.class))),
                        @ApiResponse(responseCode = "404", description = "currency not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid currencies supplied")
        })
        @GetMapping("/currency-converter")
        public ResponseEntity<CurrencyConvert> currencyConverter(@RequestParam(value = "from") String from,
                        @RequestParam(value = "to") String to) {
                CurrencyConvert currencyConvert = currencyConvertService.searchCurrencyConvert(from, to);

                return ResponseEntity.ok(currencyConvert);
        }

        @Operation(summary = "generates cache of airport", description = "Generates airport cache to the system")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "cache of airports created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
                        @ApiResponse(responseCode = "400", description = "Invalid request")
        })
        @PostMapping("/generate-cache-airport")
        public ResponseEntity<?> generateCacheAirport() {
                cacheEventService.airportCache();

                return ResponseEntity.ok().build();
        }

        @Operation(summary = "search list of airports", description = "Returns a list of airports response based on term and language")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "airports found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
                        @ApiResponse(responseCode = "404", description = "airports not found"),
                        @ApiResponse(responseCode = "400", description = "Invalid parameter supplied")
        })
        @GetMapping("/search-airport")
        public ResponseEntity<?> searchAirport(@RequestParam(value = "term") String term,
                        @RequestParam Constants.LANGUAGES_CODE language) {
                List<Airport> airportList = eventService.searchAirport(term, language);

                return ResponseEntity.ok(airportList);
        }
}
