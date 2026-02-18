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
public class SupplierdeliverySudId implements Serializable {
    private static final long serialVersionUID = -3178596807482135770L;

    @NotNull
    @Column(name = "sud_company_integrator", nullable = false)
    private UUID sudCompanyIntegrator;

    @NotNull
    @Column(name = "sud_id", nullable = false)
    private UUID sudId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SupplierdeliverySudId entity = (SupplierdeliverySudId) o;
        return Objects.equals(this.sudId, entity.sudId) &&
                Objects.equals(this.sudCompanyIntegrator, entity.sudCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sudId, sudCompanyIntegrator);
    }

}