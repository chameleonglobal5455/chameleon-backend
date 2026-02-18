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
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "booking_bok")
@AllArgsConstructor
@NoArgsConstructor
public class BookingBok {
    @Id
    @Column(name = "bok_id", nullable = false)
    private UUID id;

    @Size(max = 10)
    @NotNull
    @Column(name = "bok_reference", nullable = false, length = 10)
    private String bokReference;

    @Size(max = 2)
    @NotNull
    @Column(name = "bok_status", nullable = false, length = 2)
    private String bokStatus;

    @NotNull
    @Column(name = "bok_create", nullable = false)
    private LocalDateTime bokCreate;

    @NotNull
    @Column(name = "bok_lastupdate", nullable = false)
    private LocalDateTime bokLastupdate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bok_company", referencedColumnName = "cou_company", nullable = false),
            @JoinColumn(name = "bok_company_seq", referencedColumnName = "cou_company_seq", nullable = false),
            @JoinColumn(name = "bok_company_user", referencedColumnName = "cou_id", nullable = false)
    })
    private CompanyuserCou companyuserCou;

    @Column(name = "bok_obs", length = Integer.MAX_VALUE)
    private String bokObs;

    @Column(name = "bok_private_obs", length = Integer.MAX_VALUE)
    private String bokPrivateObs;

    @NotNull
    @Column(name = "bok_requestapi", nullable = false, length = Integer.MAX_VALUE)
    private String bokRequestapi;

    @Size(max = 50)
    @NotNull
    @Column(name = "bok_ip", nullable = false, length = 50)
    private String bokIp;

    @OneToMany(mappedBy = "bevBooking", cascade = CascadeType.ALL)
    private Set<BookingeventBev> bookingeventBevs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bflBooking", cascade = CascadeType.ALL)
    private Set<BookingflightBfl> bookingflightBfls = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bkhBooking", cascade = CascadeType.ALL)
    private Set<BookinghotelBkh> bookinghotelBkhs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bktBooking", cascade = CascadeType.ALL)
    private Set<BookingtransferBkt> bookingtransferBkts = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bkdBooking", cascade = CascadeType.ALL)
    private Set<BookingdailytourBkd> bookingdailytourBkds = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bkpBooking", cascade = CascadeType.ALL)
    private Set<BookingpaymentBkp> bookingpaymentBkps = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "bkr_bookingid")
    private Set<BookingreviewBkr> bookingreviewBkrs = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookingBok(final UUID id) {
        this.id = id;
    }
}