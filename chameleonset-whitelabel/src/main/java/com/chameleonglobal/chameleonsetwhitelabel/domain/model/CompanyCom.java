package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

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

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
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

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "com_city", nullable = false)
    private CityCit comCity;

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

    @OneToMany(mappedBy = "companyCom")
    private Set<CompanyotherCot> companyotherCots = new LinkedHashSet<>();

    @OneToMany(mappedBy = "companyCom")
    private Set<WlparamsWlp> wlparamsWlps = new LinkedHashSet<>();

    @OneToMany(mappedBy = "companyCom")
    private Set<WlparamssearchboxbgWsb> wlparamssearchboxbgWsbs = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public CompanyCom(final CompanyComId id) {
        this.id = id;
    }
}