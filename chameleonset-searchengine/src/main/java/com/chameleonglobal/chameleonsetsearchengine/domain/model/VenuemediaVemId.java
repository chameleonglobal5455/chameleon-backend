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
public class VenuemediaVemId implements Serializable {
    private static final long serialVersionUID = -4381837274725835826L;
    @NotNull
    @Column(name = "vem_sequence", nullable = false)
    private Integer vemSequence;

    @NotNull
    @Column(name = "vem_venue", nullable = false)
    private UUID vemVenue;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        VenuemediaVemId entity = (VenuemediaVemId) o;
        return Objects.equals(this.vemVenue, entity.vemVenue) &&
                Objects.equals(this.vemSequence, entity.vemSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vemVenue, vemSequence);
    }

}