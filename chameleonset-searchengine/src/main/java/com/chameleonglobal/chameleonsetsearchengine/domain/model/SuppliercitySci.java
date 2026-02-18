package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliercity_sci")
public class SuppliercitySci {
    @EmbeddedId
    private SuppliercitySciId id;

    @MapsId("sciCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sci_company_integrator", nullable = false)
    private CompanyintegratorCin sciCompanyIntegrator;

    @MapsId("sciCity")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sci_city", nullable = false)
    private CityCit sciCity;

}