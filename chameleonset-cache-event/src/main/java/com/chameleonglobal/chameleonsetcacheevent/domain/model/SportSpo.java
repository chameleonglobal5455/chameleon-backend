package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Fallback;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "sport_spo")
@AllArgsConstructor
@NoArgsConstructor
public class SportSpo {
    @Id
    @Column(name = "spo_id", nullable = false)
    private UUID id;

    @Size(max = 300)
    @NotNull
    @Column(name = "spo_name_en", nullable = false, length = 300)
    private String spoNameEn;

    @Size(max = 300)
    @Column(name = "spo_name_es", length = 300)
    private String spoNameEs;

    @Size(max = 300)
    @Column(name = "spo_name_fr", length = 300)
    private String spoNameFr;

    @Size(max = 300)
    @Column(name = "spo_name_it", length = 300)
    private String spoNameIt;

    @Size(max = 300)
    @Column(name = "spo_name_pt", length = 300)
    private String spoNamePt;

    @NotNull
    @Column(name = "spo_enabled", nullable = false)
    private Boolean spoEnabled = false;

    @NotNull
    @Column(name = "spo_is_sport", nullable = false)
    private Boolean isSport = false;


    @Size(max = 500)
    @NotNull
    @Column(name = "spo_logopath", length = 500, nullable = false)
    private String spoLogopath;

    @OneToMany(mappedBy = "eveSport")
    private Set<EventEve> eventEves = new LinkedHashSet<>();

    @OneToMany(mappedBy = "teaSport")
    private Set<TeamTea> teamTeas = new LinkedHashSet<>();

    @java.beans.ConstructorProperties({"id"})
    public SportSpo(final UUID id) {
        this.id = id;
    }
}