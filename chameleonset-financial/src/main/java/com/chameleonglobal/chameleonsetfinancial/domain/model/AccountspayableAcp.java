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
@Table(name = "accountspayable_acp")
public class AccountspayableAcp implements Serializable {
    @Id
    @Column(name = "acp_id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acp_from", nullable = false)
    private FinancialaccountFia acpFrom;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acp_to", nullable = false)
    private FinancialaccountFia acpTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "acp_type", nullable = false, length = 3)
    private String acpType;

    @Size(max = 3)
    @NotNull
    @Column(name = "acp_status", nullable = false, length = 3)
    private String acpStatus;

    @NotNull
    @Column(name = "acp_create", nullable = false)
    private LocalDateTime acpCreate;

    @NotNull
    @Column(name = "acp_duedate", nullable = false)
    private LocalDate acpDuedate;

    @Size(max = 3)
    @NotNull
    @Column(name = "acp_currency", nullable = false, length = 3)
    private String acpCurrency;

    @NotNull
    @Column(name = "acp_amount", nullable = false)
    private Double acpAmount;

    @Size(max = 50)
    @Column(name = "acp_commission_type", length = 50)
    private String acpCommissionType;

    @Column(name = "acp_notes", length = Integer.MAX_VALUE)
    private String acpNotes;

    @OneToMany(mappedBy = "apiAccountspayable", cascade = CascadeType.ALL)
    private Set<AccountspayableitemApi> accountspayableitemApis = new LinkedHashSet<>();

    @OneToMany(mappedBy = "aplAccountspayable", cascade = CascadeType.ALL)
    private Set<AccountspayablelogsApl> accountspayablelogsApls = new LinkedHashSet<>();

    @OneToMany(mappedBy = "appAccountspayable", cascade = CascadeType.ALL)
    private Set<AccountspayablepaymentApp> accountspayablepaymentApps = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public AccountspayableAcp(final UUID id) {
        this.id = id;
    }
}