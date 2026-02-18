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
public class ContactusCusId implements Serializable {
    private static final long serialVersionUID = -3307487398487238094L;
    @NotNull
    @Column(name = "cus_id", nullable = false)
    private UUID cusId;

    @NotNull
    @Column(name = "cus_company", nullable = false)
    private UUID cusCompany;

    @NotNull
    @Column(name = "cus_company_sequence", nullable = false)
    private Integer cusCompanySequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        ContactusCusId entity = (ContactusCusId) o;
        return Objects.equals(this.cusId, entity.cusId) &&
                Objects.equals(this.cusCompany, entity.cusCompany) &&
                Objects.equals(this.cusCompanySequence, entity.cusCompanySequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cusId, cusCompany, cusCompanySequence);
    }

}