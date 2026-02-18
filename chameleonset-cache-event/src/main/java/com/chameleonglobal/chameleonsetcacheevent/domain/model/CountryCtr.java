package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "country_ctr")
@AllArgsConstructor
@NoArgsConstructor
public class CountryCtr {
    @Id
    @Size(max = 2)
    @Column(name = "ctr_iso2", nullable = false, length = 2)
    private String ctrIso2;

    @Size(max = 3)
    @Column(name = "ctr_iso3", length = 3)
    private String ctrIso3;

    @Size(max = 300)
    @NotNull
    @Column(name = "ctr_name_en", nullable = false, length = 300)
    private String ctrNameEn;

    @Size(max = 300)
    @Column(name = "ctr_name_es", length = 300)
    private String ctrNameEs;

    @Size(max = 300)
    @Column(name = "ctr_name_fr", length = 300)
    private String ctrNameFr;

    @Size(max = 300)
    @Column(name = "ctr_name_it", length = 300)
    private String ctrNameIt;

    @Size(max = 300)
    @Column(name = "ctr_name_pt", length = 300)
    private String ctrNamePt;

    @OneToMany(mappedBy = "citCountry")
    private Set<CityCit> cityCits = new LinkedHashSet<>();

    @OneToMany(mappedBy = "sctCountry")
    private Set<SuppliercountrySct> suppliercountryScts = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scmCountry")
    private Set<SuppliercountrymapScm> suppliercountrymapScms = new LinkedHashSet<>();

    @java.beans.ConstructorProperties({ "ctrIso2" })
    public CountryCtr(final String ctrIso2) {
        this.ctrIso2 = ctrIso2;
    }

}