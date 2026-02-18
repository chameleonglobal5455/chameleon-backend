package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class SuppliervenueSveId implements Serializable {
    private static final long serialVersionUID = -407986167031202877L;
    @NotNull
    @Column(name = "sve_company_integrator", nullable = false)
    private UUID sveCompanyIntegrator;

    @Size(max = 600)
    @NotNull
    @Column(name = "sve_suppliervenue", nullable = false, length = 600)
    private String sveSuppliervenue;

    @NotNull
    @Column(name = "sve_venue", nullable = false)
    private UUID sveVenue;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliervenueSveId entity = (SuppliervenueSveId) o;
        return Objects.equals(this.sveVenue, entity.sveVenue) &&
                Objects.equals(this.sveCompanyIntegrator, entity.sveCompanyIntegrator) &&
                Objects.equals(this.sveSuppliervenue, entity.sveSuppliervenue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sveVenue, sveCompanyIntegrator, sveSuppliervenue);
    }

}