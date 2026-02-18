package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookinghotelroomguest_brg")
public class BookinghotelroomguestBrg {
    @EmbeddedId
    private BookinghotelroomguestBrgId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "brg_room", referencedColumnName = "bhr_id", nullable = false),
            @JoinColumn(name = "brg_hotel", referencedColumnName = "bhr_hotel", nullable = false),
            @JoinColumn(name = "brg_booking", referencedColumnName = "bhr_booking", nullable = false)
    })
    private BookinghotelroomBhr bookinghotelroomBhr;

    @Size(max = 100)
    @NotNull
    @Column(name = "brg_firstname", nullable = false, length = 100)
    private String brgFirstname;

    @Size(max = 100)
    @NotNull
    @Column(name = "brg_lastname", nullable = false, length = 100)
    private String brgLastname;

    @Size(max = 100)
    @NotNull
    @Column(name = "brg_email", nullable = false, length = 100)
    private String brgEmail;

    @Size(max = 100)
    @NotNull
    @Column(name = "brg_phone", nullable = false, length = 100)
    private String brgPhone;

}