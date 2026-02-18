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
@Table(name = "bookingdailytourprice_bdp")
public class BookingdailytourpriceBdp {
    @EmbeddedId
    private BookingdailytourpriceBdpId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bdp_dailytour", referencedColumnName = "bkd_id", nullable = false),
            @JoinColumn(name = "bdp_booking", referencedColumnName = "bkd_booking", nullable = false)
    })
    private BookingdailytourBkd bookingdailytourBkd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bdp_companyfrom", referencedColumnName = "com_id"),
            @JoinColumn(name = "bdp_company_sequencefrom", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bdp_integratorfrom")
    private CompanyintegratorCin bdpIntegratorfrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bdp_user_companyfrom", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bdp_user_company_sequencefrom", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bdp_userfrom", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bdp_companyto", referencedColumnName = "com_id"),
            @JoinColumn(name = "bdp_companyto_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bdp_integratorto")
    private CompanyintegratorCin bdpIntegratorto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bdp_user_companyto", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bdp_user_company_sequenceto", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bdp_userto", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "bdp_currency_net", nullable = false, length = 3)
    private String bdpCurrencyNet;

    @NotNull
    @Column(name = "bdp_net", nullable = false)
    private Double bdpNet;

    @NotNull
    @Column(name = "bdp_rate", nullable = false)
    private Double bdpRate;

    @NotNull
    @Column(name = "bdp_mkp_type", nullable = false, length = Integer.MAX_VALUE)
    private String bdpMkpType;

    @NotNull
    @Column(name = "bdp_mkp_value", nullable = false)
    private Double bdpMkpValue;

    @NotNull
    @Column(name = "bdp_mkp_calculated", nullable = false)
    private Double bdpMkpCalculated;

    @NotNull
    @Column(name = "bdp_comm_type", nullable = false, length = Integer.MAX_VALUE)
    private String bdpCommType;

    @NotNull
    @Column(name = "bdp_comm_value", nullable = false)
    private Double bdpCommValue;

    @NotNull
    @Column(name = "bdp_comm_calculated", nullable = false)
    private Double bdpCommCalculated;

    @Size(max = 3)
    @NotNull
    @Column(name = "bdp_currencysales", nullable = false, length = 3)
    private String bdpCurrencysales;

    @NotNull
    @Column(name = "bdp_sales", nullable = false)
    private Double bdpSales;

    @ConstructorProperties({"id"})
    public BookingdailytourpriceBdp(final BookingdailytourpriceBdpId id) {
        this.id = id;
    }

}