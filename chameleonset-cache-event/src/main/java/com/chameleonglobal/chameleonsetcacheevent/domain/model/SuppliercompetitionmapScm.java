package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliercompetitionmap_scm")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliercompetitionmapScm {
    @EmbeddedId
    private SuppliercompetitionmapScmId id;

    @MapsId("scmCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scm_company_integrator", nullable = false)
    private CompanyintegratorCin scmCompanyIntegrator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scm_competition")
    private CompetitionCon scmCompetition;

}