package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Ticket implements Serializable {
    private String id;

    private String nameEn;

    private String nameEs;

    private String nameFr;

    private String nameIt;

    private String namePt;

    private int maxPurchaseQuantity;

    private MoneyWithRate money;

    private TicketCategory ticketCategory;

    private List<Delivery> deliveries;

    private List<Image> images;

    private String notes;

    private String sessioName;
}
