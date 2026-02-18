package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NotNull
@Table(name = "accountsreceivableinvoicereceiveattach_ara")
public class AccountsreceivableinvoicereceiveattachAra {
    @EmbeddedId
    private AccountsreceivableinvoicereceiveattachAraId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "ara_receive", referencedColumnName = "arr_sequence", nullable = false),
            @JoinColumn(name = "ara_invoice", referencedColumnName = "arr_invoice", nullable = false)
    })
    private AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr;

    @NotNull
    @Column(name = "ara_date", nullable = false)
    private LocalDate araDate;

    @Size(max = 500)
    @NotNull
    @Column(name = "ara_attachpath", nullable = false, length = 500)
    private String araAttachpath;

    @ConstructorProperties({"id"})
    public AccountsreceivableinvoicereceiveattachAra(final AccountsreceivableinvoicereceiveattachAraId id) {
        this.id = id;
    }

}