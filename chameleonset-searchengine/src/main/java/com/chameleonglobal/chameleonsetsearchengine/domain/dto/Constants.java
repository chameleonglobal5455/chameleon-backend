package com.chameleonglobal.chameleonsetsearchengine.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {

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

    public enum QUESTIONTYPE {
        PASSENGERQUESTION("PASSENGERQUESTION"),
        DAILYTOURQUESTION("DAILYTOURQUESTION");
        private final String name;

        private QUESTIONTYPE(String name) {
            this.name = name;
        }
    }

    public enum LOCATION_TYPE {
        AIRPORT("AIRPORT", "1"),
        CITY("CITY", "3");

        public final String name;
        public final String code;

        private LOCATION_TYPE(String name, String code) {
            this.name = name;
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
}
