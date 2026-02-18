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
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class BookingdailytourBkdId implements Serializable {
    private static final long serialVersionUID = 2968205424383454350L;
    @NotNull
    @Column(name = "bkd_booking", nullable = false)
    private UUID bkdBooking;

    @NotNull
    @Column(name = "bkd_id", nullable = false)
    private UUID bkdId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingdailytourBkdId entity = (BookingdailytourBkdId) o;
        return Objects.equals(this.bkdId, entity.bkdId) &&
                Objects.equals(this.bkdBooking, entity.bkdBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bkdId, bkdBooking);
    }

}