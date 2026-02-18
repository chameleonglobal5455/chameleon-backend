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
public class BookingtransferpriceBtpId implements Serializable {
    private static final long serialVersionUID = 7877941681838023886L;
    @NotNull
    @Column(name = "btp_booking", nullable = false)
    private UUID btpBooking;

    @NotNull
    @Column(name = "btp_transfer", nullable = false)
    private UUID btpTransfer;

    @NotNull
    @Column(name = "btp_sequence", nullable = false)
    private Integer btpSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        BookingtransferpriceBtpId entity = (BookingtransferpriceBtpId) o;
        return Objects.equals(this.btpSequence, entity.btpSequence) &&
                Objects.equals(this.btpBooking, entity.btpBooking) &&
                Objects.equals(this.btpTransfer, entity.btpTransfer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(btpSequence, btpBooking, btpTransfer);
    }

}