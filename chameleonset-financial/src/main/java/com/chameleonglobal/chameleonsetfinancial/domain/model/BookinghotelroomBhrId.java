package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class BookinghotelroomBhrId implements Serializable {
    private static final long serialVersionUID = 5885581779232799109L;
    @NotNull
    @Column(name = "bhr_id", nullable = false)
    private Integer bhrId;

    @NotNull
    @Column(name = "bhr_hotel", nullable = false)
    private UUID bhrHotel;

    @NotNull
    @Column(name = "bhr_booking", nullable = false)
    private UUID bhrBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookinghotelroomBhrId entity = (BookinghotelroomBhrId) o;
        return Objects.equals(this.bhrId, entity.bhrId) &&
                Objects.equals(this.bhrHotel, entity.bhrHotel) &&
                Objects.equals(this.bhrBooking, entity.bhrBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bhrId, bhrHotel, bhrBooking);
    }

}