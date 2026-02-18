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
public class BookingtransferguestBtgId implements Serializable {
    private static final long serialVersionUID = 5347754115534669537L;
    @NotNull
    @Column(name = "btg_sequence", nullable = false)
    private Integer btgSequence;

    @NotNull
    @Column(name = "btg_transfer", nullable = false)
    private UUID btgTransfer;

    @NotNull
    @Column(name = "btg_booking", nullable = false)
    private UUID btgBooking;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingtransferguestBtgId entity = (BookingtransferguestBtgId) o;
        return Objects.equals(this.btgSequence, entity.btgSequence) &&
                Objects.equals(this.btgBooking, entity.btgBooking) &&
                Objects.equals(this.btgTransfer, entity.btgTransfer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(btgSequence, btgBooking, btgTransfer);
    }

}