package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "accountsreceivableitem_ari")
public class AccountsreceivableitemAri implements Serializable {
    @EmbeddedId
    private AccountsreceivableitemAriId id;

    @MapsId("ariAccountsreceivable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ari_accountsreceivable", nullable = false)
    private AccountsreceivableAcr ariAccountsreceivable;

    @Size(max = 3)
    @NotNull
    @Column(name = "ari_prodtype", nullable = false, length = 3)
    private String ariProdtype;

    @NotNull
    @Column(name = "ari_description", nullable = false, length = Integer.MAX_VALUE)
    private String ariDescription;

    @Column(name = "ari_booking")
    private UUID ariBooking;

    @Column(name = "ari_productid")
    private UUID ariProductid;

    @Column(name = "ari_prodsequence")
    private Integer ariProdsequence;

    @Size(max = 3)
    @NotNull
    @Column(name = "ari_currency", nullable = false, length = 3)
    private String ariCurrency;

    @NotNull
    @Column(name = "ari_amount", nullable = false)
    private Double ariAmount;

}