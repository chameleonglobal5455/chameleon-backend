package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TicketCategory implements Serializable {
    private UUID id;

    private String productType;

    private String nameEn;

    private String nameEs;

    private String nameFr;

    private String nameIt;

    private String namePt;

    private String descriptionEn;

    private String descriptionEs;

    private String descriptionFr;

    private String descriptionIt;

    private String descriptionPt;
}
