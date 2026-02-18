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
public class SuppliervenuemapSvmId implements Serializable {
    private static final long serialVersionUID = -858597065953988943L;

    @NotNull
    @Column(name = "svm_company_integrator", nullable = false)
    private UUID svmCompanyIntegrator;

    @Size(max = 300)
    @NotNull
    @Column(name = "svm_suppliervenue", nullable = false, length = 300)
    private String svmSuppliervenue;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SuppliervenuemapSvmId entity = (SuppliervenuemapSvmId) o;
        return Objects.equals(this.svmSuppliervenue, entity.svmSuppliervenue) &&
                Objects.equals(this.svmCompanyIntegrator, entity.svmCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(svmSuppliervenue, svmCompanyIntegrator);
    }

}