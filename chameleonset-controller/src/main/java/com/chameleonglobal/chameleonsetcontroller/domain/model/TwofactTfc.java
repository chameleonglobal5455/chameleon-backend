package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "twofact_tfc")
public class TwofactTfc {
    @EmbeddedId
    private TwofactTfcId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "tfc_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "tfc_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @Size(max = 50)
    @NotNull
    @Column(name = "tfc_phone", nullable = false, length = 50)
    private String tfcPhone;

    @Size(max = 20)
    @NotNull
    @Column(name = "tfc_registercode", nullable = false, length = 20)
    private String tfcRegistercode;

    @NotNull
    @Column(name = "tfc_registerdate", nullable = false)
    private LocalDateTime tfcRegisterdate;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "tfc_validated", nullable = false)
    private Boolean tfcValidated = false;

    @Column(name = "tfc_validateddate")
    private LocalDateTime tfcValidateddate;

}