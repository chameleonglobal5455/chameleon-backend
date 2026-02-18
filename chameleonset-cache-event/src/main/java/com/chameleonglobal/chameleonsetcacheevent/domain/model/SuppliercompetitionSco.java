package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliercompetition_sco")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliercompetitionSco {
    @EmbeddedId
    private SuppliercompetitionScoId id;

    @MapsId("scoCompetition")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sco_competition", nullable = false)
    private CompetitionCon scoCompetition;

    @MapsId("scoCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sco_company_integrator", nullable = false)
    private CompanyintegratorCin scoCompanyIntegrator;

}