package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import java.io.Serializable;
import java.util.UUID;

public class Constants implements Serializable {

    public enum INTEGRATOR {
        TRAVEL_CONNECTION("TRAVELCONNECTION"),
        ONE_CLICKET("ONECLICKET"),
        CHAMELEONSET("CHAMELEONSET"),
        DOWNTOWNTRAVEL("DOWNTOWNTRAVEL"),
        CHAMELEONGLOBAL("CHAMELEONGLOBAL"),
        VICTORYLIVE("VICTORYLIVE"),
        STAYDIUM("STAYDIUM");

        public final String code;

        INTEGRATOR(String code) {
            this.code = code;
        }
    }

    public enum WLPARAMS {
        SEARCHBOX("SEARCHBOX"),
        THEME("THEME"),
        FAQS("FAQS"),
        HELPFUL("HELPFUL"),
        LINKS("LINKS");
        public final String code;

        WLPARAMS(String code) {
            this.code = code;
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

    public enum LANGUAGES_CODE {
        EN("en", "en_US", "English"),
        ES("es", "es_ES", "Spanish"),
        FR("fr", "fr_FR", "French"),
        IT("it", "it_IT", "Italian"),
        PT("pt", "pt_BR", "Portuguese (Brazil)");

        public final String label;
        public final String code;
        public final String name;

        private LANGUAGES_CODE(String label, String code, String name) {
            this.label = label;
            this.code = code;
            this.name = name;
        }
    }

    public enum MARKUP_TYPE {
        PERCENT("P"),
        AMOUNT("A");

        public final String code;

        MARKUP_TYPE(String code) {
            this.code = code;
        }
    }

    public enum CALCULATED_TYPE {
        MARKUP("MARKUP"),
        MARKETPLACE("MARKETPLACE"),
        COMMISSION("COMMISSION"),
        COMMISSION_USER("COMMISSION_USER");

        public final String code;

        CALCULATED_TYPE(String code) {
            this.code = code;
        }
    }

    public enum PRODUCT_TYPE {
        TICKET,
        TOUR,
        HOTEL,
        FLIGHT,
        TRANSFER;
    }

    public enum METHODS_TO_PROCESS {
        COUNTRY("COUNTRY"),
        COMPETITION("COMPETITION"),
        TEAM("TEAM"),
        VENUE("VENUE"),
        PRODUCTS("PRODUCTS"),
        DELIVERY("DELIVERY"),
        TICKET_CATEGORY("TICKET_CATEGORY"),
        LOAD_TO_REDIS("LOAD_TO_REDIS"),
        MARKETPLACE("MARKETPLACE");

        public final String code;

        METHODS_TO_PROCESS(String code) {
            this.code = code;
        }
    }

    public enum CONNECTION_PARAMS_CHAMELEONGLOBAL {
        URL("URL"),
        USERNAME("USERNAME"),
        PASSWORD("PASSWORD");

        public final String code;

        CONNECTION_PARAMS_CHAMELEONGLOBAL(String code) {
            this.code = code;
        }
    }

    public enum DELIVERY_METHOD {
        TM_MOBILE("TM_mobile",UUID.fromString("ed401783-d3c9-4b43-bbad-5b7dd668873d")),
        PHYSICAL("Physical", UUID.fromString("bd4174f7-83fe-4993-83b2-6f16790ba8b8")),
        FLASH_SEATS("Flash_seats", UUID.fromString("0f07241d-6dd5-4b9a-ab57-54194cd1bd35")),
        ETICKET("Eticket", UUID.fromString("94a4338c-1b50-46f9-8e93-08e74b8cb504")),
        AXS("AXS", UUID.fromString("ba6e6c93-28fc-4c1b-93e3-4ad513ac2adc"));

        public final String label;
        public final UUID uuid;

        private DELIVERY_METHOD(String label, UUID uuid) {
            this.label = label;
            this.uuid = uuid;
        }
    }

}
