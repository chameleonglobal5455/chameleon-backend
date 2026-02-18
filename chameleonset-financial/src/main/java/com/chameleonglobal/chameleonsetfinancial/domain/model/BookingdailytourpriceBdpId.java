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
public class BookingdailytourpriceBdpId implements Serializable {
    private static final long serialVersionUID = -2390374318620296966L;
    @NotNull
    @Column(name = "bdp_sequence", nullable = false)
    private Integer bdpSequence;

    @NotNull
    @Column(name = "bdp_booking", nullable = false)
    private UUID bdpBooking;

    @NotNull
    @Column(name = "bdp_dailytour", nullable = false)
    private UUID bdpDailytour;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingdailytourpriceBdpId entity = (BookingdailytourpriceBdpId) o;
        return Objects.equals(this.bdpDailytour, entity.bdpDailytour) &&
                Objects.equals(this.bdpBooking, entity.bdpBooking) &&
                Objects.equals(this.bdpSequence, entity.bdpSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bdpDailytour, bdpBooking, bdpSequence);
    }

}