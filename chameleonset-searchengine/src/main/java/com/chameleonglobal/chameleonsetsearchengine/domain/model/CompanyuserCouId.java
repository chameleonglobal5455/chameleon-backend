package com.chameleonglobal.chameleonsetsearchengine.domain.model;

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
public class CompanyuserCouId implements Serializable {
    private static final long serialVersionUID = -430462454909306835L;
    @NotNull
    @Column(name = "cou_id", nullable = false)
    private UUID couId;

    @NotNull
    @Column(name = "cou_company", nullable = false)
    private UUID couCompany;

    @NotNull
    @Column(name = "cou_company_seq", nullable = false)
    private Integer couCompanySeq;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanyuserCouId entity = (CompanyuserCouId) o;
        return Objects.equals(this.couId, entity.couId) &&
                Objects.equals(this.couCompany, entity.couCompany) &&
                Objects.equals(this.couCompanySeq, entity.couCompanySeq);
    }

    @Override
    public int hashCode() {
        return Objects.hash(couId, couCompany, couCompanySeq);
    }

}