package com.chameleonglobal.chameleonintdowntown.resource;

import com.chameleonglobal.chameleonintdowntown.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonintdowntown.service.DowntownTravelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/downtown/v1")
public class DowntownTravelResource {
    final DowntownTravelService downtownTravelService;

    public DowntownTravelResource(DowntownTravelService downtownTravelService) {
        this.downtownTravelService = downtownTravelService;
    }

    @PostMapping("/flight-search")
    public ResponseEntity<?> flightSearch(@RequestParam(value = "company-id") String companyID,
                                          @RequestBody DefaultRecord.AirRequest airRequest) {
        return ResponseEntity.ok().body(downtownTravelService.search(companyID, airRequest));
    }

    @PostMapping("/preliminary_booking")
    public ResponseEntity<?> preliminaryBooking(@RequestParam(value = "company-id") String companyID,
                                                @RequestBody DefaultRecord.PreliminaryBookRequest preliminaryBookRequest) {
        return ResponseEntity.ok().body(downtownTravelService.preliminaryBooking(companyID, preliminaryBookRequest));
    }

    @PostMapping("/booking")
    public ResponseEntity<?> booking(@RequestParam(value = "company-id") String companyID,
                                     @RequestBody DefaultRecord.BookingRequest bookingRequest) {
        return ResponseEntity.ok().body(downtownTravelService.booking(companyID, bookingRequest));
    }

    @DeleteMapping("/cancel")
    public ResponseEntity<?> cancel(@RequestBody DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return ResponseEntity.ok().body( downtownTravelService.cancel(cancelBookingRequest));
    }
}
