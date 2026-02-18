package com.chameleonglobal.chameleonsetinttravelconnection.resource;

import com.chameleonglobal.chameleonsetinttravelconnection.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetinttravelconnection.service.TravelConnectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/travel-connection/v1")
public class TravelConnectionResource {

    final TravelConnectionService travelConnectionService;

    public TravelConnectionResource(TravelConnectionService travelConnectionService) {
        this.travelConnectionService = travelConnectionService;
    }

    @GetMapping("/country")
    public ResponseEntity<?> listCountry(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listCountry());
    }

    @GetMapping("/cities")
    public ResponseEntity<?> listCities(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listCities());
    }

    @GetMapping("/competitions")
    public ResponseEntity<?> listCompetitions(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listCompetitions());
    }

    @GetMapping("/teams")
    public ResponseEntity<?> listTeams(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listTeams());
    }

    @GetMapping("/venues")
    public ResponseEntity<?> listVenues(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listVenues());
    }

    @GetMapping("/venues/{venueId}")
    public ResponseEntity<?> venue(@RequestParam(value = "company-id") String companyID,
                                   @PathVariable long venueId) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.venue(venueId));
    }

    @GetMapping("/delivery")
    public ResponseEntity<?> listDelivery(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listDelivery());
    }

    @GetMapping("/products")
    public ResponseEntity<?> listProducts(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.listProducts());
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<?> product(@PathVariable long productId, @RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.product(productId));
    }

    @GetMapping("/ticket")
    public ResponseEntity<?> tickets(@RequestParam(value = "company-id") String companyID,
                                     @RequestParam(value = "products") String products) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.productTicket(products));
    }

    @GetMapping("/ticket/categories")
    public ResponseEntity<?> ticketsCategories(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.ticketCategories());
    }

    @GetMapping("/orders")
    public ResponseEntity<?> orders(@RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.orders());
    }

    @GetMapping("/orders/{orderId}")
    public ResponseEntity<?> order(@PathVariable String orderId, @RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.order(orderId));
    }

    @PostMapping("/orders")
    public ResponseEntity<?> orderBooking(@RequestBody DefaultRecord.OrderBooking orderBookingRequest, @RequestParam(value = "company-id") String companyID) throws Exception {
        travelConnectionService.setCompanyId(companyID);

        return ResponseEntity.ok().body(travelConnectionService.orderBooking(orderBookingRequest));
    }
}
