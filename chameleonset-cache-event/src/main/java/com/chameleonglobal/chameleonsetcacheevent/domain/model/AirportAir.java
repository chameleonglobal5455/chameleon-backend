package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "airport_air")
public class AirportAir {
    @Id
    @Column(name = "air_id", nullable = false)
    private UUID id;

    @Size(max = 300)
    @NotNull
    @Column(name = "air_name_en", nullable = false, length = 300)
    private String airNameEn;

    @Size(max = 300)
    @Column(name = "air_name_es", length = 300)
    private String airNameEs;

    @Size(max = 300)
    @Column(name = "air_name_fr", length = 300)
    private String airNameFr;

    @Size(max = 300)
    @Column(name = "air_name_it", length = 300)
    private String airNameIt;

    @Size(max = 300)
    @Column(name = "air_name_pt", length = 300)
    private String airNamePt;

    @Size(max = 5)
    @NotNull
    @Column(name = "ait_iatacode", nullable = false, length = 5)
    private String aitIatacode;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ait_city", nullable = false)
    private CityCit aitCity;

    @Size(max = 200)
    @NotNull
    @Column(name = "air_address1", nullable = false, length = 200)
    private String airAddress1;

    @Size(max = 200)
    @Column(name = "air_address2", length = 200)
    private String airAddress2;

    @Size(max = 50)
    @NotNull
    @Column(name = "air_postalcode", nullable = false, length = 50)
    private String airPostalcode;

    @NotNull
    @Column(name = "air_latitude", nullable = false)
    private Double airLatitude;

    @NotNull
    @Column(name = "air_longitude", nullable = false)
    private Double airLongitude;

    @NotNull
    @Column(name = "air_enabled", nullable = false)
    private Boolean airEnabled = false;

    @NotNull
    @Column(name = "air_order", nullable = false)
    private Integer airOrder;

    @OneToMany(mappedBy = "eveAirport")
    private Set<EventEve> eventEves = new LinkedHashSet<>();

}