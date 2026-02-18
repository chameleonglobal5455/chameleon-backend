package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import com.redis.om.spring.annotations.Searchable;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@Data
@Document("airport")
@RedisHash(value = "airport")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Airport {
    @Id
    @Indexed
    private String id;

    @Searchable
    private String nameEn;

    @Searchable
    private String nameEs;

    @Searchable
    private String nameFr;

    @Searchable
    private String nameIt;

    @Searchable
    private String namePt;

    @Searchable
    private String iata;

    @Indexed
    private String city;

    private Integer order;

    @Indexed
    private Address address;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class Address implements Serializable {
        @Indexed
        private String address1;

        private String address2;

        private String postalCode;

        private String latitude;

        private String longitude;

        @Indexed
        private City city;

        @java.beans.ConstructorProperties({"city"})
        public Address(final City city) {
            this.city = city;
        }
    }


}
