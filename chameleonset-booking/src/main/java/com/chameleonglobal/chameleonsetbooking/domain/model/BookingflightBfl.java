package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookingflight_bfl")
public class BookingflightBfl {
    @EmbeddedId
    private BookingflightBflId id;

    @MapsId("bflBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bfl_booking", nullable = false)
    private BookingBok bflBooking;

    @NotNull
    @Column(name = "bfl_sequence", nullable = false)
    private Integer bflSequence;

    @NotNull
    @Column(name = "bfl_create", nullable = false)
    private LocalDate bflCreate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bfl_integrator", nullable = false)
    private CompanyintegratorCin bflIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfl_integrator_order", nullable = false, length = 100)
    private String bflIntegratorOrder;

    @Size(max = 50)
    @NotNull
    @Column(name = "bfl_record_locator", nullable = false, length = 50)
    private String bflRecordLocator;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfl_status", nullable = false, length = 3)
    private String bflStatus;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfl_currency", nullable = false, length = 3)
    private String bflCurrency;

    @NotNull
    @Column(name = "bfl_amount", nullable = false)
    private Double bflAmount;

    @NotNull
    @Column(name = "bfl_refund", nullable = false)
    private Boolean bflRefund = false;

    @NotNull
    @Column(name = "bfl_comment", nullable = false, length = Integer.MAX_VALUE)
    private String bflComment;

    @Size(max = 10)
    @NotNull
    @Column(name = "bfl_carrier", nullable = false, length = 10)
    private String bflCarrier;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfl_carrier_name", nullable = false, length = 100)
    private String bflCarrierName;

    @Column(name = "bfl_requestapi", length = Integer.MAX_VALUE)
    private String bflRequestapi;

    @Column(name = "bfl_responseapi", length = Integer.MAX_VALUE)
    private String bflResponseapi;

    @OneToMany(mappedBy = "bookingflightBfl", cascade = CascadeType.ALL)
    private Set<BookingflightfarebasesBff> bookingflightfarebasesBffs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingflightBfl", cascade = CascadeType.ALL)
    private Set<BookingflightsegmentBf> bookingflightsegmentBfs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingflightBfl", cascade = CascadeType.ALL)
    private Set<BookingflightguestBfg> bookingflightguestBfgs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingflightBfl", cascade = CascadeType.ALL)
    private Set<BookingflightpriceBfp> bookingflightpriceBfps = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookingflightBfl(final BookingflightBflId id) {
        this.id = id;
    }
}