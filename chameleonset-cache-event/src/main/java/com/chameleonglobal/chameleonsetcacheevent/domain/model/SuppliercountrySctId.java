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
public class SuppliercountrySctId implements Serializable {
    private static final long serialVersionUID = 4198061981640010561L;
    @NotNull
    @Column(name = "sct_company_integrator", nullable = false)
    private UUID sctCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "sct_suppliercountry", nullable = false, length = 100)
    private String sctSuppliercountry;

    @Size(max = 2)
    @NotNull
    @Column(name = "sct_country", nullable = false, length = 2)
    private String sctCountry;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliercountrySctId entity = (SuppliercountrySctId) o;
        return Objects.equals(this.sctSuppliercountry, entity.sctSuppliercountry) &&
                Objects.equals(this.sctCompanyIntegrator, entity.sctCompanyIntegrator) &&
                Objects.equals(this.sctCountry, entity.sctCountry);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sctSuppliercountry, sctCompanyIntegrator, sctCountry);
    }

}