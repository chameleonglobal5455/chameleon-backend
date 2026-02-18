package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "suppliervenue_sve")
@AllArgsConstructor
@NoArgsConstructor
public class SuppliervenueSve {
    @EmbeddedId
    private SuppliervenueSveId id;

    @MapsId("sveCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sve_company_integrator", nullable = false)
    private CompanyintegratorCin sveCompanyIntegrator;

    @MapsId("sveVenue")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sve_venue", nullable = false)
    private VenueVen sveVenue;

    @Column(name = "sve_configuration")
    private String sveConfiguration;

}