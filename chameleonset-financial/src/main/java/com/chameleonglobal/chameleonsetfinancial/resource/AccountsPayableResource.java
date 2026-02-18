package com.chameleonglobal.chameleonsetfinancial.resource;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.service.AccountsPayableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/financial/v1/accounts-payable")
public class AccountsPayableResource {
    private final AccountsPayableService accountsPayableService;

    public AccountsPayableResource(AccountsPayableService accountsPayableService) {
        this.accountsPayableService = accountsPayableService;
    }

    @Operation(summary = "Search accounts payable by id", description = "Returns a default record AccountsPayable response based on unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "AccountsPayable found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.AccountsPayable.class))),
            @ApiResponse(responseCode = "404", description = "AccountsPayable not found"),
            @ApiResponse(responseCode = "400", description = "Invalid ID supplied")
    })
    @GetMapping("/search/{uuid}")
    public ResponseEntity<?> search(@PathVariable(value = "uuid") UUID uuid) {
        return ResponseEntity.ok().body(accountsPayableService.search(uuid));
    }

    @Operation(summary = "Update accountsPayable", description = "Updates accountsPayable to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.AccountsPayable.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable request input data")
    })
    @PutMapping(value = "/update/{uuid}")
    public ResponseEntity<?> update(@PathVariable UUID uuid,
                                    @RequestBody DefaultRecord.AccountsPayable accountsPayable) throws Exception {
        return ResponseEntity.ok().body(accountsPayableService.update(uuid, accountsPayable));
    }

    @Operation(summary = "Update accountsPayable due date", description = "Updates accountsPayable due date to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable due date updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.AccountsPayable.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable due date request input data")
    })
    @PutMapping(value = "/update/due-date/{uuid}/{dueDate}")
    public ResponseEntity<?> updateDueDate(@PathVariable UUID uuid,
                                           @PathVariable LocalDate dueDate) throws Exception {
        return ResponseEntity.ok().body(accountsPayableService.updateDueDate(uuid, dueDate));
    }

    @Operation(summary = "Register accountsPayable payment", description = "Registers accountsPayable payment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable payment registered successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Payment.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable payment request input data")
    })
    @PostMapping(value = "/register/{uuid}/payment")
    public ResponseEntity<?> registerPayment(@PathVariable UUID uuid,
                                             @RequestBody DefaultRecord.Payment payment) throws Exception {
        return ResponseEntity.ok().body(accountsPayableService.registerPayment(uuid, payment));
    }

    @Operation(summary = "Update accountsPayable payment", description = "Updates accountsPayable payment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable payment updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Payment.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable payment request input data")
    })
    @PutMapping(value = "/register/{uuid}/payment")
    public ResponseEntity<?> updatePayment(@PathVariable UUID uuid,
                                           @RequestBody DefaultRecord.Payment payment) throws Exception {
        return ResponseEntity.ok().body(accountsPayableService.updatePayment(uuid, payment));
    }

    @Operation(summary = "Delete accountsPayable payment", description = "Deletes accountsPayable payment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable payment deleted successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable payment request input data")
    })
    @DeleteMapping(value = "/register/{uuid}/payment/{sequence}")
    public ResponseEntity<?> deletePayment(@PathVariable UUID uuid,
                                           @PathVariable Integer sequence) throws Exception {
        accountsPayableService.deletePayment(uuid, sequence);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Register accountsPayable payment attachment", description = "Registers accountsPayable payment attachment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable payment attachment registered successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Attach.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable payment attachment request input data")
    })
    @PostMapping(value = "/register/{uuid}/payment/{sequence}/attach")
    public ResponseEntity<?> registerPaymentAttach(@PathVariable UUID uuid,
                                                   @PathVariable Integer sequence,
                                                   @RequestPart(value = "fileToUpload") MultipartFile fileToUpload) throws Exception {
        return ResponseEntity.ok().body(accountsPayableService.registerAttach(uuid, sequence, fileToUpload));
    }

    @Operation(summary = "Delete accountsPayable payment attachment", description = "Deletes accountsPayable payment attachment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable payment attachment deleted successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable payment attachment request input data")
    })
    @DeleteMapping(value = "/register/{uuid}/payment/{sequence}/attach/{attachsequence}")
    public ResponseEntity<?> deletePaymentAttach(@PathVariable UUID uuid,
                                                 @PathVariable Integer sequence,
                                                 @PathVariable Integer attachsequence) throws Exception {
        accountsPayableService.deleteAttach(uuid, sequence, attachsequence);
        return ResponseEntity.noContent().build();
    }
}
