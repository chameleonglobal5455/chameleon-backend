package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookingdailytourguest_bdg")
public class BookingdailytourguestBdg {
    @EmbeddedId
    private BookingdailytourguestBdgId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bdg_dailytour", referencedColumnName = "bkd_id", nullable = false),
            @JoinColumn(name = "bdg_booking", referencedColumnName = "bkd_booking", nullable = false)
    })
    private BookingdailytourBkd bookingdailytourBkd;

    @Size(max = 100)
    @NotNull
    @Column(name = "bdg_firstname", nullable = false, length = 100)
    private String bdgFirstname;

    @Size(max = 100)
    @NotNull
    @Column(name = "bdg_lastname", nullable = false, length = 100)
    private String bdgLastname;

    @Size(max = 100)
    @Column(name = "bdg_email", length = 100)
    private String bdgEmail;

    @Size(max = 100)
    @Column(name = "bdg_phone", length = 100)
    private String bdgPhone;

}