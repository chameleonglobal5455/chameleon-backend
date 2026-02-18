package com.chameleonglobal.chameleonsetintoneclicket.domain.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Ticket {

    private String first_name;
    private String last_name;
    private String birth_date;
    private String nationality_iso;
    private String nationality;
    private String address;
    private String fan_card_first;
    private String fan_card_second;

    public static TicketBuilder ticket() {
        return Ticket.builder();
    }


    public String getQueryParam(int index) {


        String ticketQueryPrefix = "&insert[order][products][0][tickets]["+ index +"]";
        String queryParam =
                        ticketQueryPrefix + "[first_name]=" + this.first_name +
                        ticketQueryPrefix + "[last_name]=" + this.last_name +
                        ticketQueryPrefix + "[birth_date]=" + this.birth_date +
                        ticketQueryPrefix + "[nationality_iso]=" + this.nationality_iso +
                        ticketQueryPrefix + "[nationality]=" + this.nationality +
                        ticketQueryPrefix + "[address]=" + this.address +
                        ticketQueryPrefix + "[fan_card_first]=" + this.fan_card_first +
                        ticketQueryPrefix + "[fan_card_second]=" + this.fan_card_second ;

        return queryParam;
    }

}
