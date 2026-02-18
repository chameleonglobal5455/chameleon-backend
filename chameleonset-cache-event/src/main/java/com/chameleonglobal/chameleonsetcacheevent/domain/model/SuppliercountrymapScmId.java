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
public class SuppliercountrymapScmId implements Serializable {
    private static final long serialVersionUID = -4039292459491416566L;
    @NotNull
    @Column(name = "scm_company_integrator", nullable = false)
    private UUID scmCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "scm_suppliercountry", nullable = false, length = 100)
    private String scmSuppliercountry;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliercountrymapScmId entity = (SuppliercountrymapScmId) o;
        return Objects.equals(this.scmSuppliercountry, entity.scmSuppliercountry) &&
                Objects.equals(this.scmCompanyIntegrator, entity.scmCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scmSuppliercountry, scmCompanyIntegrator);
    }

}