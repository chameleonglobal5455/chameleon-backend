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
public class BookingeventBevId implements Serializable {
    private static final long serialVersionUID = 1281600907421170661L;

    @NotNull
    @Column(name = "bev_booking", nullable = false)
    private UUID bevBooking;

    @NotNull
    @Column(name = "bev_id", nullable = false)
    private UUID bevId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingeventBevId entity = (BookingeventBevId) o;
        return Objects.equals(this.bevId, entity.bevId) &&
                Objects.equals(this.bevBooking, entity.bevBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bevId, bevBooking);
    }

}