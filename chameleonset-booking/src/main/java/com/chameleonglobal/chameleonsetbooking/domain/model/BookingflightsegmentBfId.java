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
public class BookingflightsegmentBfId implements Serializable {
    private static final long serialVersionUID = 6692673107506308310L;
    @NotNull
    @Column(name = "bfs_booking", nullable = false)
    private UUID bfsBooking;

    @NotNull
    @Column(name = "bfs_flight", nullable = false)
    private UUID bfsFlight;

    @NotNull
    @Column(name = "bfs_segment", nullable = false)
    private Integer bfsSegment;

    @NotNull
    @Column(name = "bfs_sequence", nullable = false)
    private Integer bfsSequence;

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