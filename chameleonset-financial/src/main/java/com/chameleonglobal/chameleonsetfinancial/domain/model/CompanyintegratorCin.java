package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "companyintegrator_cin")
public class CompanyintegratorCin {
    @Id
    @Column(name = "cin_uuid", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cin_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "cin_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @Size(max = 100)
    @NotNull
    @Column(name = "cin_supplierhubid", nullable = false, length = 100)
    private String cinSupplierhubid;

    @Size(max = 300)
    @NotNull
    @Column(name = "cin_name", nullable = false, length = 300)
    private String cinName;

    @NotNull
    @Column(name = "cin_enabled", nullable = false)
    private Boolean cinEnabled = false;

    @Size(max = 300)
    @Column(name = "cin_bookingemail", length = 300)
    private String cinBookingemail;

    @Size(max = 300)
    @Column(name = "cin_financialemail", length = 300)
    private String cinFinancialemail;

    @Size(max = 100)
    @Column(name = "cin_phone", length = 100)
    private String cinPhone;

    @OneToMany
    private Set<BookingdailytourBkd> bookingdailytourBkds = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingeventBev> bookingeventBevs = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingeventpriceBep> bookingeventpriceBeps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingeventpriceBep> bookingeventpriceBeps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingflightBfl> bookingflightBfls = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingflightpriceBfp> bookingflightpriceBfps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingflightpriceBfp> bookingflightpriceBfps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookinghotelBkh> bookinghotelBkhs = new LinkedHashSet<>();

    @OneToMany
    private Set<BookinghotelpriceBhp> bookinghotelpriceBhps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookinghotelpriceBhp> bookinghotelpriceBhps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingtransferBkt> bookingtransferBkts = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingtransferpriceBtp> bookingtransferpriceBtps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingtransferpriceBtp> bookingtransferpriceBtps1 = new LinkedHashSet<>();

    @OneToMany(mappedBy = "fiaIntegrator")
    private Set<FinancialaccountFia> financialaccountFias = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public CompanyintegratorCin(final UUID id) {
        this.id = id;
    }
}