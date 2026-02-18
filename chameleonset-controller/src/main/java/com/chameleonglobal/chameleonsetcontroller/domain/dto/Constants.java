package com.chameleonglobal.chameleonsetcontroller.domain.dto;

public class Constants {

    public enum USER_ROLE {
        USER("USER"),
        ADMIN("ADMIN");

        public final String code;

        USER_ROLE(String code) {
            this.code = code;
        }
    }

    public enum MESSAGE_TYPES {
        INFO("INFORMATION"),
        WARNING("WARNING"),
        ERROR("ERROR");

        public final String code;

        private MESSAGE_TYPES(String code) {
            this.code = code;
        }
    }

    public enum SUPPLIER_HUB_ID {
        TWILIO("TWILIO"),
        NUMVERIFY("NUMVERIFY");

        public final String code;

        SUPPLIER_HUB_ID(String code) {
            this.code = code;
        }
    }

    public enum LANGUAGES_CODE {
        EN("en", "en_US", "English"),
        ES("es", "es_ES", "Spanish"),
        FR("fr", "fr_FR", "French"),
        IT("it", "it_IT", "Italian"),
        PT("pt", "pt_BR", "Portuguese (Brazil)"),
        AR("ar", "ar", "Arabic"),
        IW("iw", "iw", "Hebrew"),
        ZH("zh", "zh", "Chinese"),
        DE("de", "de", "German"),
        KO("ko", "ko", "Korean"),
        MULTI("ml", "mt_LG", "Multi Language");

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

    public enum PAYMENT_TYPE {
        CREDIT_CARD("CREDIT_CARD", "CRE"),
        INVOICED("INVOICED", "INV");

        public final String code;
        public final String onDB;

        PAYMENT_TYPE(String code, String onDB) {
            this.code = code;
            this.onDB = onDB;
        }
    }

    public enum COMPANY_TYPE {
        B2B,
        B2C;
    }

    public enum LOGO_TYPE {
        HEADER,
        FOOTER;
    }
}
