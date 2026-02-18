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
public class SuppliercompetitionScoId implements Serializable {
    private static final long serialVersionUID = 6620186857855617529L;
    @NotNull
    @Column(name = "sco_company_integrator", nullable = false)
    private UUID scoCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "sco_suppliercompetition", nullable = false, length = 100)
    private String scoSuppliercompetition;

    @NotNull
    @Column(name = "sco_competition", nullable = false)
    private UUID scoCompetition;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliercompetitionScoId entity = (SuppliercompetitionScoId) o;
        return Objects.equals(this.scoCompetition, entity.scoCompetition) &&
                Objects.equals(this.scoCompanyIntegrator, entity.scoCompanyIntegrator) &&
                Objects.equals(this.scoSuppliercompetition, entity.scoSuppliercompetition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scoCompetition, scoCompanyIntegrator, scoSuppliercompetition);
    }

}