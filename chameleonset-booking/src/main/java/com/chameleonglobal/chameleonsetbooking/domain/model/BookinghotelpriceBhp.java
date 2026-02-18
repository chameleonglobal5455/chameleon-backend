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
@Table(name = "bookinghotelprice_bhp")
public class BookinghotelpriceBhp {
    @EmbeddedId
    private BookinghotelpriceBhpId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bhp_hotel", referencedColumnName = "bkh_id", nullable = false),
            @JoinColumn(name = "bhp_booking", referencedColumnName = "bkh_booking", nullable = false)
    })
    private BookinghotelBkh bookinghotelBkh;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bhp_companyfrom", referencedColumnName = "com_id"),
            @JoinColumn(name = "bhp_company_sequencefrom", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bhp_integratorfrom")
    private CompanyintegratorCin bhpIntegratorfrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bhp_user_companyfrom", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bhp_user_company_sequencefrom", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bhp_userfrom", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bhp_companyto", referencedColumnName = "com_id"),
            @JoinColumn(name = "bhp_companyto_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bhp_integratorto")
    private CompanyintegratorCin bhpIntegratorto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "bhp_user_companyto", referencedColumnName = "cou_company"),
            @JoinColumn(name = "bhp_user_company_sequenceto", referencedColumnName = "cou_company_seq"),
            @JoinColumn(name = "bhp_userto", referencedColumnName = "cou_id")
    })
    private CompanyuserCou companyuserCouTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "bhp_currency_net", nullable = false, length = 3)
    private String bhpCurrencyNet;

    @NotNull
    @Column(name = "bhp_net", nullable = false)
    private Double bhpNet;

    @NotNull
    @Column(name = "bhp_rate", nullable = false)
    private Double bhpRate;

    @NotNull
    @Column(name = "bhp_mkp_type", nullable = false, length = Integer.MAX_VALUE)
    private String bhpMkpType;

    @NotNull
    @Column(name = "bhp_mkp_value", nullable = false)
    private Double bhpMkpValue;

    @NotNull
    @Column(name = "bhp_mkp_calculated", nullable = false)
    private Double bhpMkpCalculated;

    @NotNull
    @Column(name = "bhp_comm_type", nullable = false, length = Integer.MAX_VALUE)
    private String bhpCommType;

    @NotNull
    @Column(name = "bhp_comm_value", nullable = false)
    private Double bhpCommValue;

    @NotNull
    @Column(name = "bhp_comm_calculated", nullable = false)
    private Double bhpCommCalculated;

    @Size(max = 3)
    @NotNull
    @Column(name = "bhp_currencysales", nullable = false, length = 3)
    private String bhpCurrencysales;

    @NotNull
    @Column(name = "bhp_sales", nullable = false)
    private Double bhpSales;

    @ConstructorProperties({"id"})
    public BookinghotelpriceBhp(final BookinghotelpriceBhpId id) {
        this.id = id;
    }

}