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
public class BookingflightpriceBfpId implements Serializable {
    private static final long serialVersionUID = -509929457629077278L;
    @NotNull
    @Column(name = "bfp_booking", nullable = false)
    private UUID bfpBooking;

    @NotNull
    @Column(name = "bfp_flight", nullable = false)
    private UUID bfpFlight;

    @NotNull
    @Column(name = "bfp_sequence", nullable = false)
    private Integer bfpSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingflightpriceBfpId entity = (BookingflightpriceBfpId) o;
        return Objects.equals(this.bfpBooking, entity.bfpBooking) &&
                Objects.equals(this.bfpFlight, entity.bfpFlight) &&
                Objects.equals(this.bfpSequence, entity.bfpSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bfpBooking, bfpFlight, bfpSequence);
    }

}