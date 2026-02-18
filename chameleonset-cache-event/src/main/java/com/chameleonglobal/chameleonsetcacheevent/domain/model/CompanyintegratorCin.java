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
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "companyintegrator_cin")
@AllArgsConstructor
@NoArgsConstructor
public class CompanyintegratorCin {
    @Id
    @Column(name = "cin_uuid", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cin_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "cin_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @Size(max = 100)
    @NotNull
    @Column(name = "cin_supplierhubid", nullable = false, length = 100)
    private String cinSupplierhubid;

    @Size(max = 300)
    @NotNull
    @Column(name = "cin_name", nullable = false, length = 300)
    private String cinName;

    @NotNull
    @Column(name = "cin_enabled", nullable = false)
    private Boolean cinEnabled = false;

    @Size(max = 300)
    @Column(name = "cin_bookingemail", length = 300)
    private String cinBookingemail;

    @Size(max = 300)
    @Column(name = "cin_financialemail", length = 300)
    private String cinFinancialemail;

    @Size(max = 100)
    @Column(name = "cin_phone", length = 100)
    private String cinPhone;

    @OneToMany(mappedBy = "cipCompanyIntegrator")
    private Set<CompanyintegratorparamCip> companyintegratorparamCips = new LinkedHashSet<>();

    @OneToMany(mappedBy = "eveCompanyIntegrator")
    private Set<EventEve> eventEves = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scoCompanyIntegrator")
    private Set<SuppliercompetitionSco> suppliercompetitionScos = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scmCompanyIntegrator")
    private Set<SuppliercompetitionmapScm> suppliercompetitionmapScms = new LinkedHashSet<>();

    @OneToMany(mappedBy = "sctCompanyIntegrator")
    private Set<SuppliercountrySct> suppliercountryScts = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scmCompanyIntegrator")
    private Set<SuppliercountrymapScm> suppliercountrymapScms = new LinkedHashSet<>();

    @OneToMany(mappedBy = "steCompanyIntegrator")
    private Set<SupplierteamSte> supplierteamStes = new LinkedHashSet<>();

    @OneToMany(mappedBy = "stmCompanyIntegrator")
    private Set<SupplierteammapStm> supplierteammapStms = new LinkedHashSet<>();

    @OneToMany(mappedBy = "sveCompanyIntegrator")
    private Set<SuppliervenueSve> suppliervenueSves = new LinkedHashSet<>();

    @OneToMany(mappedBy = "svmCompanyIntegrator")
    private Set<SuppliervenuemapSvm> suppliervenuemapSvms = new LinkedHashSet<>();

    @java.beans.ConstructorProperties({ "id" })
    public CompanyintegratorCin(final UUID id) {
        this.id = id;
    }

}