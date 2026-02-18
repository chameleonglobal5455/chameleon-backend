package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import com.redis.om.spring.annotations.Searchable;
import lombok.*;
import org.hibernate.annotations.Index;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Document("event")
@RedisHash(value = "event")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Event implements Serializable {
    @Id
    @Indexed
    private String id;

    @Searchable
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

    private String notesEn;

    private String notesEs;

    private String notesFr;

    private String notesIt;

    private String notesPt;

    private String timeZone;

    @Indexed
    private LocalDateTime dateTime;

    @Indexed
    private String date;

    @Indexed
    private Instant utc;

    @Indexed
    private Company company;

    @Indexed
    private Integrator integrator;

    @Indexed
    private Competition competition;

    @Indexed
    private Sport sport;

    @Indexed
    private Team home;

    @Indexed
    private Team away;

    @Indexed
    private Venue venue;

    @Indexed
    private String city;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class Venue implements Serializable {
        @Indexed
        private String venueId;
        private String nameEn;
        private String nameEs;
        private String nameFr;
        private String nameIt;
        private String namePT;
        private Double latitude;
        private Double longitude;
        private String address1;
        private String address2;
        @Indexed
        private City city;
        private List<Image> images;
        @Indexed
        private IntegratorVenue integrator;

        @java.beans.ConstructorProperties({"city"})
        public Venue(final City city) {
            this.city = city;
        }
    }

    private List<Airport> airportDeparture;

    private List<Airport> airport;

    private int minOrder;

    private int maxOrder;

    @Indexed
    private boolean principalEvent;

    @Indexed
    private boolean sportTicket;

    private Money money;

    private List<Image> images;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class Image implements Serializable {
        private String type;

        private String path;
    }
}