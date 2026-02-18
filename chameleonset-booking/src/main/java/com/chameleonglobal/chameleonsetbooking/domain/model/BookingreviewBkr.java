package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bookingreview_bkr")
public class BookingreviewBkr {
    @EmbeddedId
    private BookingreviewBkrId id;

    @MapsId("bkrBookingid")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkr_bookingid", nullable = false)
    private BookingBok bkrBookingid;

    @NotNull
    @Column(name = "bkr_date", nullable = false)
    private LocalDateTime bkrDate;

    @NotNull
    @Column(name = "bkr_review", nullable = false, length = Integer.MAX_VALUE)
    private String bkrReview;

    @NotNull
    @Column(name = "bkr_star", nullable = false)
    private Short bkrStar;

    @NotNull
    @Column(name = "bkr_homolog", nullable = false)
    private Boolean bkrHomolog = false;

    @Column(name = "bkr_datehomolog")
    private LocalDateTime bkrDatehomolog;

}