package com.chameleonglobal.chameleonsetsearchengine.domain.model;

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
public class CompanymarketplaceCmpId implements Serializable {
    private static final long serialVersionUID = -4840167038320755942L;
    @NotNull
    @Column(name = "cmp_company_req", nullable = false)
    private UUID cmpCompanyReq;

    @NotNull
    @Column(name = "cmp_company_sequence_req", nullable = false)
    private Integer cmpCompanySequenceReq;

    @NotNull
    @Column(name = "cmp_company_dest", nullable = false)
    private UUID cmpCompanyDest;

    @NotNull
    @Column(name = "cmp_company_sequence_dest", nullable = false)
    private Integer cmpCompanySequenceDest;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanymarketplaceCmpId entity = (CompanymarketplaceCmpId) o;
        return Objects.equals(this.cmpCompanyDest, entity.cmpCompanyDest) &&
                Objects.equals(this.cmpCompanySequenceDest, entity.cmpCompanySequenceDest) &&
                Objects.equals(this.cmpCompanySequenceReq, entity.cmpCompanySequenceReq) &&
                Objects.equals(this.cmpCompanyReq, entity.cmpCompanyReq);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cmpCompanyDest, cmpCompanySequenceDest, cmpCompanySequenceReq, cmpCompanyReq);
    }

}