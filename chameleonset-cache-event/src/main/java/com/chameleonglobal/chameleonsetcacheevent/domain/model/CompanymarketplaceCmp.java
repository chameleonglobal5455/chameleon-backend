package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "companymarketplace_cmp")
public class CompanymarketplaceCmp {
        @EmbeddedId
        private CompanymarketplaceCmpId id;

        @MapsId("id")
        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumns({
                        @JoinColumn(name = "cmp_company_sequence_req", referencedColumnName = "com_sequence", nullable = false),
                        @JoinColumn(name = "cmp_company_req", referencedColumnName = "com_id", nullable = false)
        })
        private CompanyCom companyCom;

        @MapsId("id")
        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumns({
                        @JoinColumn(name = "cmp_company_sequence_dest", referencedColumnName = "com_sequence", nullable = false),
                        @JoinColumn(name = "cmp_company_dest", referencedColumnName = "com_id", nullable = false)
        })
        private CompanyCom companyCom1;

        @NotNull
        @Column(name = "cmp_request_date", nullable = false)
        private LocalDate cmpRequestDate;

        @Column(name = "cmp_certified_date")
        private LocalDate cmpCertifiedDate;

        @NotNull
        @ColumnDefault("false")
        @Column(name = "cmp_enabled", nullable = false)
        private Boolean cmpEnabled = false;

        @NotNull
        @Column(name = "cmp_enable_ticket", nullable = false)
        private Boolean cmpEnableTicket = false;

        @NotNull
        @Column(name = "cmp_enable_flight", nullable = false)
        private Boolean cmpEnableFlight = false;

        @NotNull
        @Column(name = "cmp_enable_tour", nullable = false)
        private Boolean cmpEnableTour = false;

        @NotNull
        @Column(name = "cmp_enable_package", nullable = false)
        private Boolean cmpEnablePackage = false;

        @NotNull
        @Column(name = "cmp_enable_transfer", nullable = false)
        private Boolean cmpEnableTransfer = false;

        @NotNull
        @Column(name = "cmp_enable_hotel", nullable = false)
        private Boolean cmpEnableHotel = false;

        @NotNull
        @Column(name = "cmp_mkp_ticket_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpTicketType;

        @NotNull
        @Column(name = "cmp_mkp_ticket_value", nullable = false)
        private BigDecimal cmpMkpTicketValue;

        @NotNull
        @Column(name = "cmp_mkp_flight_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpFlightType;

        @NotNull
        @Column(name = "cmp_mkp_flight_value", nullable = false)
        private BigDecimal cmpMkpFlightValue;

        @NotNull
        @Column(name = "cmp_mkp_tour_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpTourType;

        @NotNull
        @Column(name = "cmp_mkp_tour_value", nullable = false)
        private BigDecimal cmpMkpTourValue;

        @NotNull
        @Column(name = "cmp_mkp_package_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpPackageType;

        @NotNull
        @Column(name = "cmp_mkp_package_value", nullable = false)
        private BigDecimal cmpMkpPackageValue;

        @NotNull
        @Column(name = "cmp_mkp_transfer_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpTransferType;

        @NotNull
        @Column(name = "cmp_mkp_transfer_value", nullable = false)
        private BigDecimal cmpMkpTransferValue;

        @NotNull
        @Column(name = "cmp_mkp_hotel_type", nullable = false, length = Integer.MAX_VALUE)
        private String cmpMkpHotelType;

        @NotNull
        @Column(name = "cmp_mkp_hotel_value", nullable = false)
        private BigDecimal cmpMkpHotelValue;

}