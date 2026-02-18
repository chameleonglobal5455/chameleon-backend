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
public class BookingflightBflId implements Serializable {
    private static final long serialVersionUID = 7793832088992234443L;
    @NotNull
    @Column(name = "bfl_id", nullable = false)
    private UUID bflId;

    @NotNull
    @Column(name = "bfl_booking", nullable = false)
    private UUID bflBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingflightBflId entity = (BookingflightBflId) o;
        return Objects.equals(this.bflBooking, entity.bflBooking) &&
                Objects.equals(this.bflId, entity.bflId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bflBooking, bflId);
    }

}