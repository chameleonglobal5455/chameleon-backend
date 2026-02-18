package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@Data
@Document("city")
@RedisHash(value = "city")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class City implements Serializable {
    @Id
    @Indexed
    private String id;
    @Indexed
    private String companyId;
    @Indexed
    private String nameEn;
    @Indexed
    private String nameEs;
    @Indexed
    private String nameFr;
    @Indexed
    private String nameIt;
    @Indexed
    private String namePt;
    private String provinceEn;
    private String provinceEs;
    private String provinceFr;
    private String provinceIt;
    private String provincePt;
    private Double longitude;
    private Double latitude;
    private Country country;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class Country {
        private String iso;
        private String nameEn;
        private String nameEs;
        private String nameFr;
        private String nameIt;
        private String namePt;
    }

    @java.beans.ConstructorProperties({"id"})
    public City(final String id) {
        this.id = id;
    }
}
