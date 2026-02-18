package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliervenuemap_svm")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliervenuemapSvm {
    @EmbeddedId
    private SuppliervenuemapSvmId id;

    @MapsId("svmCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "svm_company_integrator", nullable = false)
    private CompanyintegratorCin svmCompanyIntegrator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "svm_venue")
    private VenueVen svmVenue;

}