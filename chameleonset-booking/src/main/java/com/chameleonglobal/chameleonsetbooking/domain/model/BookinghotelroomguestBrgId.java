package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class BookinghotelroomguestBrgId implements Serializable {
    private static final long serialVersionUID = 8916331744378983271L;
    @NotNull
    @Column(name = "brg_booking", nullable = false)
    private UUID brgBooking;

    @NotNull
    @Column(name = "brg_hotel", nullable = false)
    private UUID brgHotel;

    @NotNull
    @Column(name = "brg_room", nullable = false)
    private Integer brgRoom;

    @NotNull
    @Column(name = "brg_sequence", nullable = false)
    private Integer brgSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookinghotelroomguestBrgId entity = (BookinghotelroomguestBrgId) o;
        return Objects.equals(this.brgBooking, entity.brgBooking) &&
                Objects.equals(this.brgHotel, entity.brgHotel) &&
                Objects.equals(this.brgSequence, entity.brgSequence) &&
                Objects.equals(this.brgRoom, entity.brgRoom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brgBooking, brgHotel, brgSequence, brgRoom);
    }

}