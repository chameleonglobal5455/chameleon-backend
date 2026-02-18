package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "bookingevent_bev")
public class BookingeventBev {
    @EmbeddedId
    private BookingeventBevId id;

    @MapsId("bevBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bev_booking", referencedColumnName = "bok_id", nullable = false)
    private BookingBok bevBooking;

    @NotNull
    @Column(name = "bev_sequence", nullable = false)
    private Integer bevSequence;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bev_event", nullable = false)
    private EventEve bevEvent;

    @NotNull
    @Column(name = "bev_create", nullable = false)
    private LocalDate bevCreate;

    @Size(max = 100)
    @Column(name = "bev_integrator_order", length = 100)
    private String bevIntegratorOrder;

    @NotNull
    @Column(name = "bev_quantity", nullable = false)
    private Integer bevQuantity;

    @Size(max = 3)
    @NotNull
    @Column(name = "bev_status", nullable = false, length = 3)
    private String bevStatus;

    @Size(max = 100)
    @Column(name = "bev_ticket_id", length = 100)
    private String bevTicketId;

    @Size(max = 300)
    @Column(name = "bev_ticket_name", length = 300)
    private String bevTicketName;

    @Size(max = 100)
    @Column(name = "bev_delivery_id", length = 100)
    private String bevDeliveryId;

    @Size(max = 300)
    @Column(name = "bev_delivery_name", length = 300)
    private String bevDeliveryName;

    @Size(max = 3)
    @NotNull
    @Column(name = "bev_currency", nullable = false, length = 3)
    private String bevCurrency;

    @NotNull
    @Column(name = "bev_amount", nullable = false)
    private Double bevAmount;

    @Column(name = "bev_comment", length = Integer.MAX_VALUE)
    private String bevComment;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bev_integrator", nullable = false)
    private CompanyintegratorCin bevIntegrator;

    @OneToMany(mappedBy = "bookingeventBev", cascade = CascadeType.ALL)
    private Set<BookingeventguestBeg> bookingeventguestBegs = new LinkedHashSet<>();

    @OneToMany(mappedBy = "bookingeventBev", cascade = CascadeType.ALL)
    private Set<BookingeventpriceBep> bookingeventpriceBeps = new LinkedHashSet<>();

}