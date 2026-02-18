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
public class BookinghotelBkhId implements Serializable {
    private static final long serialVersionUID = -6242377710584908859L;
    @NotNull
    @Column(name = "bkh_id", nullable = false)
    private UUID bkhId;

    @NotNull
    @Column(name = "bkh_booking", nullable = false)
    private UUID bkhBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookinghotelBkhId entity = (BookinghotelBkhId) o;
        return Objects.equals(this.bkhId, entity.bkhId) &&
                Objects.equals(this.bkhBooking, entity.bkhBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bkhId, bkhBooking);
    }


}