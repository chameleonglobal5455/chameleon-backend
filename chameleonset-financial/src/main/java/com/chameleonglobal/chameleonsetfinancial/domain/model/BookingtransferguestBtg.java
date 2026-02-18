package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookingtransferguest_btg")
public class BookingtransferguestBtg {
    @EmbeddedId
    private BookingtransferguestBtgId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "btg_transfer", referencedColumnName = "bkt_transfer", nullable = false),
            @JoinColumn(name = "btg_booking", referencedColumnName = "bkt_booking", nullable = false)
    })
    private BookingtransferBkt bookingtransferBkt;

    @Size(max = 100)
    @NotNull
    @Column(name = "btg_firstname", nullable = false, length = 100)
    private String btgFirstname;

    @Size(max = 100)
    @NotNull
    @Column(name = "btg_lastname", nullable = false, length = 100)
    private String btgLastname;

    @Size(max = 100)
    @Column(name = "btg_email", length = 100)
    private String btgEmail;

    @Size(max = 100)
    @Column(name = "btg_phone", length = 100)
    private String btgPhone;

}