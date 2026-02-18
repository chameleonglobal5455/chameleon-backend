package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Delivery implements Serializable {
    private UUID id;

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

    private Money money;

    private boolean requiresDelivery;
}
