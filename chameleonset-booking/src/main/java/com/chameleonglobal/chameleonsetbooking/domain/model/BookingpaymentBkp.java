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
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookingpayment_bkp")
public class BookingpaymentBkp {
    @EmbeddedId
    private BookingpaymentBkpId id;

    @MapsId("bkpBooking")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bkp_booking", nullable = false)
    private BookingBok bkpBooking;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkp_status", nullable = false, length = 3)
    private String bkpStatus;

    @NotNull
    @Column(name = "bkp_date", nullable = false)
    private LocalDate bkpDate;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkp_paidby", nullable = false, length = 3)
    private String bkpPaidby;

    @Size(max = 3)
    @NotNull
    @Column(name = "bkp_currency", nullable = false, length = 3)
    private String bkpCurrency;

    @NotNull
    @Column(name = "bkp_amount", nullable = false)
    private Double bkpAmount;

    @Size(max = 20)
    @Column(name = "bkp_last_credit_card_number", length = 20)
    private String bkpLastCreditCardNumber;

    @Size(max = 100)
    @Column(name = "bkp_authorization", length = 100)
    private String bkpAuthorization;

    @Size(max = 100)
    @Column(name = "bkp_processcode", length = 100)
    private String bkpProcesscode;

    @Column(name = "bkp_note", length = Integer.MAX_VALUE)
    private String bkpNote;

    @ConstructorProperties({"id"})
    public BookingpaymentBkp(final BookingpaymentBkpId id) {
        this.id = id;
    }
}