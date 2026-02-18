package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "eventmedia_evm")
@AllArgsConstructor
@NoArgsConstructor
public class EventmediaEvm {
    @EmbeddedId
    private EventmediaEvmId id;

    @MapsId("evmEvent")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evm_event", nullable = false)
    private EventEve evmEvent;

    @Size(max = 3)
    @NotNull
    @Column(name = "evm_mediatype", nullable = false, length = 3)
    private String evmMediatype;

    @Size(max = 300)
    @NotNull
    @Column(name = "evm_mediapath", nullable = false, length = 300)
    private String evmMediapath;

}