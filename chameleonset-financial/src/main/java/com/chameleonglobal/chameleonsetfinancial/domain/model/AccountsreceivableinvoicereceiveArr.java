package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "accountsreceivableinvoicereceive_arr")
public class AccountsreceivableinvoicereceiveArr {
    @EmbeddedId
    private AccountsreceivableinvoicereceiveArrId id;

    @MapsId("arrInvoice")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "arr_invoice", nullable = false)
    private AccountsreceivableinvoiceAri arrInvoice;

    @NotNull
    @Column(name = "arr_date", nullable = false)
    private LocalDate arrDate;

    @Size(max = 3)
    @NotNull
    @Column(name = "arr_type", nullable = false, length = 3)
    private String arrType;

    @Size(max = 3)
    @NotNull
    @Column(name = "arr_currency", nullable = false, length = 3)
    private String arrCurrency;

    @NotNull
    @Column(name = "arr_amount", nullable = false)
    private Double arrAmount;

    @Column(name = "arr_notes", length = Integer.MAX_VALUE)
    private String arrNotes;

    @OneToMany(mappedBy = "accountsreceivableinvoicereceiveArr")
    private Set<AccountsreceivableinvoicereceiveattachAra> accountsreceivableinvoicereceiveattachAras = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public AccountsreceivableinvoicereceiveArr(final AccountsreceivableinvoicereceiveArrId id) {
        this.id = id;
    }
}