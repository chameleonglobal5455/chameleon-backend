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
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "bookinghotel_bkh")
public class BookinghotelBkh {
    @EmbeddedId
    private BookinghotelBkhId id;

    @MapsId("bkhBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkh_booking", nullable = false)
    private BookingBok bkhBooking;

    @NotNull
    @Column(name = "bkh_sequence", nullable = false)
    private Integer bkhSequence;

    @NotNull
    @Column(name = "bkh_create", nullable = false)
    private LocalDate bkhCreate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkh_integrator", nullable = false)
    private CompanyintegratorCin bkhIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "bkh_integrator_order", nullable = false, length = 100)
    private String bkhIntegratorOrder;

    @Size(max = 50)
    @NotNull
    @Column(name = "bkh_code", nullable = false, length = 50)
    private String bkhCode;

    @Size(max = 400)
    @NotNull
    @Column(name = "bkh_name", nullable = false, length = 400)
    private String bkhName;

    @NotNull
    @Column(name = "bkh_checkin", nullable = false)
    private LocalDate bkhCheckin;

    @NotNull
    @Column(name = "bkh_checkout", nullable = false)
    private LocalDate bkhCheckout;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkh_status", nullable = false, length = 3)
    private String bkhStatus;

    @Size(max = 100)
    @Column(name = "bkh_mealplan", length = 100)
    private String bkhMealplan;

    @Size(max = 200)
    @Column(name = "bkh_category", length = 200)
    private String bkhCategory;

    @Size(max = 500)
    @Column(name = "bkh_destination", length = 500)
    private String bkhDestination;

    @Size(max = 600)
    @Column(name = "bkh_address", length = 600)
    private String bkhAddress;

    @Column(name = "bkh_comment", length = Integer.MAX_VALUE)
    private String bkhComment;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkh_currency", nullable = false, length = 3)
    private String bkhCurrency;

    @NotNull
    @Column(name = "bkh_amount", nullable = false)
    private Double bkhAmount;

    @NotNull
    @Column(name = "bkh_requestapi", nullable = false, length = Integer.MAX_VALUE)
    private String bkhRequestapi;

    @NotNull
    @Column(name = "bkh_responseapi", nullable = false, length = Integer.MAX_VALUE)
    private String bkhResponseapi;

    @NotNull
    @Column(name = "bkh_latitude")
    private Double bkhLatitude;

    @NotNull
    @Column(name = "bkh_longitude")
    private Double bkhLongitude;

    @OneToMany(mappedBy = "bookinghotelBkh" , cascade = CascadeType.ALL)
    private Set<BookinghotelroomBhr> bookinghotelroomBhrs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookinghotelBkh" , cascade = CascadeType.ALL)
    private Set<BookinghotelpriceBhp> bookinghotelpriceBhps = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookinghotelBkh(final BookinghotelBkhId id) {
        this.id = id;
    }

}