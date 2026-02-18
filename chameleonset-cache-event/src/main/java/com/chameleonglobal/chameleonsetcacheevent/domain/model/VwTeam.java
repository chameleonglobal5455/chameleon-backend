package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

/**
 * Mapping for DB view
 */
@Getter
@Setter
@Entity
@Immutable
@Table(name = "vw_teams")
public class VwTeam {
    @EmbeddedId
    private VwTeamId id;

    @Size(max = 300)
    @Column(name = "tea_name", length = 300)
    private String teaName;

}