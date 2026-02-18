package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class CompanyotherCotId implements Serializable {
    private static final long serialVersionUID = -8261235444079394933L;
    @NotNull
    @Column(name = "cot_id", nullable = false)
    private Integer cotId;

    @NotNull
    @Column(name = "cot_company_sequence", nullable = false)
    private Integer cotCompanySequence;

    @NotNull
    @Column(name = "cot_company", nullable = false)
    private UUID cotCompany;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanyotherCotId entity = (CompanyotherCotId) o;
        return Objects.equals(this.cotId, entity.cotId) &&
                Objects.equals(this.cotCompanySequence, entity.cotCompanySequence) &&
                Objects.equals(this.cotCompany, entity.cotCompany);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cotId, cotCompanySequence, cotCompany);
    }

}