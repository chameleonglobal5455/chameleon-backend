package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import org.springframework.data.annotation.Id;
import lombok.*;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@Data
@Document("competition")
@RedisHash(value = "competition")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Competition implements Serializable {
    @Id
    @Indexed
    private String id;

    @Indexed
    private String companyId;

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

    private String logoPath;

    @java.beans.ConstructorProperties({"id"})
    public Competition(final String id) {
        this.id = id;
    }

}
