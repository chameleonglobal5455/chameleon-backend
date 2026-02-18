package com.chameleonglobal.chameleonsetinttravelconnection.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "companyintegratorparam_cip")
public class CompanyintegratorparamCip {
    @EmbeddedId
    private CompanyintegratorparamCipId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cip_company_integrator", referencedColumnName = "cin_uuid", nullable = false)
    private CompanyintegratorCin cipCompanyIntegrator;

}