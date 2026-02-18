package com.chameleonglobal.chameleonsetfinancial.resource;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.Constants;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.service.FinancialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/financial/v1")
public class FinancialResource {
    private final FinancialService financialService;

    public FinancialResource(FinancialService financialService) {
        this.financialService = financialService;
    }

    @Operation(summary = "Create FinancialRequest", description = "Creates FinancialRequest to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "FinancialRequest created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Financial.class))),
            @ApiResponse(responseCode = "400", description = "Invalid Financial request input data")
    })
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody DefaultRecord.FinancialRequest financialRequest) {
        return ResponseEntity.ok().body(financialService.create(financialRequest));
    }

    @Operation(summary = "Create Financial record", description = "Creates Financial record to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Financial record created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Financial.class))),
            @ApiResponse(responseCode = "400", description = "Invalid Financial record request input data")
    })
    @PostMapping("/financialRecord")
    public ResponseEntity<?> financialRecord(@RequestBody DefaultRecord.FinancialRequest financialRequest) {
        return ResponseEntity.ok().body(financialService.createFinancialRecord(financialRequest));
    }

    @Operation(summary = "Read Accounts payable report", description = "Returns a list of default record Accounts payable response based on params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Accounts payable reports found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class))),
            @ApiResponse(responseCode = "404", description = "Accounts payable reports not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/report/accounts-payable")
    public ResponseEntity<Page<DefaultRecord.AccountsPayableSimple>> reportAccountsPayable(@RequestParam(value = "booking-ref") String bookingRef,
                                                                                           @RequestParam(value = "payment-type") Constants.FINANCIAL_TO_TYPE paymentType,
                                                                                           @RequestParam(value = "payment-status") Constants.PAYMENT_STATUS paymentStatus,
                                                                                           @RequestParam(value = "create-start", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createStart,
                                                                                           @RequestParam(value = "create-end", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createEnd,
                                                                                           @RequestParam(value = "due-start", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueStart,
                                                                                           @RequestParam(value = "due-end", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueEnd,
                                                                                           @RequestParam(defaultValue = "0") @Min(0) int page,
                                                                                           @RequestParam(defaultValue = "10") @Max(100) int size) {
        Page<DefaultRecord.AccountsPayableSimple> accountsPayableSimples = financialService.reportAccountsPayable(
                bookingRef, paymentType, paymentStatus, createStart, createEnd, dueStart, dueEnd, PageRequest.of(page, size));

        return ResponseEntity.ok().body(accountsPayableSimples);
    }

    @Operation(summary = "Read Accounts receivable report", description = "Returns a list of default record Accounts receivable response based on params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Accounts receivable reports found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class))),
            @ApiResponse(responseCode = "404", description = "Accounts receivable reports not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/report/accounts-receivable")
    public ResponseEntity<Page<DefaultRecord.AccountsReceivableSimple>> reportAccountsReceivable(@RequestParam(value = "booking-ref") String bookingRef,
                                                                                                 @RequestParam(value = "receive-type") Constants.FINANCIAL_TO_TYPE receiveType,
                                                                                                 @RequestParam(value = "receive-status") Constants.RECEIVE_STATUS receiveStatus,
                                                                                                 @RequestParam(value = "create-start", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createStart,
                                                                                                 @RequestParam(value = "create-end", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createEnd,
                                                                                                 @RequestParam(value = "due-start", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueStart,
                                                                                                 @RequestParam(value = "due-end", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueEnd,
                                                                                                 @RequestParam(defaultValue = "0") @Min(0) int page,
                                                                                                 @RequestParam(defaultValue = "10") @Max(100) int size) {
        Page<DefaultRecord.AccountsReceivableSimple> accountsReceivableSimples = financialService.reportAccountsReceivable(
                bookingRef, receiveType, receiveStatus, createStart, createEnd, dueStart, dueEnd, PageRequest.of(page, size));

        return ResponseEntity.ok().body(accountsReceivableSimples);
    }
}
