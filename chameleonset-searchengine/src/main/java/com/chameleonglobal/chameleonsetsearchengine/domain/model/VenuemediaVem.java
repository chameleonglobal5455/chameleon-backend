package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "venuemedia_vem")
public class VenuemediaVem {
    @EmbeddedId
    private VenuemediaVemId id;

    @MapsId("vemVenue")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vem_venue", nullable = false)
    private VenueVen vemVenue;

    @Size(max = 3)
    @NotNull
    @Column(name = "vem_mediatype", nullable = false, length = 3)
    private String vemMediatype;

    @Size(max = 300)
    @NotNull
    @Column(name = "vem_mediapath", nullable = false, length = 300)
    private String vemMediapath;

}