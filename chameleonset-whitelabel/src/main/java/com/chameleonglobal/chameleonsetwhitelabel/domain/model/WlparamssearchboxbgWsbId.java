package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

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
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class WlparamssearchboxbgWsbId implements Serializable {
    private static final long serialVersionUID = 5680363516888671947L;
    @NotNull
    @Column(name = "wsb_company", nullable = false)
    private UUID wsbCompany;

    @NotNull
    @Column(name = "wsb_company_sequence", nullable = false)
    private Integer wsbCompanySequence;

    @NotNull
    @Column(name = "wsb_sequence", nullable = false)
    private Integer wsbSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        WlparamssearchboxbgWsbId entity = (WlparamssearchboxbgWsbId) o;
        return Objects.equals(this.wsbCompanySequence, entity.wsbCompanySequence) &&
                Objects.equals(this.wsbCompany, entity.wsbCompany) &&
                Objects.equals(this.wsbSequence, entity.wsbSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(wsbCompanySequence, wsbCompany, wsbSequence);
    }

}