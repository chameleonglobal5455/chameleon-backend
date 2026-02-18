package com.chameleonglobal.chameleonintdowntown.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {

    public static final String HUB_ID = "DOWNTOWNTRAVEL";

    public enum CONNECTION_PARAMS {
        URL_TOKEN("URL_TOKEN"),
        CLIENT_ID("CLIENT_ID"),
        GRANT_TYPE("GRANT_TYPE"),
        USERNAME("USERNAME"),
        PASSWORD("PASSWORD"),
        URL("URL"),
        CLIENT_SECRET("CLIENT_SECRET");
        public final String code;

        CONNECTION_PARAMS(String code) {
            this.code = code;
        }
    }
    public enum INTEGRATOR {
        TRAVEL_CONNECTION("TRAVELCONNECTION"),
        ONE_CLICKET("ONECLICKET"),
        CHAMELEONSET("CHAMELEONSET"),
        DOWNTOWNTRAVEL("DOWNTOWNTRAVEL"),
        CHAMELEONGLOBAL("CHAMELEONGLOBAL"),
        STAYDIUM("STAYDIUM");

        public final String code;

        INTEGRATOR(String code) {
            this.code = code;
        }
    }

}