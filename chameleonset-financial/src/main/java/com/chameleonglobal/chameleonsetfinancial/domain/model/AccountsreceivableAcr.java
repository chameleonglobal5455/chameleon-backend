package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "accountsreceivable_acr")
public class AccountsreceivableAcr implements Serializable {
    @Id
    @Column(name = "acr_id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acr_from", nullable = false)
    private FinancialaccountFia acrFrom;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acr_to", nullable = false)
    private FinancialaccountFia acrTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "acr_type", nullable = false, length = 3)
    private String acrType;

    @Size(max = 3)
    @NotNull
    @Column(name = "acr_status", nullable = false, length = 3)
    private String acrStatus;

    @NotNull
    @Column(name = "acr_create", nullable = false)
    private LocalDateTime acrCreate;

    @NotNull
    @Column(name = "acr_duedate", nullable = false)
    private LocalDate acrDuedate;

    @Size(max = 3)
    @NotNull
    @Column(name = "acr_currency", nullable = false, length = 3)
    private String acrCurrency;

    @NotNull
    @Column(name = "acr_amount", nullable = false)
    private Double acrAmount;

    @Size(max = 50)
    @Column(name = "acr_commission_type", length = 50)
    private String acrCommissionType;

    @Column(name = "acr_notes", length = Integer.MAX_VALUE)
    private String acrNotes;

    @OneToMany(mappedBy = "ariAccountsreceivable", cascade = CascadeType.ALL)
    private Set<AccountsreceivableinvoiceitemAri> accountsreceivableinvoiceitemAris = new LinkedHashSet<>();

    @OneToMany(mappedBy = "ariAccountsreceivable", cascade = CascadeType.ALL)
    private Set<AccountsreceivableitemAri> accountsreceivableitemAris = new LinkedHashSet<>();

    @OneToMany(mappedBy = "arlAccountsreceivable", cascade = CascadeType.ALL)
    private Set<AccountsreceivablelogsArl> accountsreceivablelogsArls = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public AccountsreceivableAcr(final UUID id) {
        this.id = id;
    }

}