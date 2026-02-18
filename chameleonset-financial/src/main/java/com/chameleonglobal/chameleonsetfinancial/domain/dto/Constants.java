package com.chameleonglobal.chameleonsetfinancial.domain.dto;

public class Constants {

    public enum MESSAGE_TYPES {
        INFO("INFORMATION"),
        WARNING("WARNING"),
        ERROR("ERROR");

        public final String code;

        private MESSAGE_TYPES(String code) {
            this.code = code;
        }
    }

    public enum ACCOUNT_TYPE {
        INTEGRATION("INT"),
        COMPANY("COM"),
        USER("USR"),
        OFFLINE("OFF");

        public final String code;

        private ACCOUNT_TYPE(String code) {
            this.code = code;
        }
    }

    public enum FINANCIAL_TO_TYPE {
        ALL("ALL"),
        SUPPLIER("SUP"),
        COMMISSION("COM");

        public final String code;

        private FINANCIAL_TO_TYPE(String code) {
            this.code = code;
        }
    }

    public enum PAYMENT_STATUS {
        ALL("ALL"),
        PAID("PAI"),
        UNPAID("UNP"),
        PARTIAL_PAID("PPA"),
        OVERDUE("OVE"),
        CANCELLED("CAN");

        public final String code;

        private PAYMENT_STATUS(String code) {
            this.code = code;
        }
    }

    public enum COMMISSION_TYPE {
        CLIENT("CLIENT"),
        STAFF("STAFF"),
        OPERATOR("OPERATOR"),
        AGENT_ACCOUNT("AGENT_ACCOUNT"),
        AGENT_ACCOUNT_BY_REGION("AGENT_ACCOUNT_BY_REGION"),
        CORE("CORE");

        public final String label;

        private COMMISSION_TYPE(String label) {
            this.label = label;
        }
    }

    public enum LOG_TYPE {
        WARNING("WAR"),
        INFO("INF"),
        ERROR("ERR");

        public final String code;

        private LOG_TYPE(String code) {
            this.code = code;
        }
    }

    public enum PRODUCT_TYPE {
        EVENT("EVENT", "EVE"),
        FLIGHT("FLIGHT", "FLI"),
        TOUR("TOUR", "TOU"),
        TRANSPORT("TRANSPORT", "TRA"),
        HOTEL("HOTEL", "HOT");

        public final String code;
        public final String toSaveCode;

        private PRODUCT_TYPE(String code, String toSaveCode) {
            this.code = code;
            this.toSaveCode = toSaveCode;
        }
    }

    public enum PAYMENT_TYPE {
        CREDIT_CARD("CREDIT_CARD", "CRE"),
        INVOICED("INVOICED", "INV");

        public final String code;
        public final String toSaveCode;

        PAYMENT_TYPE(String code, String toSaveCode) {
            this.code = code;
            this.toSaveCode = toSaveCode;
        }
    }

    public enum PAYMENT_METHOD {
        CASH("CAS", "Cash"),
        INVOICE("INV", "Invoice"),
        WIRE_TRANSFER("WTR", "Wire transfer"),
        CHEQUE("CHE", "Cheque"),
        CREDIT_CARD("CRE", "Credit Card"),
        DEBIT_CARD("DEB", "Debit Card"),
        OTHER_METHOD("OTH", "Other"),
        ACH("ACH", "ACH");

        public final String code;
        public final String label;

        PAYMENT_METHOD(String code, String label) {
            this.code = code;
            this.label = label;
        }
    }

    public enum RECEIVE_STATUS {
        ALL("ALL"),
        RECEIVED("REC"),
        PARTIAL_RECEIVED("PRE"),
        NOT_RECEIVED("NRE");

        public final String code;

        private RECEIVE_STATUS(String code) {
            this.code = code;
        }
    }

    public enum ERROR_MESSAGES {
        BOOKING_NOT_FOUND("BOOKING_NOT_FOUND", "Booking not found.");

        public final String code;
        public final String name;

        private ERROR_MESSAGES(String code, String name) {
            this.code = code;
            this.name = name;
        }
    }

    public enum BOOKING_STATUS {
        PENDING("PENDING", "PE"),
        CONFIRMED("CONFIRMED", "CO"),
        PARTIAL_CANCELLED("PARTIAL_CANCELLED", "PC"),
        CANCELLED("CANCELLED", "CA");

        public final String code;
        public final String codeToSave;

        BOOKING_STATUS(String code, String codeToSave) {
            this.code = code;
            this.codeToSave = codeToSave;
        }
    }

}
