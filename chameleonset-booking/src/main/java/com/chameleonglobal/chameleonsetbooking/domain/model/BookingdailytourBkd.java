package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "bookingdailytour_bkd")
public class BookingdailytourBkd {
    @EmbeddedId
    private BookingdailytourBkdId id;

    @MapsId("bkdBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkd_booking", nullable = false)
    private BookingBok bkdBooking;

    @NotNull
    @Column(name = "bkd_sequence", nullable = false)
    private Integer bkdSequence;

    @NotNull
    @Column(name = "bkd_create", nullable = false)
    private LocalDate bkdCreate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkd_integrator", nullable = false)
    private CompanyintegratorCin bkdIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "bkd_integrator_order", nullable = false, length = 100)
    private String bkdIntegratorOrder;

    @Size(max = 100)
    @NotNull
    @Column(name = "bkd_code", nullable = false, length = 100)
    private String bkdCode;

    @Size(max = 400)
    @NotNull
    @Column(name = "bkd_name", nullable = false, length = 400)
    private String bkdName;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkd_status", nullable = false, length = 3)
    private String bkdStatus;

    @NotNull
    @Column(name = "bkd_date", nullable = false)
    private LocalDate bkdDate;

    @Size(max = 300)
    @Column(name = "bkd_language", length = 300)
    private String bkdLanguage;

    @Size(max = 1)
    @NotNull
    @Column(name = "bkd_durationtype", nullable = false, length = 1)
    private String bkdDurationtype;

    @NotNull
    @Column(name = "bkd_durationvalue", nullable = false)
    private Integer bkdDurationvalue;

    @Size(max = 300)
    @Column(name = "bkd_modality", length = 300)
    private String bkdModality;

    @Column(name = "bkd_modalitydescription", length = Integer.MAX_VALUE)
    private String bkdModalitydescription;

    @Column(name = "bkd_note", length = Integer.MAX_VALUE)
    private String bkdNote;

    @Column(name = "bkd_comment", length = Integer.MAX_VALUE)
    private String bkdComment;

    @Column(name = "bkd_program", length = Integer.MAX_VALUE)
    private String bkdProgram;

    @Column(name = "bkd_pricesincludes", length = Integer.MAX_VALUE)
    private String bkdPricesincludes;

    @Column(name = "bkd_pricesnoincludes", length = Integer.MAX_VALUE)
    private String bkdPricesnoincludes;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkd_currency", nullable = false, length = 3)
    private String bkdCurrency;

    @NotNull
    @Column(name = "bkd_amount", nullable = false)
    private Double bkdAmount;

    @NotNull
    @Column(name = "bkd_requestapi", nullable = false, length = Integer.MAX_VALUE)
    private String bkdRequestapi;

    @NotNull
    @Column(name = "bkd_responseapi", nullable = false, length = Integer.MAX_VALUE)
    private String bkdResponseapi;

    @OneToMany(mappedBy = "bookingdailytourBkd", cascade = CascadeType.ALL)
    private Set<BookingdailytourguestBdg> bookingdailytourguestBdgs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingdailytourBkd", cascade = CascadeType.ALL)
    private Set<BookingdailytourpriceBdp> bookingdailytourpriceBdps = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookingdailytourBkd(final BookingdailytourBkdId id) {
        this.id = id;
    }

    public BookingdailytourBkd() {
        
    }
}