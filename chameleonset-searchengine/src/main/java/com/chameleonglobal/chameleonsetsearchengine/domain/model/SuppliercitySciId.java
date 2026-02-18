package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class SuppliercitySciId implements Serializable {
    private static final long serialVersionUID = -350876671901529563L;
    @NotNull
    @Column(name = "sci_company_integrator", nullable = false)
    private UUID sciCompanyIntegrator;

    @NotNull
    @Column(name = "sci_city", nullable = false)
    private UUID sciCity;

    @Size(max = 100)
    @NotNull
    @Column(name = "sci_suppliercity", nullable = false, length = 100)
    private String sciSuppliercity;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliercitySciId entity = (SuppliercitySciId) o;
        return Objects.equals(this.sciCity, entity.sciCity) &&
                Objects.equals(this.sciCompanyIntegrator, entity.sciCompanyIntegrator) &&
                Objects.equals(this.sciSuppliercity, entity.sciSuppliercity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sciCity, sciCompanyIntegrator, sciSuppliercity);
    }

}