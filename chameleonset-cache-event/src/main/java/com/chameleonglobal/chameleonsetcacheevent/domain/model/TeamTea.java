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
@Table(name = "team_tea")
@AllArgsConstructor
@NoArgsConstructor
public class TeamTea {
    @Id
    @Column(name = "tea_id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tea_sport", nullable = false)
    private SportSpo teaSport;

    @Size(max = 500)
    @NotNull
    @Column(name = "tea_logopath", nullable = false, length = 500)
    private String teaLogopath;

    @Size(max = 300)
    @NotNull
    @Column(name = "tea_name", nullable = false, length = 300)
    private String teaName;

    @Column(name = "tea_description_en", length = Integer.MAX_VALUE)
    private String teaDescriptionEn;

    @Column(name = "tea_description_es", length = Integer.MAX_VALUE)
    private String teaDescriptionEs;

    @Column(name = "tea_description_fr", length = Integer.MAX_VALUE)
    private String teaDescriptionFr;

    @Column(name = "tea_description_it", length = Integer.MAX_VALUE)
    private String teaDescriptionIt;

    @Column(name = "tea_description_pt", length = Integer.MAX_VALUE)
    private String teaDescriptionPt;

    @NotNull
    @Column(name = "tea_create", nullable = false)
    private Instant teaCreate;

    @Column(name = "tea_update")
    private Instant teaUpdate;

    @OneToMany(mappedBy = "eveTeam1")
    private Set<EventEve> eventEvesTeam1 = new LinkedHashSet<>();

    @OneToMany(mappedBy = "eveTeam2")
    private Set<EventEve> eventEvesTeam2 = new LinkedHashSet<>();

    @OneToMany(mappedBy = "steTeam")
    private Set<SupplierteamSte> supplierteamStes = new LinkedHashSet<>();

    @OneToMany(mappedBy = "stmTeam")
    private Set<SupplierteammapStm> supplierteammapStms = new LinkedHashSet<>();

    @OneToMany(mappedBy = "temTeam")
    private Set<TeammediaTem> teammediaTems = new LinkedHashSet<>();

    @java.beans.ConstructorProperties({"id"})
    public TeamTea(final UUID id) {
        this.id = id;
    }

}