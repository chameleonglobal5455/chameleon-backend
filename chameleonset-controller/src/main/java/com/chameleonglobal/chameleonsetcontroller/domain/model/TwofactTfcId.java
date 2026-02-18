package com.chameleonglobal.chameleonsetcontroller.domain.model;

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
public class TwofactTfcId implements Serializable {
    private static final long serialVersionUID = 6539376111880737836L;
    @NotNull
    @Column(name = "tfc_company", nullable = false)
    private UUID tfcCompany;

    @NotNull
    @Column(name = "tfc_company_sequence", nullable = false)
    private Integer tfcCompanySequence;

    @NotNull
    @Column(name = "tfc_id", nullable = false)
    private UUID tfcId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TwofactTfcId entity = (TwofactTfcId) o;
        return Objects.equals(this.tfcCompany, entity.tfcCompany) &&
                Objects.equals(this.tfcCompanySequence, entity.tfcCompanySequence) &&
                Objects.equals(this.tfcId, entity.tfcId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tfcCompany, tfcCompanySequence, tfcId);
    }

}