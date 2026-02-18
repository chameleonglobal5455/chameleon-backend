package com.chameleonglobal.chameleonsetfinancial.domain.model;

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
public class AccountspayableattachApaId implements Serializable {
    private static final long serialVersionUID = 3969212321197230555L;
    @NotNull
    @Column(name = "apa_accountspayable", nullable = false)
    private UUID apaAccountspayable;

    @NotNull
    @Column(name = "apa_paymentid", nullable = false)
    private Integer apaPaymentid;

    @NotNull
    @Column(name = "apa_sequence", nullable = false)
    private Integer apaSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountspayableattachApaId entity = (AccountspayableattachApaId) o;
        return Objects.equals(this.apaSequence, entity.apaSequence) &&
                Objects.equals(this.apaPaymentid, entity.apaPaymentid) &&
                Objects.equals(this.apaAccountspayable, entity.apaAccountspayable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apaSequence, apaPaymentid, apaAccountspayable);
    }

}