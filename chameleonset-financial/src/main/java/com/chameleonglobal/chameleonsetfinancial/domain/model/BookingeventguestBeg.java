package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookingeventguest_beg")
public class BookingeventguestBeg {
    @EmbeddedId
    private BookingeventguestBegId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "beg_bookingevent", referencedColumnName = "bev_id", nullable = false),
            @JoinColumn(name = "beg_booking", referencedColumnName = "bev_booking", nullable = false)
    })
    private BookingeventBev bookingeventBev;

    @Size(max = 100)
    @NotNull
    @Column(name = "beg_firstname", nullable = false, length = 100)
    private String begFirstname;

    @Size(max = 100)
    @NotNull
    @Column(name = "beg_lastname", nullable = false, length = 100)
    private String begLastname;

    @Size(max = 100)
    @NotNull
    @Column(name = "beg_email", nullable = false, length = 100)
    private String begEmail;

    @Size(max = 100)
    @Column(name = "beg_phone", length = 100)
    private String begPhone;

}