package com.chameleonglobal.chameleonsetbooking.resource;

import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.service.BookingService;
import com.chameleonglobal.chameleonsetbooking.service.EmailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/booking/v1")
@Tag(name = "Booking Management", description = "Operations related to booking")
public class BookingResource {
    final BookingService bookingService;
    final EmailService emailService;

    public BookingResource(BookingService bookingService, EmailService emailService) {
        this.bookingService = bookingService;
        this.emailService = emailService;
    }

    @Operation(summary = "make a new booking", description = "Adds a new booking to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Booking created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid booking request input data")
    })
    @PostMapping("/make")
    public ResponseEntity<?> generateBooking(HttpServletRequest request, @RequestBody DefaultRecord.BookingRequest bookingRequest) {
        DefaultRecord.BookingResponse bookingResponse = bookingService.generateBooking(request.getRemoteAddr(), bookingRequest);

        return ResponseEntity.ok(bookingResponse);
    }

    @Operation(summary = "read booking by company id, user id, and booking id", description = "Returns a default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @GetMapping("/read")
    public ResponseEntity<?> readBooking(@RequestParam(value = "company-id") String companyId,
                                         @RequestParam(value = "user-id") String userId,
                                         @RequestParam(value = "booking-id") String bookingID) {
        DefaultRecord.BookingResponse bookingResponse = bookingService.readBooking(UUID.fromString(companyId),
                UUID.fromString(userId), UUID.fromString(bookingID));

        return ResponseEntity.ok(bookingResponse);
    }

    @Operation(summary = "read list of bookings by company id and user id", description = "Returns a list of default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class))),
            @ApiResponse(responseCode = "404", description = "Bookings not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @GetMapping("/my-bookings")
    public ResponseEntity<Page<DefaultRecord.MyBooking>> myBookings(@RequestParam(value = "company-id") String companyId,
                                                                    @RequestParam(value = "user-id") String userId,
                                                                    @RequestParam(defaultValue = "0") @Min(0) int page,
                                                                    @RequestParam(defaultValue = "10") @Max(100) int size) {
        Page<DefaultRecord.MyBooking> myBookings = bookingService.myBookings(UUID.fromString(companyId),
                UUID.fromString(userId), PageRequest.of(page, size));

        return ResponseEntity.ok(myBookings);
    }

    @Operation(summary = "send email booking notification", description = "Adds a request sending an email booking notification")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Email booking notification sent successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))),
            @ApiResponse(responseCode = "400", description = "Invalid email booking request input data")
    })
    @PostMapping("/send-email-confirmation")
    public ResponseEntity<?> sendEmailConfirmation(@RequestBody DefaultRecord.EmailConfirmationBookingRequest emailConfirmationBookingRequest) {
        emailService.sendEmailConfirmation(emailConfirmationBookingRequest);

        return ResponseEntity.ok().build();
    }

    @Operation(summary = "cancel booking by company id,user id, and booking id", description = "Returns a default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking cancelled successfully.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @DeleteMapping("/cancel/{company-id}/{user-id}/{booking-id}")
    public ResponseEntity<?> cancelBooking(@PathVariable(value = "company-id") String companyID,
                                           @PathVariable(value = "user-id") String userId,
                                           @PathVariable(value = "booking-id") String bookingID) {
        DefaultRecord.BookingResponse bookingResponse = bookingService.cancelBooking(UUID.fromString(companyID),
                UUID.fromString(bookingID), UUID.fromString(userId));

        return ResponseEntity.ok(bookingResponse);
    }

    @Operation(summary = "cancel booking by company id,user id, and booking id", description = "Returns a default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking cancelled successfully.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @GetMapping("/search-booking-review")
    public ResponseEntity<?> searchBookingReview(@RequestParam(value = "company-id") String companyID,
                                                 @RequestParam(value = "user-id") String userId) {
        return ResponseEntity.ok(bookingService.searchBookingReview(UUID.fromString(companyID), UUID.fromString(userId)));
    }

    @Operation(summary = "add booking review by company id,user id, and booking id", description = "Returns a default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking review added successfully.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Booking review not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @PostMapping("/add-booking-review")
    public ResponseEntity<?> addBookingReview(@RequestParam(value = "company-id") String companyID,
                                              @RequestParam(value = "user-id") String userId,
                                              @RequestParam(value = "booking-id") String bookingID,
                                              @RequestBody DefaultRecord.Review review) {
        return ResponseEntity.ok(bookingService.addBookingReview(UUID.fromString(companyID),
                UUID.fromString(userId), UUID.fromString(bookingID), review));
    }

    @Operation(summary = "Update homolog booking review by company id,user id, booking id, and review sequence", description = "Returns a default record booking response based on their unique IDs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Homolog booking review updated successfully.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Review.class))),
            @ApiResponse(responseCode = "404", description = "Homolog booking review not found"),
            @ApiResponse(responseCode = "400", description = "Invalid IDs supplied")
    })
    @PutMapping("/homolog-booking-review")
    public ResponseEntity<?> homologBookingReview(@RequestParam(value = "company-id") String companyID,
                                                  @RequestParam(value = "user-id") String userId,
                                                  @RequestParam(value = "booking-id") String bookingID,
                                                  @RequestParam(value = "review-sequence") int reviewSequence,
                                                  @RequestParam(value = "homolog") boolean homolog) {
        return ResponseEntity.ok(bookingService.homologBookingReview(UUID.fromString(companyID),
                UUID.fromString(userId), UUID.fromString(bookingID), reviewSequence, homolog));
    }
}
