package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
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
public class SupplierticketcategoryStcId implements Serializable {
    private static final long serialVersionUID = 7474365277798443566L;
    @NotNull
    @Column(name = "stc_company_integrator", nullable = false)
    private UUID stcCompanyIntegrator;

    @NotNull
    @Column(name = "stc_id", nullable = false)
    private UUID stcId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SupplierticketcategoryStcId entity = (SupplierticketcategoryStcId) o;
        return Objects.equals(this.stcId, entity.stcId) &&
                Objects.equals(this.stcCompanyIntegrator, entity.stcCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stcId, stcCompanyIntegrator);
    }

}