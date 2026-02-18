package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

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
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "wlparamssearchboxbg_wsb")
public class WlparamssearchboxbgWsb {
    @EmbeddedId
    private WlparamssearchboxbgWsbId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "wsb_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "wsb_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @NotNull
    @Column(name = "wsb_order", nullable = false)
    private Integer wsbOrder;

    @NotNull
    @Column(name = "wsb_enabled", nullable = false)
    private Boolean wsbEnabled = false;

    @Size(max = 3)
    @NotNull
    @Column(name = "wsb_mediatype", nullable = false, length = 3)
    private String wsbMediatype;

    @Size(max = 300)
    @NotNull
    @Column(name = "wsb_mediapath", nullable = false, length = 300)
    private String wsbMediapath;

}