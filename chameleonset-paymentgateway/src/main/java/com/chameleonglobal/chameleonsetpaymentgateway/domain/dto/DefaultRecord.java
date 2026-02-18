package com.chameleonglobal.chameleonsetpaymentgateway.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class DefaultRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public record Payment(@JsonProperty("company-id") String companyId, String reference, Card card) implements Serializable {}

    public record Card(String holder, String number, String expiryMonth, String expiryYear, String cvv,
                       String country, String address, String postalCode, String currency, double amount) implements Serializable {}

    public record Authorization(Constants.PAYMENT_GATEWAY_STATUS status, String id, String authorizationCode, String detailMessage, boolean captured) implements Serializable {}

    public record PaymentResponse(@JsonProperty("company-id") String companyId, String reference, Card card,
                                  Authorization authorization) implements Serializable {}

    public record ChargeAndRefundRequest(@JsonProperty("company-id") String companyId, String authorization) implements Serializable {}
    public record ChargeAndRefundResponse(@JsonProperty("company-id") String companyId, String authorization, Constants.PAYMENT_GATEWAY_STATUS status) implements Serializable {}
}
