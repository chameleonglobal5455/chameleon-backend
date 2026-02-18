package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "companyother_cot")
public class CompanyotherCot {
    @EmbeddedId
    private CompanyotherCotId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cot_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "cot_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @Size(max = 200)
    @NotNull
    @Column(name = "cot_name", nullable = false, length = 200)
    private String cotName;

    @Size(max = 200)
    @NotNull
    @Column(name = "cot_address1", nullable = false, length = 200)
    private String cotAddress1;

    @Size(max = 200)
    @Column(name = "cot_address2", length = 200)
    private String cotAddress2;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cot_city", nullable = false)
    private CityCit cotCity;

    @Size(max = 50)
    @NotNull
    @Column(name = "cot_postalcode", nullable = false, length = 50)
    private String cotPostalcode;

    @Size(max = 100)
    @NotNull
    @Column(name = "cot_phone", nullable = false, length = 100)
    private String cotPhone;

    @Size(max = 200)
    @NotNull
    @Column(name = "cot_email", nullable = false, length = 200)
    private String cotEmail;

    @Size(max = 200)
    @NotNull
    @Column(name = "cot_officehours", nullable = false, length = 200)
    private String cotOfficehours;

}