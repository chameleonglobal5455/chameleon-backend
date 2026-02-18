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
public class BookingdailytourguestBdgId implements Serializable {
    private static final long serialVersionUID = 8786520081860835126L;
    @NotNull
    @Column(name = "bdg_sequence", nullable = false)
    private Integer bdgSequence;

    @NotNull
    @Column(name = "bdg_booking", nullable = false)
    private UUID bdgBooking;

    @NotNull
    @Column(name = "bdg_dailytour", nullable = false)
    private UUID bdgDailytour;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingdailytourguestBdgId entity = (BookingdailytourguestBdgId) o;
        return Objects.equals(this.bdgDailytour, entity.bdgDailytour) &&
                Objects.equals(this.bdgBooking, entity.bdgBooking) &&
                Objects.equals(this.bdgSequence, entity.bdgSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bdgDailytour, bdgBooking, bdgSequence);
    }

}