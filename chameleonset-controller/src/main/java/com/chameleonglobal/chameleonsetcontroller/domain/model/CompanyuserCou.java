package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "companyuser_cou")
public class CompanyuserCou {
    @EmbeddedId
    private CompanyuserCouId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cou_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "cou_company_seq", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @Size(max = 100)
    @NotNull
    @Column(name = "cou_firstname", nullable = false, length = 100)
    private String couFirstname;

    @Size(max = 100)
    @NotNull
    @Column(name = "cou_lastname", nullable = false, length = 100)
    private String couLastname;

    @Size(max = 200)
    @NotNull
    @Column(name = "cou_phone", nullable = false, length = 200)
    private String couPhone;

    @Size(max = 200)
    @NotNull
    @Column(name = "cou_email", nullable = false, length = 200)
    private String couEmail;

    @Size(max = 200)
    @NotNull
    @Column(name = "cou_username", nullable = false, length = 200)
    private String couUsername;

    @Size(max = 200)
    @NotNull
    @Column(name = "cou_password", nullable = false, length = 200)
    private String couPassword;

    @Size(max = 30)
    @NotNull
    @Column(name = "con_role", nullable = false, length = 30)
    private String conRole;

    @NotNull
    @Column(name = "cou_enabled", nullable = false)
    private Boolean couEnabled = false;

    @Column(name = "cou_create")
    private LocalDateTime couCreate;

    @Column(name = "cou_update")
    private LocalDateTime couUpdate;

    @Size(max = 50)
    @Column(name = "cou_integrationkey", length = 50)
    private String couIntegrationkey;

    @Column(name = "cou_additional_services")
    private boolean couAdditionalServices;

    @OneToMany(mappedBy = "companyuserCou")
    private Set<CompanyuserlogCul> companyuserlogCuls = new LinkedHashSet<>();

    @NotNull
    @Column(name = "cou_comm_ticket_type", nullable = false, length = Integer.MAX_VALUE)
    private String couCommTicketType;

    @NotNull
    @Column(name = "cou_comm_ticket_value", nullable = false)
    private BigDecimal couCommTicketValue;

    @NotNull
    @Column(name = "cou_comm_flight_type", nullable = false, length = Integer.MAX_VALUE)
    private String couCommFlightType;

    @NotNull
    @Column(name = "cou_comm_flight_value", nullable = false)
    private BigDecimal couCommFlightValue;

    @NotNull
    @Column(name = "cou_comm_tour_type", nullable = false, length = Integer.MAX_VALUE)
    private String couCommTourType;

    @NotNull
    @Column(name = "cou_comm_tour_value", nullable = false)
    private BigDecimal couCommTourValue;

    @NotNull
    @Column(name = "cou_comm_transfer_type", nullable = false, length = Integer.MAX_VALUE)
    private String couCommTransferType;

    @NotNull
    @Column(name = "cou_comm_transfer_value", nullable = false)
    private BigDecimal couCommTransferValue;

    @NotNull
    @Column(name = "cou_comm_hotel_type", nullable = false, length = Integer.MAX_VALUE)
    private String couCommHotelType;

    @NotNull
    @Column(name = "cou_comm_hotel_value", nullable = false)
    private BigDecimal couCommHotelValue;

    @java.beans.ConstructorProperties({"id"})
    public CompanyuserCou(final CompanyuserCouId id) {
        this.id = id;
    }

}