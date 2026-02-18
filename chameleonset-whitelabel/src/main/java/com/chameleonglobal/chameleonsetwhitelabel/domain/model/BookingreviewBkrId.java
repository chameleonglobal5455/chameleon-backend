package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class BookingreviewBkrId implements Serializable {
    private static final long serialVersionUID = 4604120829485763118L;
    @NotNull
    @Column(name = "bkr_sequence", nullable = false)
    private Integer bkrSequence;

    @NotNull
    @Column(name = "bkr_bookingid", nullable = false)
    private UUID bkrBookingid;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingreviewBkrId entity = (BookingreviewBkrId) o;
        return Objects.equals(this.bkrBookingid, entity.bkrBookingid) &&
                Objects.equals(this.bkrSequence, entity.bkrSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bkrBookingid, bkrSequence);
    }

}