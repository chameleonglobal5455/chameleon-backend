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
import java.time.LocalTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "bookingtransfer_bkt")
@AllArgsConstructor
@NoArgsConstructor
public class BookingtransferBkt {
    @EmbeddedId
    private BookingtransferBktId id;

    @MapsId("bktBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkt_booking", nullable = false)
    private BookingBok bktBooking;

    @NotNull
    @Column(name = "bkt_sequence", nullable = false)
    private Integer bktSequence;

    @NotNull
    @Column(name = "bkt_create", nullable = false)
    private LocalDate bktCreate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkt_integrator", nullable = false)
    private CompanyintegratorCin bktIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "bkt_integrator_order", nullable = false, length = 100)
    private String bktIntegratorOrder;

    @Size(max = 50)
    @NotNull
    @Column(name = "bkt_code", nullable = false, length = 50)
    private String bktCode;

    @Size(max = 400)
    @NotNull
    @Column(name = "bkt_name", nullable = false, length = 400)
    private String bktName;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkt_status", nullable = false, length = 3)
    private String bktStatus;

    @NotNull
    @Column(name = "bkt_date", nullable = false)
    private LocalDate bktDate;

    @NotNull
    @Column(name = "bkt_time", nullable = false)
    private LocalTime bktTime;

    @Size(max = 200)
    @Column(name = "bkt_vehicletype", length = 200)
    private String bktVehicletype;

    @Size(max = 200)
    @NotNull
    @Column(name = "bkt_category", nullable = false, length = 200)
    private String bktCategory;

    @Column(name = "bkt_note", length = Integer.MAX_VALUE)
    private String bktNote;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkt_pickuplocationtype", nullable = false, length = 3)
    private String bktPickuplocationtype;

    @Size(max = 200)
    @NotNull
    @Column(name = "bkt_pickuplocation", nullable = false, length = 200)
    private String bktPickuplocation;

    @Size(max = 200)
    @Column(name = "bkt_pickupdetails", length = 200)
    private String bktPickupdetails;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkt_dropofflocationtype", nullable = false, length = 3)
    private String bktDropofflocationtype;

    @Size(max = 200)
    @NotNull
    @Column(name = "bkt_dropofflocation", nullable = false, length = 200)
    private String bktDropofflocation;

    @Size(max = 200)
    @Column(name = "bkt_dropoffdetails", length = 200)
    private String bktDropoffdetails;

    @Column(name = "bkt_productspecification", length = Integer.MAX_VALUE)
    private String bktProductspecification;

    @Size(max = 50)
    @Column(name = "bkt_flightairline", length = 50)
    private String bktFlightairline;

    @Size(max = 200)
    @Column(name = "bkt_flightairport", length = 200)
    private String bktFlightairport;

    @Size(max = 50)
    @Column(name = "bkt_flightnumber", length = 50)
    private String bktFlightnumber;

    @Column(name = "bkt_flighttime")
    private LocalTime bktFlighttime;

    @Column(name = "bkt_comment", length = Integer.MAX_VALUE)
    private String bktComment;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkt_currency", nullable = false, length = 3)
    private String bktCurrency;

    @NotNull
    @Column(name = "bkt_amount", nullable = false)
    private Double bktAmount;

    @NotNull
    @Column(name = "bkt_resquesapi", nullable = false, length = Integer.MAX_VALUE)
    private String bktResquesapi;

    @NotNull
    @Column(name = "bkt_responseapi", nullable = false, length = Integer.MAX_VALUE)
    private String bktResponseapi;

    @OneToMany(mappedBy = "bookingtransferBkt", cascade = CascadeType.ALL)
    private Set<BookingtransferguestBtg> bookingtransferguestBtgs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingtransferBkt", cascade = CascadeType.ALL)
    private Set<BookingtransferpriceBtp> bookingtransferpriceBtps = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookingtransferBkt(final BookingtransferBktId id) {
        this.id = id;
    }

}