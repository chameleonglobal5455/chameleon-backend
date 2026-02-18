package com.chameleonglobal.chameleonsetpaymentgateway.domain.model;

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

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cip_company_integrator", nullable = false)
    private CompanyintegratorCin cipCompanyIntegrator;

}