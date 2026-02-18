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
public class BookinghotelpriceBhpId implements Serializable {
    private static final long serialVersionUID = 5131971213153723151L;
    @NotNull
    @Column(name = "bhp_booking", nullable = false)
    private UUID bhpBooking;

    @NotNull
    @Column(name = "bhp_hotel", nullable = false)
    private UUID bhpHotel;

    @NotNull
    @Column(name = "bhp_sequence", nullable = false)
    private Integer bhpSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookinghotelpriceBhpId entity = (BookinghotelpriceBhpId) o;
        return Objects.equals(this.bhpSequence, entity.bhpSequence) &&
                Objects.equals(this.bhpHotel, entity.bhpHotel) &&
                Objects.equals(this.bhpBooking, entity.bhpBooking);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bhpSequence, bhpHotel, bhpBooking);
    }

}