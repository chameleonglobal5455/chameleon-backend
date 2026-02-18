package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bookingflightguest_bfg")
public class BookingflightguestBfg {
    @EmbeddedId
    private BookingflightguestBfgId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bfg_flight", referencedColumnName = "bfl_id", nullable = false),
            @JoinColumn(name = "bfg_booking", referencedColumnName = "bfl_booking", nullable = false)
    })
    private BookingflightBfl bookingflightBfl;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfg_name", nullable = false, length = 100)
    private String bfgName;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfg_midlename", nullable = false, length = 100)
    private String bfgMidlename;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfg_surname", nullable = false, length = 100)
    private String bfgSurname;

    @Size(max = 3)
    @Column(name = "bfg_nationality", length = 3)
    private String bfgNationality;

    @Column(name = "bfg_birthdate")
    private LocalDate bfgBirthdate;

    @Size(max = 100)
    @Column(name = "bfg_email", nullable = false, length = 100)
    private String bfgEmail;

    @Size(max = 100)
    @Column(name = "bfg_phone", length = 100)
    private String bfgPhone;

}