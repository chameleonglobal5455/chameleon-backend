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
public class TeammediaTemId implements Serializable {
    private static final long serialVersionUID = -5761259736546580852L;
    @NotNull
    @Column(name = "tem_sequence", nullable = false)
    private Integer temSequence;

    @NotNull
    @Column(name = "tem_team", nullable = false)
    private UUID temTeam;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TeammediaTemId entity = (TeammediaTemId) o;
        return Objects.equals(this.temSequence, entity.temSequence) &&
                Objects.equals(this.temTeam, entity.temTeam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(temSequence, temTeam);
    }

}