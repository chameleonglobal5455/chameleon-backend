package com.chameleonglobal.chameleonsetfinancial.resource;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.Constants;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.service.AccountsReceivableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigInteger;
import java.util.UUID;

@RestController
@RequestMapping("/financial/v1/accounts-receivable")
public class AccountsReceivableResource {

    private final AccountsReceivableService accountsReceivableService;

    public AccountsReceivableResource(AccountsReceivableService accountsReceivableService) {
        this.accountsReceivableService = accountsReceivableService;
    }

    @Operation(summary = "Search AccountsReceivable by id", description = "Returns a default record AccountsReceivable response based on ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "AccountsReceivable found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.AccountsReceivable.class))),
            @ApiResponse(responseCode = "404", description = "AccountsReceivable not found"),
            @ApiResponse(responseCode = "400", description = "Invalid ID supplied")
    })
    @GetMapping("/search/{uuid}")
    public ResponseEntity<?> search(@PathVariable(value = "uuid") UUID uuid) {
        return ResponseEntity.ok().body(accountsReceivableService.search(uuid));
    }

    @Operation(summary = "Update accountsReceivable", description = "Updates accountsReceivable to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.AccountsReceivable.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable request input data")
    })
    @PutMapping(value = "/update/{uuid}")
    public ResponseEntity<?> update(@PathVariable UUID uuid,
                                    @RequestBody DefaultRecord.AccountsReceivable accountsReceivable) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.update(uuid, accountsReceivable));
    }

    @Operation(summary = "Register accountsReceivable invoice", description = "Registers accountsReceivable invoice to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "AccountsPayable invoice registered successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Invoice.class))),
            @ApiResponse(responseCode = "400", description = "Invalid AccountsPayable invoice request input data")
    })
    @PostMapping(value = "/register/{uuid}/invoice")
    public ResponseEntity<?> createInvoice(@PathVariable UUID uuid,
                                           @RequestBody DefaultRecord.Invoice invoice) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.createInvoice(uuid, invoice));
    }

    @Operation(summary = "Update accountsReceivable invoice", description = "Updates accountsReceivable invoice to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Invoice.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice request input data")
    })
    @PutMapping(value = "/register/{uuid}/invoice/{invoice-uuid}")
    public ResponseEntity<?> updateInvoice(@PathVariable UUID uuid,
                                           @PathVariable("invoice-uuid") UUID invoice_uuid,
                                           @RequestBody DefaultRecord.Invoice invoice) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.updateInvoice(uuid, invoice_uuid, invoice));
    }

    @Operation(summary = "Delete accountsReceivable invoice", description = "Deletes accountsReceivable invoice to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice deleted successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice request input data")
    })
    @DeleteMapping(value = "/register/{uuid}/invoice/{invoice-uuid}")
    public ResponseEntity<?> deleteInvoice(@PathVariable UUID uuid,
                                           @PathVariable("invoice-uuid") UUID invoice_uuid) throws Exception {
        accountsReceivableService.deleteInvoice(uuid, invoice_uuid);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Cancel accountsReceivable", description = "Cancels accountsReceivable to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable cancelled successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable request input data")
    })
    @DeleteMapping(value = "/cancel")
    public ResponseEntity<?> deleteAccountsReceivable(@RequestParam Integer bookingid,
                                                      @RequestParam(required = false) Integer productid ,
                                                      @RequestParam(required = false) Constants.PRODUCT_TYPE productType) throws Exception {
        accountsReceivableService.deleteAccountsReceivable(bookingid, productid, productType);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Register accountsReceivable invoice received", description = "Registers accountsReceivable invoice received to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice received registered successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.InvoiceReceive.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice received request input data")
    })
    @PostMapping(value = "/register/{uuid}/invoice/{invoice-uuid}/receive")
    public ResponseEntity<?> registerReceive(@PathVariable UUID uuid,
                                             @PathVariable("invoice-uuid") UUID invoice_uuid,
                                             @RequestBody DefaultRecord.InvoiceReceive invoiceReceive) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.registerInvoiceReceive(uuid, invoice_uuid, invoiceReceive));
    }

    @Operation(summary = "Update accountsReceivable invoice received", description = "Updates accountsReceivable invoice received to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice received updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.InvoiceReceive.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice received request input data")
    })
    @PutMapping(value = "/register/{uuid}/invoice/{invoice-uuid}/receive")
    public ResponseEntity<?> updateReceive(@PathVariable UUID uuid,
                                           @PathVariable("invoice-uuid") UUID invoice_uuid,
                                           @RequestBody DefaultRecord.InvoiceReceive invoiceReceive) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.updateInvoiceReceive(uuid, invoice_uuid, invoiceReceive));
    }

    @Operation(summary = "Delete accountsReceivable invoice received", description = "Deletes accountsReceivable invoice received to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice received deleted successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice received request input data")
    })
    @DeleteMapping(value = "/register/{uuid}/invoice/{invoice-uuid}/receive/{sequence}")
    public ResponseEntity<?> deleteReceive(@PathVariable UUID uuid,
                                           @PathVariable("invoice-uuid") UUID invoice_uuid,
                                           @PathVariable Integer sequence) throws Exception {
        accountsReceivableService.deleteInvoiceReceive(uuid, invoice_uuid, sequence);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Register accountsReceivable invoice received attachment", description = "Registers accountsReceivable invoice received attachment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice received attachment registered successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Attach.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice received attachment request input data")
    })
    @PostMapping(value = "/register/{uuid}/invoice/{invoice-uuid}/receive/{sequence}/attach")
    public ResponseEntity<?> registerReceiveAttach(@PathVariable UUID uuid,
                                                   @PathVariable("invoice-uuid") UUID invoice_uuid,
                                                   @PathVariable Integer sequence,
                                                   @RequestPart(value = "fileToUpload") MultipartFile fileToUpload) throws Exception {
        return ResponseEntity.ok().body(accountsReceivableService.registerInvoiceReceiveAttach(uuid, invoice_uuid, sequence, fileToUpload));
    }

    @Operation(summary = "Delete accountsReceivable invoice received attachment", description = "Deletes accountsReceivable invoice received attachment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "accountsReceivable invoice received attachment deleted successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid accountsReceivable invoice received attachment request input data")
    })
    @DeleteMapping(value = "/register/{uuid}/invoice/{invoice-uuid}/receive/{sequence}/attach/{attachsequence}")
    public ResponseEntity<?> deleteReceiveAttach(@PathVariable UUID uuid,
                                                 @PathVariable("invoice-uuid") UUID invoice_uuid,
                                                 @PathVariable Integer sequence,
                                                 @PathVariable Integer attachsequence) throws Exception {
        accountsReceivableService.deleteInvoiceReceiveAttach(uuid, invoice_uuid, sequence, attachsequence);
        return ResponseEntity.noContent().build();
    }

}
