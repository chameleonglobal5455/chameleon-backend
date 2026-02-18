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
public class AccountsreceivableinvoicereceiveattachAraId implements Serializable {
    private static final long serialVersionUID = 3287949895815724857L;
    @NotNull
    @Column(name = "ara_invoice", nullable = false)
    private UUID araInvoice;

    @NotNull
    @Column(name = "ara_receive", nullable = false)
    private Integer araReceive;

    @NotNull
    @Column(name = "ara_sequence", nullable = false)
    private Integer araSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountsreceivableinvoicereceiveattachAraId entity = (AccountsreceivableinvoicereceiveattachAraId) o;
        return Objects.equals(this.araInvoice, entity.araInvoice) &&
                Objects.equals(this.araSequence, entity.araSequence) &&
                Objects.equals(this.araReceive, entity.araReceive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(araInvoice, araSequence, araReceive);
    }

}