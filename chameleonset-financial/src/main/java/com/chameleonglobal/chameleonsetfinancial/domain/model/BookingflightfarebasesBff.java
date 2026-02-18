package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookingflightfarebases_bff")
public class BookingflightfarebasesBff {
    @EmbeddedId
    private BookingflightfarebasesBffId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bff_flight", referencedColumnName = "bfl_id", nullable = false),
            @JoinColumn(name = "bff_booking", referencedColumnName = "bfl_booking", nullable = false)
    })
    private BookingflightBfl bookingflightBfl;

    @Column(name = "bff_comment", length = Integer.MAX_VALUE)
    private String bffComment;

}