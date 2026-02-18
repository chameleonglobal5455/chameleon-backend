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
@Table(name = "bookingtransferprice_btp")
public class BookingtransferpriceBtp {
    @EmbeddedId
    private BookingtransferpriceBtpId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "btp_transfer", referencedColumnName = "bkt_transfer", nullable = false),
            @JoinColumn(name = "btp_booking", referencedColumnName = "bkt_booking", nullable = false)
    })
    private BookingtransferBkt bookingtransferBkt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "btp_companyfrom", referencedColumnName = "com_id"),
            @JoinColumn(name = "btp_company_sequencefrom", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "btp_integratorfrom")
    private CompanyintegratorCin btpIntegratorfrom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "btp_user_companyfrom", referencedColumnName = "cou_company", nullable = false),
            @JoinColumn(name = "btp_user_company_sequencefrom", referencedColumnName = "cou_company_seq", nullable = false),
            @JoinColumn(name = "btp_userfrom", referencedColumnName = "cou_id", nullable = false)
    })
    private CompanyuserCou companyuserCouFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "btp_companyto", referencedColumnName = "com_id"),
            @JoinColumn(name = "btp_companyto_sequence", referencedColumnName = "com_sequence")
    })
    private CompanyCom companyComTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "btp_integratorto")
    private CompanyintegratorCin btpIntegratorto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "btp_user_companyto", referencedColumnName = "cou_company", nullable = false),
            @JoinColumn(name = "btp_user_company_sequenceto", referencedColumnName = "cou_company_seq", nullable = false),
            @JoinColumn(name = "btp_userto", referencedColumnName = "cou_id", nullable = false)
    })
    private CompanyuserCou companyuserCouTo;

    @Size(max = 3)
    @NotNull
    @Column(name = "btp_currency_net", nullable = false, length = 3)
    private String btpCurrencyNet;

    @NotNull
    @Column(name = "btp_net", nullable = false)
    private Double btpNet;

    @NotNull
    @Column(name = "btp_rate", nullable = false)
    private Double btpRate;

    @NotNull
    @Column(name = "btp_mkp_type", nullable = false, length = Integer.MAX_VALUE)
    private String btpMkpType;

    @NotNull
    @Column(name = "btp_mkp_value", nullable = false)
    private Double btpMkpValue;

    @NotNull
    @Column(name = "btp_mkp_calculated", nullable = false)
    private Double btpMkpCalculated;

    @NotNull
    @Column(name = "btp_comm_type", nullable = false, length = Integer.MAX_VALUE)
    private String btpCommType;

    @NotNull
    @Column(name = "btp_comm_value", nullable = false)
    private Double btpCommValue;

    @NotNull
    @Column(name = "btp_comm_calculated", nullable = false)
    private Double btpCommCalculated;

    @Size(max = 3)
    @NotNull
    @Column(name = "btp_currencysales", nullable = false, length = 3)
    private String btpCurrencysales;

    @NotNull
    @Column(name = "btp_sales", nullable = false)
    private Double btpSales;

    @ConstructorProperties({"id"})
    public BookingtransferpriceBtp(final BookingtransferpriceBtpId id) {
        this.id = id;
    }

}