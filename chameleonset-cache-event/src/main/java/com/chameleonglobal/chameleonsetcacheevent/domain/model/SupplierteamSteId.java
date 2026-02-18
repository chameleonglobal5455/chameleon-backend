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
public class SupplierteamSteId implements Serializable {
    private static final long serialVersionUID = 7009414501154032017L;
    @NotNull
    @Column(name = "ste_company_integrator", nullable = false)
    private UUID steCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "ste_supplierteam", nullable = false, length = 100)
    private String steSupplierteam;

    @NotNull
    @Column(name = "ste_team", nullable = false)
    private UUID steTeam;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SupplierteamSteId entity = (SupplierteamSteId) o;
        return Objects.equals(this.steTeam, entity.steTeam) &&
                Objects.equals(this.steSupplierteam, entity.steSupplierteam) &&
                Objects.equals(this.steCompanyIntegrator, entity.steCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(steTeam, steSupplierteam, steCompanyIntegrator);
    }

}