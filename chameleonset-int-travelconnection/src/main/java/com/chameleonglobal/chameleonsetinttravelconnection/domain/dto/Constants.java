package com.chameleonglobal.chameleonsetinttravelconnection.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {
    public static final long serialVersionUID = 1L;

    public static final String HUB_ID = "TRAVELCONNECTION";

    public enum CONNECTION_PARAMS {
        ENDPOINT("ENDPOINT"),
        USERNAME("USERNAME"),
        PASSWORD("PASSWORD");

        public final String code;

        CONNECTION_PARAMS(String code) {
            this.code = code;
        }
    }



}
