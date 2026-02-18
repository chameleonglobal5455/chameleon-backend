package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.beans.ConstructorProperties;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "company_com")
public class CompanyCom {
    @EmbeddedId
    private CompanyComId id;

    @Size(max = 300)
    @NotNull
    @Column(name = "com_name", nullable = false, length = 300)
    private String comName;

    @Size(max = 3)
    @NotNull
    @Column(name = "com_type", nullable = false, length = 3)
    private String comType;

    @Size(max = 500)
    @NotNull
    @Column(name = "com_logoheader", nullable = false, length = 500)
    private String comLogoheader;

    @Size(max = 500)
    @NotNull
    @Column(name = "com_logofooter", nullable = false, length = 500)
    private String comLogofooter;

    @Size(max = 200)
    @NotNull
    @Column(name = "com_address1", nullable = false, length = 200)
    private String comAddress1;

    @Size(max = 200)
    @Column(name = "com_address2", length = 200)
    private String comAddress2;

    @Size(max = 50)
    @NotNull
    @Column(name = "com_postalcode", nullable = false, length = 50)
    private String comPostalcode;

    @NotNull
    @Column(name = "com_latitude", nullable = false)
    private Double comLatitude;

    @NotNull
    @Column(name = "com_longitude", nullable = false)
    private Double comLongitude;

    @Size(max = 100)
    @NotNull
    @Column(name = "com_phone", nullable = false, length = 100)
    private String comPhone;

    @Size(max = 200)
    @NotNull
    @Column(name = "com_email", nullable = false, length = 200)
    private String comEmail;

    @Size(max = 200)
    @Column(name = "com_officehours", length = 200)
    private String comOfficehours;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "com_default_for_b2c", nullable = false)
    private Boolean comDefaultForB2c = false;

    @Size(max = 500)
    @Column(name = "com_facebook", length = 500)
    private String comFacebook;

    @Size(max = 500)
    @Column(name = "com_instagram", length = 500)
    private String comInstagram;

    @Size(max = 500)
    @Column(name = "com_x", length = 500)
    private String comX;

    @Size(max = 500)
    @Column(name = "com_tiktok", length = 500)
    private String comTiktok;

    @Size(max = 500)
    @Column(name = "com_youtube", length = 500)
    private String comYoutube;

    @NotNull
    @Column(name = "com_mkp_ticket_type", nullable = false, length = Integer.MAX_VALUE)
    private String comMkpTicketType;

    @NotNull
    @Column(name = "com_mkp_ticket_value", nullable = false)
    private BigDecimal comMkpTicketValue;

    @NotNull
    @Column(name = "com_mkp_flight_type", nullable = false, length = Integer.MAX_VALUE)
    private String comMkpFlightType;

    @NotNull
    @Column(name = "com_mkp_flight_value", nullable = false)
    private BigDecimal comMkpFlightValue;

    @NotNull
    @Column(name = "com_mkp_tour_type", nullable = false, length = Integer.MAX_VALUE)
    private String comMkpTourType;

    @NotNull
    @Column(name = "com_mkp_tour_value", nullable = false)
    private BigDecimal comMkpTourValue;

    @NotNull
    @Column(name = "com_mkp_transfer_type", nullable = false, length = Integer.MAX_VALUE)
    private String comMkpTransferType;

    @NotNull
    @Column(name = "com_mkp_transfer_value", nullable = false)
    private BigDecimal comMkpTransferValue;

    @NotNull
    @Column(name = "com_mkp_hotel_type", nullable = false, length = Integer.MAX_VALUE)
    private String comMkpHotelType;

    @NotNull
    @Column(name = "com_mkp_hotel_value", nullable = false)
    private BigDecimal comMkpHotelValue;

    @Size(max = 3)
    @NotNull
    @Column(name = "com_paymenttype", nullable = false, length = 3)
    private String comPaymenttype;

    @NotNull
    @Column(name = "com_enabled", nullable = false)
    private Boolean comEnabled = false;

    @NotNull
    @Column(name = "com_registration", nullable = false)
    private LocalDate comRegistration;

    @NotNull
    @Column(name = "com_lastupdate", nullable = false)
    private LocalDate comLastupdate;

    @Size(max = 300)
    @Column(name = "com_domainname", length = 300)
    private String comDomainname;

    @Size(max = 50)
    @Column(name = "com_integrationkey", length = 50)
    private String comIntegrationkey;

    @Size(max = 3)
    @NotNull
    @Column(name = "con_sales_currency", nullable = false, length = 3)
    private String conSalesCurrency;

    @NotNull
    @Column(name = "com_comm_ticket_type", nullable = false, length = Integer.MAX_VALUE)
    private String comCommTicketType;

    @NotNull
    @Column(name = "com_comm_ticket_value", nullable = false)
    private BigDecimal comCommTicketValue;

    @NotNull
    @Column(name = "com_comm_flight_type", nullable = false, length = Integer.MAX_VALUE)
    private String comCommFlightType;

    @NotNull
    @Column(name = "com_comm_flight_value", nullable = false)
    private BigDecimal comCommFlightValue;

    @NotNull
    @Column(name = "com_comm_tour_type", nullable = false, length = Integer.MAX_VALUE)
    private String comCommTourType;

    @NotNull
    @Column(name = "com_comm_tour_value", nullable = false)
    private BigDecimal comCommTourValue;

    @NotNull
    @Column(name = "com_comm_transfer_type", nullable = false, length = Integer.MAX_VALUE)
    private String comCommTransferType;

    @NotNull
    @Column(name = "com_comm_transfer_value", nullable = false)
    private BigDecimal comCommTransferValue;

    @NotNull
    @Column(name = "com_comm_hotel_type", nullable = false, length = Integer.MAX_VALUE)
    private String comCommHotelType;

    @NotNull
    @Column(name = "com_comm_hotel_value", nullable = false)
    private BigDecimal comCommHotelValue;

    @Column(name = "com_mkp_b2c_ticket_type", length = Integer.MAX_VALUE)
    private String comMkpB2cTicketType;

    @Column(name = "com_mkp_b2c_ticket_value")
    private BigDecimal comMkpB2cTicketValue;

    @Column(name = "com_mkp_b2c_flight_type", length = Integer.MAX_VALUE)
    private String comMkpB2cFlightType;

    @Column(name = "com_mkp_b2c_flight_value")
    private BigDecimal comMkpB2cFlightValue;

    @Column(name = "com_mkp_b2c_tour_type", length = Integer.MAX_VALUE)
    private String comMkpB2cTourType;

    @Column(name = "com_mkp_b2c_tour_value")
    private BigDecimal comMkpB2cTourValue;

    @Column(name = "com_mkp_b2c_transfer_type", length = Integer.MAX_VALUE)
    private String comMkpB2cTransferType;

    @Column(name = "com_mkp_b2c_transfer_value")
    private BigDecimal comMkpB2cTransferValue;

    @Column(name = "com_mkp_b2c_hotel_type", length = Integer.MAX_VALUE)
    private String comMkpB2cHotelType;

    @Column(name = "com_mkp_b2c_hotel_value")
    private BigDecimal comMkpB2cHotelValue;

    @Size(max = 15)
    @Column(name = "com_paymentgateway", length = 15)
    private String comPaymentgateway;

    @OneToMany
    private Set<BookingdailytourpriceBdp> bookingdailytourpriceBdps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingdailytourpriceBdp> bookingdailytourpriceBdps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingeventpriceBep> bookingeventpriceBeps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingeventpriceBep> bookingeventpriceBeps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingflightpriceBfp> bookingflightpriceBfps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingflightpriceBfp> bookingflightpriceBfps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookinghotelpriceBhp> bookinghotelpriceBhps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookinghotelpriceBhp> bookinghotelpriceBhps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingtransferpriceBtp> bookingtransferpriceBtps = new LinkedHashSet<>();

    @OneToMany
    private Set<BookingtransferpriceBtp> bookingtransferpriceBtps1 = new LinkedHashSet<>();

    @OneToMany
    private Set<CompanyintegratorCin> companyintegratorCins = new LinkedHashSet<>();

    @OneToMany
    private Set<CompanyuserCou> companyuserCous = new LinkedHashSet<>();

    @OneToMany(mappedBy = "companyCom")
    private Set<FinancialaccountFia> financialaccountFias = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public CompanyCom(final CompanyComId id) {
        this.id = id;
    }
}