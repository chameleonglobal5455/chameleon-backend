package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "competition_con")
public class CompetitionCon {
    @Id
    @Column(name = "con_id", nullable = false)
    private UUID id;

    @Size(max = 300)
    @NotNull
    @Column(name = "con_name_en", nullable = false, length = 300)
    private String conNameEn;

    @Size(max = 300)
    @Column(name = "con_name_es", length = 300)
    private String conNameEs;

    @Size(max = 300)
    @Column(name = "con_name_fr", length = 300)
    private String conNameFr;

    @Size(max = 300)
    @Column(name = "con_name_it", length = 300)
    private String conNameIt;

    @Size(max = 300)
    @Column(name = "con_name_pt", length = 300)
    private String conNamePt;

    @Size(max = 500)
    @NotNull
    @Column(name = "con_logopath", nullable = false, length = 500)
    private String conLogopath;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "con_onmainpage", nullable = false)
    private Boolean conOnmainpage = false;

    @Column(name = "con_description_en", length = Integer.MAX_VALUE)
    private String conDescriptionEn;

    @Column(name = "con_description_es", length = Integer.MAX_VALUE)
    private String conDescriptionEs;

    @Column(name = "con_description_fr", length = Integer.MAX_VALUE)
    private String conDescriptionFr;

    @Column(name = "con_description_it", length = Integer.MAX_VALUE)
    private String conDescriptionIt;

    @Column(name = "con_description_pt", length = Integer.MAX_VALUE)
    private String conDescriptionPt;

    @OneToMany
    private Set<EventEve> eventEves = new LinkedHashSet<>();

}