package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "supplierteam_ste")
@AllArgsConstructor
@NoArgsConstructor
public class SupplierteamSte {
    @EmbeddedId
    private SupplierteamSteId id;

    @MapsId("steTeam")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ste_team", nullable = false)
    private TeamTea steTeam;

    @MapsId("steCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ste_company_integrator", nullable = false)
    private CompanyintegratorCin steCompanyIntegrator;

}