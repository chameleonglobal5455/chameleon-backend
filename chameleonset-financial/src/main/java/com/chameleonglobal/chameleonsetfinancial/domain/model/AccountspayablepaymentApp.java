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
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "accountspayablepayment_app")
public class AccountspayablepaymentApp implements Serializable {
    @EmbeddedId
    private AccountspayablepaymentAppId id;

    @MapsId("appAccountspayable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "app_accountspayable", nullable = false)
    private AccountspayableAcp appAccountspayable;

    @NotNull
    @Column(name = "app_create", nullable = false)
    private LocalDate appCreate;

    @NotNull
    @Column(name = "app_duedate", nullable = false)
    private LocalDate appDuedate;

    @Size(max = 3)
    @NotNull
    @Column(name = "app_type", nullable = false, length = 3)
    private String appType;

    @Size(max = 3)
    @NotNull
    @Column(name = "app_status", nullable = false, length = 3)
    private String appStatus;

    @Size(max = 3)
    @NotNull
    @Column(name = "app_currency", nullable = false, length = 3)
    private String appCurrency;

    @NotNull
    @Column(name = "app_amount", nullable = false)
    private Double appAmount;

    @Size(max = 100)
    @Column(name = "app_invoice", length = 100)
    private String appInvoice;

    @Column(name = "app_description", length = Integer.MAX_VALUE)
    private String appDescription;

    @OneToMany(mappedBy = "accountspayablepaymentApp", cascade = CascadeType.ALL)
    private Set<AccountspayableattachApa> accountspayableattachApas = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public AccountspayablepaymentApp(final AccountspayablepaymentAppId id) {
        this.id = id;
    }

}