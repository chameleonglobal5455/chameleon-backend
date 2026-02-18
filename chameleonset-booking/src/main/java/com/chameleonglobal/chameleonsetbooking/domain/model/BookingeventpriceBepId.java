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
public class BookingeventpriceBepId implements Serializable {
    private static final long serialVersionUID = -3553832319112806717L;
    @NotNull
    @Column(name = "bep_booking", nullable = false)
    private UUID bepBooking;

    @NotNull
    @Column(name = "bep_bookingevent", nullable = false)
    private UUID bepBookingevent;

    @NotNull
    @Column(name = "bep_sequence", nullable = false)
    private Integer bepSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingeventpriceBepId entity = (BookingeventpriceBepId) o;
        return Objects.equals(this.bepBookingevent, entity.bepBookingevent) &&
                Objects.equals(this.bepBooking, entity.bepBooking) &&
                Objects.equals(this.bepSequence, entity.bepSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bepBookingevent, bepBooking, bepSequence);
    }

}