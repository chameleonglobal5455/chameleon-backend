package com.chameleonglobal.chameleonsetpaymentgateway.resource;

import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetpaymentgateway.service.PaymentGatewayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment-gateway/v1")
public class PaymentGatewayResource {

    final PaymentGatewayService paymentGatewayService;

    public PaymentGatewayResource(PaymentGatewayService paymentGatewayService) {
        this.paymentGatewayService = paymentGatewayService;
    }

    @Operation(summary = "Authorize payment", description = "Authorize payment to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Payment authorized successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.PaymentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid payment request input data")
    })
    @PostMapping("/authorize")
    public ResponseEntity<?> authorize(@RequestBody DefaultRecord.Payment payment) throws Exception {
        return ResponseEntity.ok().body(paymentGatewayService.authorize(payment));
    }

    @Operation(summary = "Charge and refund payment", description = "Charge and refund to the user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Charged and refunded payment successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.ChargeAndRefundResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid Charge and refund payment request input data")
    })
    @PostMapping("/charge")
    public ResponseEntity<?> charge(@RequestBody DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        return ResponseEntity.ok().body(paymentGatewayService.charge(chargeAndRefundRequest));
    }

    @Operation(summary = "Refund payment", description = "Refunds payment to the user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Refunded payment successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.ChargeAndRefundResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid refund payment request input data")
    })
    @PostMapping("/refund")
    public ResponseEntity<?> refund(@RequestBody DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        return ResponseEntity.ok().body(paymentGatewayService.refund(chargeAndRefundRequest));
    }



}
