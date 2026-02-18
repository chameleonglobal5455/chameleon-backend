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
public class BookingpaymentBkpId implements Serializable {
    private static final long serialVersionUID = 130153167862393557L;
    @NotNull
    @Column(name = "bkp_booking", nullable = false)
    private UUID bkpBooking;

    @NotNull
    @Column(name = "bkp_payment", nullable = false)
    private UUID bkpPayment;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingpaymentBkpId entity = (BookingpaymentBkpId) o;
        return Objects.equals(this.bkpBooking, entity.bkpBooking) &&
                Objects.equals(this.bkpPayment, entity.bkpPayment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bkpBooking, bkpPayment);
    }

}