package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliercountrymap_scm")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliercountrymapScm {
    @EmbeddedId
    private SuppliercountrymapScmId id;

    @Size(max = 100)
    @Column(name = "scm_suppliercountryid2", length = 100)
    private String scmSuppliercountryid2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scm_country")
    private CountryCtr scmCountry;

    @MapsId("scmCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scm_company_integrator", nullable = false)
    private CompanyintegratorCin scmCompanyIntegrator;
}