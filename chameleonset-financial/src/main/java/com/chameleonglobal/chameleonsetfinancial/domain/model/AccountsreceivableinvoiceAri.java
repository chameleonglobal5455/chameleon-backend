package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "accountsreceivableinvoice_ari")
public class AccountsreceivableinvoiceAri {
    @Id
    @Column(name = "ari_id", nullable = false)
    private UUID id;

    @Size(max = 100)
    @NotNull
    @Column(name = "ari_reference", nullable = false, length = 20)
    private String ariReference;

    @Size(max = 3)
    @NotNull
    @Column(name = "ari_status", nullable = false, length = 3)
    private String ariStatus;

    @NotNull
    @Column(name = "ari_create", nullable = false)
    private LocalDateTime ariCreate;

    @NotNull
    @Column(name = "ari_duedate", nullable = false)
    private LocalDate ariDuedate;

    @Column(name = "ari_sentdate")
    private LocalDateTime ariSentdate;

    @Size(max = 3)
    @NotNull
    @Column(name = "ari_currency", nullable = false, length = 3)
    private String ariCurrency;

    @NotNull
    @Column(name = "ari_total", nullable = false)
    private Double ariTotal;

    @NotNull
    @Column(name = "ari_discount", nullable = false)
    private Double ariDiscount;

    @NotNull
    @Column(name = "ari_vat", nullable = false)
    private Double ariVat;

    @Column(name = "ari_notes", length = Integer.MAX_VALUE)
    private String ariNotes;

    @OneToMany(mappedBy = "ariInvoice")
    private Set<AccountsreceivableinvoiceitemAri> accountsreceivableinvoiceitemAris = new LinkedHashSet<>();

    @OneToMany(mappedBy = "arrInvoice")
    private Set<AccountsreceivableinvoicereceiveArr> accountsreceivableinvoicereceiveArrs = new LinkedHashSet<>();

}