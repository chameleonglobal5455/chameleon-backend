package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class BookingflightfarebasesBffId implements Serializable {
    private static final long serialVersionUID = -7246858072091935660L;
    @Size(max = 50)
    @NotNull
    @Column(name = "bff_farebases", nullable = false, length = 50)
    private String bffFarebases;

    @NotNull
    @Column(name = "bff_flight", nullable = false)
    private UUID bffFlight;

    @NotNull
    @Column(name = "bff_booking", nullable = false)
    private UUID bffBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingflightfarebasesBffId entity = (BookingflightfarebasesBffId) o;
        return Objects.equals(this.bffBooking, entity.bffBooking) &&
                Objects.equals(this.bffFarebases, entity.bffFarebases) &&
                Objects.equals(this.bffFlight, entity.bffFlight);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bffBooking, bffFarebases, bffFlight);
    }

}