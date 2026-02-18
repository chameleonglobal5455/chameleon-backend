package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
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

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bdp_companyfrom", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "bdp_companyfrom_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bdp_companyto", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "bdp_companyto_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom1;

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

    @Size(max = 3)
    @NotNull
    @Column(name = "bdp_currencysales", nullable = false, length = 3)
    private String bdpCurrencysales;

    @NotNull
    @Column(name = "bdp_sales", nullable = false)
    private Double bdpSales;

}