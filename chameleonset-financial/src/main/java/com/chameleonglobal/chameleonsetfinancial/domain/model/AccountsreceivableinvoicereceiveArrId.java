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
public class AccountsreceivableinvoicereceiveArrId implements Serializable {
    private static final long serialVersionUID = 4710874700898474419L;
    @NotNull
    @Column(name = "arr_invoice", nullable = false)
    private UUID arrInvoice;

    @NotNull
    @Column(name = "arr_sequence", nullable = false)
    private Integer arrSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountsreceivableinvoicereceiveArrId entity = (AccountsreceivableinvoicereceiveArrId) o;
        return Objects.equals(this.arrSequence, entity.arrSequence) &&
                Objects.equals(this.arrInvoice, entity.arrInvoice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(arrSequence, arrInvoice);
    }

}