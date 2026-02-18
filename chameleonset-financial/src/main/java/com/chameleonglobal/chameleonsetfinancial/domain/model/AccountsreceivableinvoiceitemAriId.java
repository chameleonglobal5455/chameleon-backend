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
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class AccountsreceivableinvoiceitemAriId implements Serializable {
    private static final long serialVersionUID = 3667261834810304375L;
    @NotNull
    @Column(name = "ari_accountsreceivable", nullable = false)
    private UUID ariAccountsreceivable;

    @NotNull
    @Column(name = "ari_invoice", nullable = false)
    private UUID ariInvoice;

    @NotNull
    @Column(name = "ari_date", nullable = false)
    private LocalDate ariDate;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountsreceivableinvoiceitemAriId entity = (AccountsreceivableinvoiceitemAriId) o;
        return Objects.equals(this.ariInvoice, entity.ariInvoice) &&
                Objects.equals(this.ariAccountsreceivable, entity.ariAccountsreceivable) &&
                Objects.equals(this.ariDate, entity.ariDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ariInvoice, ariAccountsreceivable, ariDate);
    }

}