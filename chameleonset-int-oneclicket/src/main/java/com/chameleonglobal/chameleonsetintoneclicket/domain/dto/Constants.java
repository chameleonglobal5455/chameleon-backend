package com.chameleonglobal.chameleonsetintoneclicket.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {
    public static final long serialVersionUID = 1L;

    public static final String HUB_ID = "ONECLICKET";

    public enum CONNECTION_PARAMS {
        ENDPOINT("ENDPOINT"),
        API_KEY("API_KEY");
        public final String code;

        CONNECTION_PARAMS(String code) {
            this.code = code;
        }
    }

    public enum TicketStatus  {
        AVAILABLE("Available"),
        UNAVAILABLE("Unavailable");

        private final String value;

        TicketStatus(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return value;
        }
    }

    public enum SportCategory  {
        SOCCER("Soccer"),
        TENNIS("Tennis"),
        RUGBY("Rugby"),
        THEATRE("Theatre"),
        MUSEUMS("Museums"),
        MUSIC("Music"),
        MOTOSPORT("Motorsport"),
        OPERA("Opera");

        private final String value;

        SportCategory(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return value;
        }
    }

    public enum MEDIA_TYPE {
        THUMB("THU"),
        VIDEO("VID"),
        IMAGE("IMG");

        public final String label;

        private MEDIA_TYPE(String label) {
            this.label = label;
        }
    }

}
