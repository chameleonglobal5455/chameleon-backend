package com.chameleonglobal.chameleonsetvictorylife.resource;


import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.service.VictoryLiveService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/victorylive/v1")
public class VictoryLiveResource {

    final VictoryLiveService victoryLiveService;

    public VictoryLiveResource(VictoryLiveService victoryLiveService) {
        this.victoryLiveService = victoryLiveService;
    }

    @GetMapping("/country")
    public ResponseEntity<?> listCountry(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listCountry(companyID,timeout));
    }

    @GetMapping("/competitions")
    public ResponseEntity<?> listCompetitions(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listsCompetitions(companyID,timeout));
    }

    @GetMapping("/teams")
    public ResponseEntity<?> listTeams(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listPerformers(companyID,timeout));
    }

    @GetMapping("/venues")
    public ResponseEntity<?> listVenues(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listVenues(companyID,timeout));
    }

    @GetMapping("/venues/{venueId}")
    public ResponseEntity<?> venue(@PathVariable long venueId, @RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.venueById(venueId,timeout));
    }

    @GetMapping("/products")
    public ResponseEntity<?> listProducts(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listProducts(companyID,timeout));
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<?> product(@PathVariable long productId, @RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.product(productId,timeout));
    }

    @GetMapping("/stadiums")
    public ResponseEntity<?> stadiums(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listVenues(companyID,timeout));
    }

    @GetMapping("/stadiums/{stadiumId}")
    public ResponseEntity<?> stadiums(@PathVariable long stadiumId, @RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.venueById(stadiumId,timeout));
    }

    @GetMapping("/categories")
    public ResponseEntity<?> categories(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listsCategories(companyID,timeout));
    }

    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<?> categories(@RequestParam(value = "company-id") String companyID, @PathVariable String categoryId, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.listsCategoriesById(companyID, categoryId,timeout));
    }

    @GetMapping("/ticket")
    public ResponseEntity<?> tickets(@RequestParam(value = "company-id") String companyID, @RequestParam(value = "productId") String productId, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.availableTikets(productId,timeout));
    }

    @PostMapping("/orders")
    public ResponseEntity<?> orderBooking(@RequestBody DefaultRecord.OrderBooking orderBookingRequest, @RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.orderBooking(orderBookingRequest,timeout));
    }

    @DeleteMapping("/orders/cancel")
    public ResponseEntity<?> orderBookingCancel(@RequestBody DefaultRecord.CancelBookingRequest cancelBookingRequest, @RequestParam(value = "company-id") String companyID, @RequestParam(value = "timeout") String timeout) throws Exception {
        victoryLiveService.setCompanyId(companyID);

        return ResponseEntity.ok().body(victoryLiveService.orderBookingCancel(cancelBookingRequest,timeout));
    }

}
