package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "teammedia_tem")
public class TeammediaTem {
    @EmbeddedId
    private TeammediaTemId id;

    @MapsId("temTeam")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tem_team", nullable = false)
    private TeamTea temTeam;

    @Size(max = 3)
    @NotNull
    @Column(name = "tem_mediatype", nullable = false, length = 3)
    private String temMediatype;

    @Size(max = 300)
    @NotNull
    @Column(name = "tem_mediapath", nullable = false, length = 300)
    private String temMediapath;

}