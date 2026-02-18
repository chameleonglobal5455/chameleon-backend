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
@Table(name = "suppliercountry_sct")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliercountrySct {
    @EmbeddedId
    private SuppliercountrySctId id;

    @Size(max = 100)
    @Column(name = "sct_suppliercountryid2", length = 100)
    private String sctSuppliercountryid2;

    @MapsId("sctCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sct_company_integrator", nullable = false)
    private CompanyintegratorCin sctCompanyIntegrator;

    @MapsId("sctCountry")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sct_country", nullable = false)
    private CountryCtr sctCountry;

}