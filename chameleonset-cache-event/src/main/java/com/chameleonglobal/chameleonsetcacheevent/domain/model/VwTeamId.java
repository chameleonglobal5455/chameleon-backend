package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * Mapping for DB view
 */
@Getter
@Setter
@Embeddable
public class VwTeamId implements Serializable {
    private static final long serialVersionUID = 829308402199799525L;
    @NotNull
    @Column(name = "eve_sport")
    private UUID eveSport;

    @NotNull
    @Column(name = "tea_id")
    private UUID teaId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VwTeamId vwTeamId = (VwTeamId) o;
        return Objects.equals(eveSport, vwTeamId.eveSport) && Objects.equals(teaId, vwTeamId.teaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eveSport, teaId);
    }
}