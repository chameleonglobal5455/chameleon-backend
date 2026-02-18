package com.chameleonglobal.chameleonsetbooking.domain.model;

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
public class CompanyintegratorparamCipId implements Serializable {
    private static final long serialVersionUID = -6649086091022435815L;
    @Size(max = 300)
    @NotNull
    @Column(name = "cip_value", nullable = false, length = 300)
    private String cipValue;

    @Size(max = 300)
    @NotNull
    @Column(name = "cip_code", nullable = false, length = 300)
    private String cipCode;

    @Size(max = 3)
    @NotNull
    @Column(name = "cip_environment", nullable = false, length = 3)
    private String cipEnvironment;

    @NotNull
    @Column(name = "cip_company_integrator", nullable = false)
    private UUID cipCompanyIntegrator;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanyintegratorparamCipId entity = (CompanyintegratorparamCipId) o;
        return Objects.equals(this.cipCode, entity.cipCode) &&
                Objects.equals(this.cipValue, entity.cipValue) &&
                Objects.equals(this.cipEnvironment, entity.cipEnvironment) &&
                Objects.equals(this.cipCompanyIntegrator, entity.cipCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cipCode, cipValue, cipEnvironment, cipCompanyIntegrator);
    }

}