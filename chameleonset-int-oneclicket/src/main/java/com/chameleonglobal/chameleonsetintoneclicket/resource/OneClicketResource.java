package com.chameleonglobal.chameleonsetintoneclicket.resource;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.service.OneClicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/oneclicket/v1")
public class OneClicketResource {

    final OneClicketService oneClicketService;

    public OneClicketResource(OneClicketService oneClicketService) {
        this.oneClicketService = oneClicketService;
    }

    @GetMapping("/country")
    public ResponseEntity<?> listCountry(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.listCountry(companyID));
    }

    @GetMapping("/competitions")
    public ResponseEntity<?> listCompetitions(@RequestParam(name = "level", required = false) int level, @RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.listCompetitions(level, companyID));
    }

    @GetMapping("/teams")
    public ResponseEntity<?> listTeams(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.listTeams(companyID));
    }

    @GetMapping("/venues")
    public ResponseEntity<?> listVenues(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.listVenues(companyID));
    }

    @GetMapping("/venues/{venueId}")
    public ResponseEntity<?> venue(@PathVariable long venueId, @RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.venue(venueId));
    }

    @GetMapping("/products")
    public ResponseEntity<?> listProducts(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.listProducts(companyID));
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<?> product(@PathVariable long productId, @RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.product(productId));
    }

    @GetMapping("/stadiums")
    public ResponseEntity<?> stadiums(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.liststadiums(companyID));
    }

    @GetMapping("/stadiums/{stadiumId}")
    public ResponseEntity<?> stadiums(@PathVariable long stadiumId, @RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.stadium(stadiumId));
    }

    @GetMapping("/categories")
    public ResponseEntity<?> categories(@RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.liststadiums(companyID));
    }

    @GetMapping("/ticket")
    public ResponseEntity<?> tickets(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "productId") String productId) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.availableTikets(productId));
    }

    @PostMapping("/orders")
    public ResponseEntity<?> orderBooking(@RequestBody DefaultRecord.OrderBooking orderBookingRequest, @RequestParam(value = "company-id") String companyID) throws Exception {
        oneClicketService.setCompanyId(companyID);

        return ResponseEntity.ok().body(oneClicketService.orderBooking(orderBookingRequest));
    }

}
