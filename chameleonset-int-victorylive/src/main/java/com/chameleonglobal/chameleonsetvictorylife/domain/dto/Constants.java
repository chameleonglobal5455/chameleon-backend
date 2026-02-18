package com.chameleonglobal.chameleonsetvictorylife.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {
    public static final long serialVersionUID = 1L;

    public static final String HUB_ID = "VICTORYLIVE";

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

    public enum CONNECTION_PARAMS {
        URL("URL"),
        KEY("KEY"),
        SELLER_ID("SELLER_ID"),
        TYPE_SELL("TYPE_SELL"),
        XTOKEN("X-TOKEN");
        public final String code;

        CONNECTION_PARAMS(String code) {
            this.code = code;
        }
    }

    public enum TicketStatus {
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

    public enum SportCategory {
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

    public enum DELIVERY_METHOD {
        TM_MOBILE("TM_mobile",1),
        PHYSICAL("Physical", 2),
        FLASH_SEATS("Flash_seats", 3),
        ETICKET("Eticket", 4),
        AXS("AXS", 5);
        public final String label;
        public final int value;

        private DELIVERY_METHOD(String label, int value) {
            this.label = label;
            this.value = value;
        }
    }

    public enum OrderStatus {
        /** The order is pending for acceptance or rejection. */
        PENDING,

        /** The order has been placed, but is awaiting fraud review or other due diligence before being sent to the owner of the inventory. */
        OPEN,

        /** The Seller has rejected the order and substitutions are being sought. */
        PENDING_SUBSTITUTION,

        /** A consignment purchase order that has not yet been accepted. */
        PENDING_CONSIGNMENT,

        /** The order has been accepted. */
        ACCEPTED,

        /** The order has been rejected by the Seller. */
        REJECTED,

        /** The Client has received the tickets. */
        COMPLETED,

        /** The order has been canceled. */
        CANCELED,

        /** The order was canceled without ever having been sent to the owner of the inventory. */
        CANCELED_OPEN,

        /** Only one of the two Core offices has canceled; awaiting the other party. */
        CANCEL_PROPOSED,

        /** The order was canceled after the Seller accepted it. */
        CANCELED_POST_ACCEPTANCE
    }

}
