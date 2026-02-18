package com.chameleonglobal.chameleonsetbooking.domain.dto;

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

    public enum BOOKING_STATUS {
        PENDING("PENDING", "PE"),
        CONFIRMED("CONFIRMED", "CO"),
        PARTIAL_CANCELLED("PARTIAL_CANCELLED", "PC"),
        CANCELLED("CANCELLED", "CA"),
        ERROR("ERROR", "ER");

        public final String code;
        public final String codeToSave;

        BOOKING_STATUS(String code, String codeToSave) {
            this.code = code;
            this.codeToSave = codeToSave;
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

    public enum PAID_STATUS {
        PAID("PAID", "PAI"),
        NOT_PAID("NOT_PAID", "NPA");

        public final String code;
        public final String toSaveCode;

        PAID_STATUS(String code, String toSaveCode) {
            this.code = code;
            this.toSaveCode = toSaveCode;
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

    public enum LOCATION_TYPE {
        AIRPORT("AIRPORT", "1", "AIR"),
        CITY("CITY", "3", "CIT");

        public final String name;
        public final String code;
        public final String toSave;

        private LOCATION_TYPE(String name, String code, String toSave) {
            this.name = name;
            this.code = code;
            this.toSave = toSave;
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

    public enum LOG_TYPE {
        WARNING("WAR"),
        INFO("INF"),
        ERROR("ERR");

        public final String code;

        private LOG_TYPE(String code) {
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

    public enum PAYMENT_STATUS {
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

    public enum RECEIVE_STATUS {
        RECEIVED("REC"),
        PARTIAL_RECEIVED("PRE"),
        NOT_RECEIVED("NRE");

        public final String code;

        private RECEIVE_STATUS(String code) {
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

    public enum PAYMENT_TO_TYPE {
        SUPPLIER("SUP"),
        COMMISSION("COM");

        public final String code;

        private PAYMENT_TO_TYPE(String code) {
            this.code = code;
        }
    }

    public enum DELIVERY_METHOD {
        TM_MOBILE("TM_mobile", UUID.fromString("ed401783-d3c9-4b43-bbad-5b7dd668873d"),1),
        PHYSICAL("Physical", UUID.fromString("bd4174f7-83fe-4993-83b2-6f16790ba8b8"),2),
        FLASH_SEATS("Flash_seats", UUID.fromString("0f07241d-6dd5-4b9a-ab57-54194cd1bd35"),3),
        ETICKET("Eticket", UUID.fromString("94a4338c-1b50-46f9-8e93-08e74b8cb504"),4),
        AXS("AXS", UUID.fromString("ba6e6c93-28fc-4c1b-93e3-4ad513ac2adc"),5);

        public final String label;
        public final UUID uuid;
        public final int code;

        private DELIVERY_METHOD(String label, UUID uuid, int code) {
            this.label = label;
            this.uuid = uuid;
            this.code = code;
        }
    }

    public enum INTEGRATION_SUPPLIER {
        HOTELBEDS_SUPPLIER_HUB_ID("HOTELBEDS", "7", "HotelBeds"),
        HOTELBEDSAPI_SUPPLIER_HUB_ID("HOTELBEDSAPI", "8", "HotelBeds"),
        RESTEL_SUPPLIER_HUB_ID("RESTEL", "21", "Restel"),
        KALUAH_OF_HOTELS_SUPPLIER_HUB_ID("KALUAH", "6", "Kaluah"),
        BOOKOHOTEL_SUPPLIER_HUB_ID("BOOKOHOTEL", "22", "BookHotel"),
        DESTINATIONITALIA_SUPPLIER_HUB_ID("DESTINATIONITALIA", "23", "Destination Italia"),
        IXPIRA_SUPPLIER_HUB_ID("IXPIRA", "40", "Ixpira"),
        ACTIONTRAVEL_SUPPLIER_HUB_ID("ACTIONTRAVEL", "68", "Action Travel"),
        ACTIONTRAVELTOURS_SUPPLIER_HUB_ID("ACTIONTRAVELTOURS", "69", "Action Traveltours"),
        LCI_SUPPLIER_HUB_ID("LCI", "74", "LCI"),
        GOWAII_SUPPLIER_HUB_ID("GOWAII", "24", "Gowaii"),
        W2M_SUPPLIER_HUB_ID("W2M", "25", "W2M"),
        LOTS_OF_HOTELS_SUPPLIER_HUB_ID("LOTSOFHOTEL", "5", "LotsOfHotel"),
        TOURICO_SUPPLIER_HUB_ID("TOURICO", "10", "Tourico"),
        JACTRAVEL_SUPPLIER_HUB_ID("JACTRAVEL", "26", "JacTravel"),
        DARINA_SUPPLIER_HUB_ID("DARINA", "17", "Darina"),
        TORTRAVEL_SUPPLIER_HUB_ID("TORTRAVEL", "29", "TorTravel"),
        HOTELDO_SUPPLIER_HUB_ID("HOTELDO", "30", "HotelDo"),
        QUALITY_SUPPLIER_HUB_ID("QUALITY", "33", "Quality"),
        AEXECUTIVE_SUPPLIER_HUB_ID("AEXECUTIVE", "34", "American Executive"),
        HOTELS_PRO_SUPPLIER_HUB_ID("HOTELSPRO", "3", "HotelPro"),
        TEKTRAVELER_SUPPLIER_HUB_ID("TEKTRAVELER", "38", "TekTraveler"),
        GP_SUPPLIER_HUB_ID("GP", "41", "GP"),
        ITERPEC_SUPPLIER_HUB_ID("ITERPEC/EXPEDIA", "42", "Iterpec / Expedia"),
        MISTERROOM_SUPPLIER_HUB_ID("MISTERROOM", "47", "MisterRoom"),
        ALLIEDTPRO_SUPPLIER_HUB_ID("ALLIEDTPRO", "50", "Alliedtpro"),
        GETAROOM_SUPPLIER_HUB_ID("GETAROOM", "49", "Getaroom"),
        DWT_SUPPLIER_HUB_ID("DWT", "75", "DWT");

        public final String hubID;
        public final String hubID2;
        public final String displayName;

        private INTEGRATION_SUPPLIER(String hubID, String hubID2, String displayName) {
            this.hubID = hubID;
            this.hubID2 = hubID2;
            this.displayName = displayName;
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
