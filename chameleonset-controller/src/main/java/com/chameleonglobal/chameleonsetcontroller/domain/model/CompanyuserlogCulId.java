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
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class CompanyuserlogCulId implements Serializable {
    private static final long serialVersionUID = 2555477826690383665L;
    @NotNull
    @Column(name = "cul_date", nullable = false)
    private LocalDateTime culDate;

    @NotNull
    @Column(name = "cul_company", nullable = false)
    private UUID culCompany;

    @NotNull
    @Column(name = "cul_company_seq", nullable = false)
    private Integer culCompanySeq;

    @NotNull
    @Column(name = "cul_user_id", nullable = false)
    private UUID culUserId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanyuserlogCulId entity = (CompanyuserlogCulId) o;
        return Objects.equals(this.culUserId, entity.culUserId) &&
                Objects.equals(this.culDate, entity.culDate) &&
                Objects.equals(this.culCompanySeq, entity.culCompanySeq) &&
                Objects.equals(this.culCompany, entity.culCompany);
    }

    @Override
    public int hashCode() {
        return Objects.hash(culUserId, culDate, culCompanySeq, culCompany);
    }

}