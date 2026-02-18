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
@Table(name = "bookingflightprice_bfp")
public class BookingflightpriceBfp {
    @EmbeddedId
    private BookingflightpriceBfpId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bfp_flight", referencedColumnName = "bfl_id", nullable = false),
            @JoinColumn(name = "bfp_booking", referencedColumnName = "bfl_booking", nullable = false)
    })
    private BookingflightBfl bookingflightBfl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bfp_companyfrom", referencedColumnName = "com_id"),
            @JoinColumn(name = "bfp_company_sequencefrom", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bfp_integratorfrom")
    private CompanyintegratorCin bfpIntegratorfrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bfp_user_companyfrom", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bfp_user_company_sequencefrom", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bfp_userfrom", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bfp_companyto", referencedColumnName = "com_id"),
            @JoinColumn(name = "bfp_companyto_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bfp_integratorto")
    private CompanyintegratorCin bfpIntegratorto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bfp_user_companyto", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bfp_user_company_sequenceto", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bfp_userto", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfp_currency_net", nullable = false, length = 3)
    private String bfpCurrencyNet;

    @NotNull
    @Column(name = "bfp_net", nullable = false)
    private Double bfpNet;

    @NotNull
    @Column(name = "bfp_rate", nullable = false)
    private Double bfpRate;

    @NotNull
    @Column(name = "bfp_mkp_type", nullable = false, length = Integer.MAX_VALUE)
    private String bfpMkpType;

    @NotNull
    @Column(name = "bfp_mkp_value", nullable = false)
    private Double bfpMkpValue;

    @NotNull
    @Column(name = "bfp_mkp_calculated", nullable = false)
    private Double bfpMkpCalculated;

    @NotNull
    @Column(name = "bfp_comm_type", nullable = false, length = Integer.MAX_VALUE)
    private String bfpCommType;

    @NotNull
    @Column(name = "bfp_comm_value", nullable = false)
    private Double bfpCommValue;

    @NotNull
    @Column(name = "bfp_comm_calculated", nullable = false)
    private Double bfpCommCalculated;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfp_currencysales", nullable = false, length = 3)
    private String bfpCurrencysales;

    @NotNull
    @Column(name = "bfp_sales", nullable = false)
    private Double bfpSales;

    @ConstructorProperties({"id"})
    public BookingflightpriceBfp(final BookingflightpriceBfpId id) {
        this.id = id;
    }

}