package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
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

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "brg_room", referencedColumnName = "bhr_id", nullable = false),
            @JoinColumn(name = "brg_hotel", referencedColumnName = "bhr_hotel", nullable = false),
            @JoinColumn(name = "brg_booking", referencedColumnName = "bhr_booking", nullable = false)
    })
    private BookinghotelroomBhr bookinghotelroomBhr1;

    @ConstructorProperties({"id"})
    public BookinghotelroomguestBrg(final BookinghotelroomguestBrgId id) {
        this.id = id;
    }


}