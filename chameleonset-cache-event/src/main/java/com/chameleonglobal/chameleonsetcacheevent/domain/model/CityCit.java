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
@Table(name = "city_cit")
public class CityCit {
    @Id
    @Column(name = "cit_id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cit_country", nullable = false)
    private CountryCtr citCountry;

    @Size(max = 200)
    @NotNull
    @Column(name = "cit_name_en", nullable = false, length = 200)
    private String citNameEn;

    @Size(max = 300)
    @Column(name = "cit_name_es", length = 300)
    private String citNameEs;

    @Size(max = 300)
    @Column(name = "cit_name_fr", length = 300)
    private String citNameFr;

    @Size(max = 300)
    @Column(name = "cit_name_it", length = 300)
    private String citNameIt;

    @Size(max = 300)
    @Column(name = "cit_name_pt", length = 300)
    private String citNamePt;

    @Size(max = 200)
    @NotNull
    @Column(name = "cit_state_provice_en", nullable = false, length = 200)
    private String citStateProviceEn;

    @Size(max = 200)
    @Column(name = "cit_state_provice_es", length = 200)
    private String citStateProviceEs;

    @Size(max = 200)
    @Column(name = "cit_state_provice_fr", length = 200)
    private String citStateProviceFr;

    @Size(max = 200)
    @Column(name = "cit_state_provice_it", length = 200)
    private String citStateProviceIt;

    @Size(max = 200)
    @Column(name = "cit_state_provice_pt", length = 200)
    private String citStateProvicePt;

    @NotNull
    @Column(name = "cit_longitude", nullable = false)
    private Double citLongitude;

    @NotNull
    @Column(name = "cit_latitude", nullable = false)
    private Double citLatitude;

    @OneToMany(mappedBy = "comCity")
    private Set<CompanyCom> companyComs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "venCity")
    private Set<VenueVen> venueVens = new LinkedHashSet<>();

    @OneToMany(mappedBy = "aitCity")
    private Set<com.chameleonglobal.chameleonsetcacheevent.domain.model.AirportAir> airportAirs = new LinkedHashSet<>();

}