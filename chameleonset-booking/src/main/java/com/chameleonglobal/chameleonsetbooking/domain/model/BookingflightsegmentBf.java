package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "bookingflightsegment_bfs")
public class BookingflightsegmentBf {
    @EmbeddedId
    private BookingflightsegmentBfId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bfs_flight", referencedColumnName = "bfl_id", nullable = false),
            @JoinColumn(name = "bfs_booking", referencedColumnName = "bfl_booking", nullable = false)
    })
    private BookingflightBfl bookingflightBfl;

    @Size(max = 200)
    @NotNull
    @Column(name = "bfs_departure_city", nullable = false, length = 200)
    private String bfsDepartureCity;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfs_departure_iata", nullable = false, length = 3)
    private String bfsDepartureIata;

    @NotNull
    @Column(name = "bfs_departure_date", nullable = false)
    private LocalDateTime bfsDepartureDate;

    @Size(max = 50)
    @Column(name = "bfs_departure_terminal", length = 50)
    private String bfsDepartureTerminal;

    @Size(max = 100)
    @Column(name = "bfs_confirmation_number", length = 100)
    private String bfsConfirmationNumber;

    @Size(max = 200)
    @NotNull
    @Column(name = "bfs_arrival_city", nullable = false, length = 200)
    private String bfsArrivalCity;

    @Size(max = 3)
    @NotNull
    @Column(name = "bfs_arrival_iata", nullable = false, length = 3)
    private String bfsArrivalIata;

    @NotNull
    @Column(name = "bfs_arrival_date", nullable = false)
    private LocalDateTime bfsArrivalDate;

    @Size(max = 50)
    @Column(name = "bfs_arrival_terminal", length = 50)
    private String bfsArrivalTerminal;

    @Size(max = 50)
    @Column(name = "bfs_booking_class", length = 50)
    private String bfsBookingClass;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfs_cabin", nullable = false, length = 100)
    private String bfsCabin;

    @Size(max = 100)
    @NotNull
    @Column(name = "bfs_vehicle_code", nullable = false, length = 100)
    private String bfsVehicleCode;

    @Size(max = 200)
    @NotNull
    @Column(name = "bfs_vehicle_name", nullable = false, length = 200)
    private String bfsVehicleName;

    @Column(name = "bfs_baggage_adt_qtd")
    private Integer bfsBaggageAdtQtd;

    @Size(max = 100)
    @Column(name = "bfs_baggage_adt_unit", length = 100)
    private String bfsBaggageAdtUnit;

    @Column(name = "bfs_baggage_chd_qtd")
    private Integer bfsBaggageChdQtd;

    @Size(max = 100)
    @Column(name = "bfs_baggage_chd_unit", length = 100)
    private String bfsBaggageChdUnit;

    @Column(name = "bfs_baggage_inf_qtd")
    private Integer bfsBaggageInfQtd;

    @Size(max = 100)
    @Column(name = "bfs_baggage_inf_unit", length = 100)
    private String bfsBaggageInfUnit;

    @Size(max = 50)
    @NotNull
    @Column(name = "bfs_flight_code", nullable = false, length = 50)
    private String bfsFlightCode;

    @Size(max = 3)
    @Column(name = "bfs_marketing_carrier_iata", length = 3)
    private String bfsMarketingCarrierIata;

    @Size(max = 100)
    @Column(name = "bfs_marketing_carrier_name", length = 100)
    private String bfsMarketingCarrierName;

    @Size(max = 50)
    @Column(name = "bfs_fare_bases", length = 50)
    private String bfsFareBases;

}