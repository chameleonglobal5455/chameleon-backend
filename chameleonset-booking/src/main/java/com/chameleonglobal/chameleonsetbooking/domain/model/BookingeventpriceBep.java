package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookingeventprice_bep")
public class BookingeventpriceBep {
    @EmbeddedId
    private BookingeventpriceBepId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bep_bookingevent", referencedColumnName = "bev_id", nullable = false),
            @JoinColumn(name = "bep_booking", referencedColumnName = "bev_booking", nullable = false)
    })
    private BookingeventBev bookingeventBev;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bep_companyfrom", referencedColumnName = "com_id"),
            @JoinColumn(name = "bep_company_sequencefrom", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bep_integratorfrom")
    private CompanyintegratorCin bepIntegratorfrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bep_user_companyfrom", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bep_user_company_sequencefrom", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bep_userfrom", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bep_companyto", referencedColumnName = "com_id"),
            @JoinColumn(name = "bep_companyto_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bep_integratorto")
    private CompanyintegratorCin bepIntegratorto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bep_user_companyto", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bep_user_company_sequenceto", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bep_userto", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "bep_currencynet", nullable = false, length = 3)
    private String bepCurrencynet;

    @NotNull
    @Column(name = "bep_net", nullable = false)
    private Double bepNet;

    @NotNull
    @Column(name = "bep_rate", nullable = false)
    private Double bepRate;

    @NotNull
    @Column(name = "bep_mkp_type", nullable = false, length = Integer.MAX_VALUE)
    private String bepMkpType;

    @NotNull
    @Column(name = "bep_mkp_value", nullable = false)
    private Double bepMkpValue;

    @NotNull
    @Column(name = "bep_mkp_calculated", nullable = false)
    private Double bepMkpCalculated;

    @NotNull
    @Column(name = "bep_comm_type", nullable = false, length = Integer.MAX_VALUE)
    private String bepCommType;

    @NotNull
    @Column(name = "bep_comm_value", nullable = false)
    private Double bepCommValue;

    @NotNull
    @Column(name = "bep_comm_calculated", nullable = false)
    private Double bepCommCalculated;

    @Size(max = 3)
    @NotNull
    @Column(name = "bep_currencysales", nullable = false, length = 3)
    private String bepCurrencysales;

    @NotNull
    @Column(name = "bep_sales", nullable = false)
    private Double bepSales;

    @ConstructorProperties({"id"})
    public BookingeventpriceBep(final BookingeventpriceBepId id) {
        this.id = id;
    }

}