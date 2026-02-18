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
@Table(name = "financialaccount_fia")
public class FinancialaccountFia {
    @Id
    @Column(name = "fia_id", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "fia_company", referencedColumnName = "com_id"),
            @JoinColumn(name = "fia_company_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyCom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fia_integrator")
    private CompanyintegratorCin fiaIntegrator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "fia_user_company", referencedColumnName = "cou_company"),
            @JoinColumn(name = "fia_user_company_sequence", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "fia_user", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCou;

    @Size(max = 3)
    @NotNull
    @Column(name = "fia_type", nullable = false, length = 3)
    private String fiaType;

    @Size(max = 300)
    @NotNull
    @Column(name = "fia_name", nullable = false, length = 300)
    private String fiaName;

    @Size(max = 300)
    @Column(name = "fia_contactname", nullable = false, length = 300)
    private String fiaContactname;

    @Size(max = 200)
    @Column(name = "fia_email", nullable = false, length = 200)
    private String fiaEmail;

    @Size(max = 100)
    @Column(name = "fia_phone", length = 100)
    private String fiaPhone;

    @NotNull
    @Column(name = "fia_create", nullable = false)
    private LocalDate fiaCreate;

    @NotNull
    @Column(name = "fia_enabled", nullable = false)
    private Boolean fiaEnabled = false;

    @Column(name = "fia_notes", length = Integer.MAX_VALUE)
    private String fiaNotes;

    @OneToMany(mappedBy = "acpFrom")
    private Set<AccountspayableAcp> accountspayableAcps = new LinkedHashSet<>();

    @OneToMany(mappedBy = "acpTo")
    private Set<AccountspayableAcp> accountspayableAcps1 = new LinkedHashSet<>();

    @OneToMany(mappedBy = "acrFrom")
    private Set<AccountsreceivableAcr> accountsreceivableAcrs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "acrTo")
    private Set<AccountsreceivableAcr> accountsreceivableAcrs1 = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public FinancialaccountFia(final UUID id) {
        this.id = id;
    }

}