package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "venue_ven")
@AllArgsConstructor
@NoArgsConstructor
public class VenueVen {
    @Id
    @Column(name = "ven_id", nullable = false)
    private UUID id;

    @Size(max = 300)
    @NotNull
    @Column(name = "ven_name_en", nullable = false, length = 300)
    private String venNameEn;

    @Size(max = 300)
    @Column(name = "ven_name_es", length = 300)
    private String venNameEs;

    @Size(max = 300)
    @Column(name = "ven_name_fr", length = 300)
    private String venNameFr;

    @Size(max = 300)
    @Column(name = "ven_name_it", length = 300)
    private String venNameIt;

    @Size(max = 300)
    @Column(name = "ven_name_pt", length = 300)
    private String venNamePt;

    @NotNull
    @Column(name = "ven_description_en", nullable = false, length = Integer.MAX_VALUE)
    private String venDescriptionEn;

    @Column(name = "ven_description_es", length = Integer.MAX_VALUE)
    private String venDescriptionEs;

    @Column(name = "ven_description_fr", length = Integer.MAX_VALUE)
    private String venDescriptionFr;

    @Column(name = "ven_description_it", length = Integer.MAX_VALUE)
    private String venDescriptionIt;

    @Column(name = "ven_description_pt", length = Integer.MAX_VALUE)
    private String venDescriptionPt;

    @NotNull
    @Column(name = "ven_capacity", nullable = false)
    private Integer venCapacity;

    @Size(max = 200)
    @NotNull
    @Column(name = "ven_address1", nullable = false, length = 200)
    private String venAddress1;

    @Size(max = 200)
    @Column(name = "ven_address2", length = 200)
    private String venAddress2;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ven_city", nullable = false)
    private CityCit venCity;

    @Size(max = 50)
    @NotNull
    @Column(name = "ven_postalcode", nullable = false, length = 50)
    private String venPostalcode;

    @NotNull
    @Column(name = "ven_latitude", nullable = false)
    private Double venLatitude;

    @NotNull
    @Column(name = "ven_longitude", nullable = false)
    private Double venLongitude;

    @NotNull
    @Column(name = "ven_create", nullable = false)
    private Instant venCreate;

    @Column(name = "ven_updated")
    private Instant venUpdated;

    @OneToMany(mappedBy = "eveVenue")
    private Set<EventEve> eventEves = new LinkedHashSet<>();

    @OneToMany(mappedBy = "sveVenue")
    private Set<SuppliervenueSve> suppliervenueSves = new LinkedHashSet<>();

    @OneToMany(mappedBy = "svmVenue")
    private Set<SuppliervenuemapSvm> suppliervenuemapSvms = new LinkedHashSet<>();

    @OneToMany(mappedBy = "vemVenue")
    private Set<VenuemediaVem> venuemediaVems = new LinkedHashSet<>();

    @java.beans.ConstructorProperties({"id"})
    public VenueVen(final UUID id) {
        this.id = id;
    }

    @java.beans.ConstructorProperties({"id", "venNameEn"})
    public VenueVen(final UUID id, final String venNameEn, final String venDescriptionEn,
                    final Integer venCapacity, final String venAddress1, final CityCit venCity,
                    final String venPostalcode, final Double venLatitude, Double venLongitude, final Instant venCreate) {
        this.id = id;
        this.venNameEn = venNameEn;
        this.venDescriptionEn = venDescriptionEn;
        this.venCapacity = venCapacity;
        this.venAddress1 = venAddress1;
        this.venCity = venCity;
        this.venPostalcode = venPostalcode;
        this.venLatitude = venLatitude;
        this.venLongitude = venLongitude;
        this.venCreate = venCreate;
    }

}