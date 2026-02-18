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
public class BookingflightsegmentBfId implements Serializable {
    private static final long serialVersionUID = -2424386476997697058L;
    @NotNull
    @Column(name = "bfs_sequence", nullable = false)
    private Integer bfsSequence;

    @NotNull
    @Column(name = "bfs_flight", nullable = false)
    private UUID bfsFlight;

    @NotNull
    @Column(name = "bfs_booking", nullable = false)
    private UUID bfsBooking;

    @NotNull
    @Column(name = "bfs_segment", nullable = false)
    private Integer bfsSegment;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingflightsegmentBfId entity = (BookingflightsegmentBfId) o;
        return Objects.equals(this.bfsSegment, entity.bfsSegment) &&
                Objects.equals(this.bfsFlight, entity.bfsFlight) &&
                Objects.equals(this.bfsBooking, entity.bfsBooking) &&
                Objects.equals(this.bfsSequence, entity.bfsSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bfsSegment, bfsFlight, bfsBooking, bfsSequence);
    }

}