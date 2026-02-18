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
public class BookingeventguestBegId implements Serializable {
    private static final long serialVersionUID = -2994953348394892274L;
    @NotNull
    @Column(name = "beg_sequence", nullable = false)
    private Integer begSequence;

    @NotNull
    @Column(name = "beg_booking", nullable = false)
    private UUID begBooking;

    @NotNull
    @Column(name = "beg_bookingevent", nullable = false)
    private UUID begBookingevent;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingeventguestBegId entity = (BookingeventguestBegId) o;
        return Objects.equals(this.begBookingevent, entity.begBookingevent) &&
                Objects.equals(this.begSequence, entity.begSequence) &&
                Objects.equals(this.begBooking, entity.begBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(begBookingevent, begSequence, begBooking);
    }

}