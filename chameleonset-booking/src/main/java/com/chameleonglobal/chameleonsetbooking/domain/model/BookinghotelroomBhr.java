package com.chameleonglobal.chameleonsetbooking.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookinghotelroom_bhr")
public class BookinghotelroomBhr {
    @EmbeddedId
    private BookinghotelroomBhrId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "bhr_hotel", referencedColumnName = "bkh_id", nullable = false),
            @JoinColumn(name = "bhr_booking", referencedColumnName = "bkh_booking", nullable = false)
    })
    private BookinghotelBkh bookinghotelBkh;

    @Size(max = 50)
    @NotNull
    @Column(name = "bhr_code", nullable = false, length = 50)
    private String bhrCode;

    @Size(max = 500)
    @NotNull
    @Column(name = "bhr_description", nullable = false, length = 500)
    private String bhrDescription;

    @Size(max = 10)
    @NotNull
    @Column(name = "bhr_board", nullable = false, length = 10)
    private String bhrBoard;

    @Size(max = 50)
    @NotNull
    @Column(name = "bhr_boardname", nullable = false, length = 50)
    private String bhrBoardname;

    @Size(max = 3)
    @NotNull
    @Column(name = "bhr_currency", nullable = false, length = 3)
    private String bhrCurrency;

    @NotNull
    @Column(name = "bhr_amount", nullable = false)
    private Double bhrAmount;

    @OneToMany(mappedBy = "bookinghotelroomBhr" , cascade = CascadeType.ALL)
    private Set<BookinghotelroomguestBrg> bookinghotelroomguestBrgs = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public BookinghotelroomBhr(final BookinghotelroomBhrId id) {
        this.id = id;
    }

}