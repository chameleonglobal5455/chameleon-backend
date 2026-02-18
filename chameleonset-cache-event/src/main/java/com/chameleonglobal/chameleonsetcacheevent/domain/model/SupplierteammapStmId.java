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
public class SupplierteammapStmId implements Serializable {
    private static final long serialVersionUID = -1533690640994677273L;
    @NotNull
    @Column(name = "stm_company_integrator", nullable = false)
    private UUID stmCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "stm_supplierteam", nullable = false, length = 100)
    private String stmSupplierteam;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SupplierteammapStmId entity = (SupplierteammapStmId) o;
        return Objects.equals(this.stmCompanyIntegrator, entity.stmCompanyIntegrator) &&
                Objects.equals(this.stmSupplierteam, entity.stmSupplierteam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stmCompanyIntegrator, stmSupplierteam);
    }

}