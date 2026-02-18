package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "accountsreceivableinvoiceitem_ari")
public class AccountsreceivableinvoiceitemAri implements Serializable {
    @EmbeddedId
    private AccountsreceivableinvoiceitemAriId id;

    @MapsId("ariAccountsreceivable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ari_accountsreceivable", nullable = false)
    private AccountsreceivableAcr ariAccountsreceivable;

    @MapsId("ariInvoice")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ari_invoice", nullable = false)
    private AccountsreceivableinvoiceAri ariInvoice;

    @ConstructorProperties({"id"})
    public AccountsreceivableinvoiceitemAri(final AccountsreceivableinvoiceitemAriId id) {
        this.id = id;
    }

}