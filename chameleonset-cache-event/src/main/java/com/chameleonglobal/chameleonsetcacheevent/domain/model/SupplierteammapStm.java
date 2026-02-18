package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "supplierteammap_stm")
@AllArgsConstructor
@NoArgsConstructor
public class SupplierteammapStm {
    @EmbeddedId
    private SupplierteammapStmId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stm_team")
    private TeamTea stmTeam;

    @Size(max = 300)
    @Column(name = "stm_category", length = 300)
    private String stmCategory;

    @Size(max = 300)
    @Column(name = "stm_parentcategory", length = 300)
    private String stmParentcategory;

    @MapsId("stmCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stm_company_integrator", nullable = false)
    private CompanyintegratorCin stmCompanyIntegrator;
}