package com.chameleonglobal.chameleonsetintoneclicket.domain.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Setter
@Getter
@Builder
public class OneclickOrderBookingRequest {
    private String version_id;
    private String qty;
    private List<Ticket> tickets;

    public static OneclickOrderBookingRequestBuilder oneclickOrderBookingRequest() {
        return OneclickOrderBookingRequest.builder();
    }

    public String getQueryParam() {

        String queryParam =
                "insOrders?insert[order][products][0][version_id]=" + this.version_id +
                "&insert[order][products][0][qty]=" + this.qty +
                        IntStream.range(0, this.tickets.size())
                                .mapToObj(index -> this.tickets.get(index).getQueryParam(index))
                                .collect( Collectors.joining( "" ) ) ;

        return queryParam;
    }
}