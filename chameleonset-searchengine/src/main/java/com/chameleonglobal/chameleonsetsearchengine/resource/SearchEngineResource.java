package com.chameleonglobal.chameleonsetsearchengine.resource;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.CancellationPolicyRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SearchAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.TransferAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.service.SearchEngineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search/v1")
public class SearchEngineResource {

    final SearchEngineService searchEngineService;

    public SearchEngineResource(SearchEngineService searchEngineService) {
        this.searchEngineService = searchEngineService;
    }

    @Operation(summary = "search air flight tickets", description = "A part of the bundled package where you can search flights for your event")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Air flight requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.FlightResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid air flight request input data")
    })
    @PostMapping("/air")
    public ResponseEntity<?> searchAir(@RequestBody DefaultRecord.AirRequest airRequest) {
        DefaultRecord.FlightResponse flightResponse = this.searchEngineService.searchAir(airRequest);

        return ResponseEntity.ok(flightResponse);
    }

    @Operation(summary = "search transfer", description = "Adds transfer request where it accommodates transportation to destination. An add ons to bundled event package")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transfer requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = TransferAvailRS.class))),
            @ApiResponse(responseCode = "400", description = "Invalid transfer request input data")
    })
    @PostMapping("/transfer")
    public ResponseEntity<?> searchTransfer(@RequestBody DefaultRecord.TransferRequest transferRequest) {
        TransferAvailRS transferAvailRS = this.searchEngineService.searchTransfer(transferRequest);

        return ResponseEntity.ok(transferAvailRS);
    }

    @Operation(summary = "search daily tours", description = "Adds a daily tour search request for an add ons adventure to bundled event package")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Daily tour requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DailyTourAvailAsyncWithPaginationResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid daily tour request input data")
    })
    @PostMapping("/daily-tour")
    public ResponseEntity<?> searchDailyTour(@RequestBody DefaultRecord.ProductRequest productRequest) {
        DailyTourAvailAsyncWithPaginationResponse dailyTourAvailAsyncWithPaginationResponse = this.searchEngineService.searchDailyTour(productRequest);

        return ResponseEntity.ok(dailyTourAvailAsyncWithPaginationResponse);
    }

    @Operation(summary = "search daily tours details", description = "Adds daily tour details search request for the selected daily tour")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Daily tour details requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DailyTourDetailsRS.class))),
            @ApiResponse(responseCode = "400", description = "Invalid daily tour details request input data")
    })
    @PostMapping("/daily-tour/details")
    public ResponseEntity<?> searchDailyTourDetails(@RequestBody DefaultRecord.DetailRequest detailRequest) {
        DailyTourDetailsRS dailyTourDetailsRS = this.searchEngineService.searchDailyTourDetail(detailRequest);

        return ResponseEntity.ok(dailyTourDetailsRS);
    }

    @Operation(summary = "search hotel", description = "Adds hotel search request as part of the bundled event package for accomodations")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchAvailRS.class))),
            @ApiResponse(responseCode = "400", description = "Invalid hotel request input data")
    })
    @PostMapping("/hotel")
    public ResponseEntity<?> searchHotel(@RequestBody DefaultRecord.ProductRequest productRequest) {
        SearchAvailRS searchAvailRS = this.searchEngineService.searchHotel(productRequest);

        return ResponseEntity.ok(searchAvailRS);
    }

    @Operation(summary = "search hotel cancellation policy", description = "Adds hotel search cancellation policy request for the selected hotel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel cancellation policy requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CancellationPolicyRS.class))),
            @ApiResponse(responseCode = "400", description = "Invalid hotel cancellation policy request input data")
    })
    @PostMapping("/hotel/cancellation-policy")
    public ResponseEntity<?> searchHotelCancellationPolicy(@RequestBody DefaultRecord.HotelDetailRequest hotelDetailRequest) {
        CancellationPolicyRS cancellationPolicyRS = this.searchEngineService.searchHotelCancellationPolicy(hotelDetailRequest);

        return ResponseEntity.ok(cancellationPolicyRS);
    }

    @Operation(summary = "search location", description = "Adds location request where it filtered nearby places")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Location requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.TimeZone.class))),
            @ApiResponse(responseCode = "400", description = "Invalid location request input data")
    })
    @GetMapping("/location")
    public ResponseEntity<?> searchLocation(@RequestParam String latitude, @RequestParam String longitude) {
        DefaultRecord.TimeZone timeApiResponse = this.searchEngineService.searchLatitudeLongitudeServiceIPGeoLocation(latitude, longitude);
        if (timeApiResponse != null) {
            return ResponseEntity.ok(timeApiResponse);
        }
        return ResponseEntity.internalServerError().build();
    }

    @Operation(summary = "search location iata", description = "Adds location via iata code request where it filtered nearby places")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Location iata requested successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.DistanceIATA.class))),
            @ApiResponse(responseCode = "400", description = "Invalid location iata request input data")
    })
    @GetMapping("/location-iata")
    public ResponseEntity<?> searchLocationIata(@RequestParam(value = "iata-from") String iataFrom, @RequestParam(value = "iata-to") String iataTo) {
        DefaultRecord.DistanceIATA timeApiResponse = this.searchEngineService.searchIATADistance(iataFrom, iataTo);
        if (timeApiResponse != null) {
            return ResponseEntity.ok(timeApiResponse);
        }
        return ResponseEntity.internalServerError().build();
    }

}
