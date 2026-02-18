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
public class BookingflightguestBfgId implements Serializable {
    private static final long serialVersionUID = -5016116841784190019L;
    @NotNull
    @Column(name = "bfg_booking", nullable = false)
    private UUID bfgBooking;

    @NotNull
    @Column(name = "bfg_flight", nullable = false)
    private UUID bfgFlight;

    @NotNull
    @Column(name = "bfg_sequence", nullable = false)
    private Integer bfgSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingflightguestBfgId entity = (BookingflightguestBfgId) o;
        return Objects.equals(this.bfgFlight, entity.bfgFlight) &&
                Objects.equals(this.bfgSequence, entity.bfgSequence) &&
                Objects.equals(this.bfgBooking, entity.bfgBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bfgFlight, bfgSequence, bfgBooking);
    }

}