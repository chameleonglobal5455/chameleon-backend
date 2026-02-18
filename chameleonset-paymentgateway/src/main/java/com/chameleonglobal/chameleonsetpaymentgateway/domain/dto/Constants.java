package com.chameleonglobal.chameleonsetpaymentgateway.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {

    public enum PAYMENT_GATEWAY {
        STRIPE("STRIPE"),
        BRAINTREE("BRAINTREE");

        public final String code;

        PAYMENT_GATEWAY(String code) {
            this.code = code;
        }
    }

    public enum PAYMENT_GATEWAY_STATUS {
        UNAUTHORIZED("UNAUTHORIZED"),
        AUTHORIZED("AUTHORIZED"),
        CHARGED("CHARGED"),
        CANCELLED("CANCELLED");

        public final String code;

        PAYMENT_GATEWAY_STATUS(String code) {
            this.code = code;
        }
    }

}
