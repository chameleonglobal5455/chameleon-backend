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
public class BookingtransferBktId implements Serializable {
    private static final long serialVersionUID = 4484557643064856178L;
    @NotNull
    @Column(name = "bkt_transfer", nullable = false)
    private UUID bktTransfer;

    @NotNull
    @Column(name = "bkt_booking", nullable = false)
    private UUID bktBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingtransferBktId entity = (BookingtransferBktId) o;
        return Objects.equals(this.bktTransfer, entity.bktTransfer) &&
                Objects.equals(this.bktBooking, entity.bktBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bktTransfer, bktBooking);
    }

}