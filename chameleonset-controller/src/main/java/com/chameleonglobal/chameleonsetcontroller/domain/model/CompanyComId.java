package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;
import org.springframework.context.annotation.Fallback;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class CompanyComId implements Serializable {
    private static final long serialVersionUID = 2426072766543604416L;
    @NotNull
    @Column(name = "com_id", nullable = false)
    private UUID comId;

    @NotNull
    @Column(name = "com_sequence", nullable = false)
    private Integer comSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CompanyComId entity = (CompanyComId) o;
        return Objects.equals(this.comSequence, entity.comSequence) &&
                Objects.equals(this.comId, entity.comId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comSequence, comId);
    }

}