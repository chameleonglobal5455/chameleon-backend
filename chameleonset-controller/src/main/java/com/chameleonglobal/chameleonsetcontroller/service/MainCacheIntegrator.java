package com.chameleonglobal.chameleonsetcontroller.service;

import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.repository.CompanyintegratorCinRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public abstract class MainCacheIntegrator {
    Logger logger = LoggerFactory.getLogger(MainCacheIntegrator.class);

    protected String token;

    protected String companyId;

    protected String supplierHubId;

    protected UUID companyIntegrator;

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    protected CompanyintegratorCin companyintegratorCin;

    public abstract void loadConnectionParameters();

    public MainCacheIntegrator(CompanyintegratorCinRepository companyintegratorCinRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    protected void loadCompanyIntegrator() throws Exception {
        if ((companyId != null) && (supplierHubId != null)) {
            this.companyintegratorCin = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId), this.supplierHubId);
            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatusCode.valueOf(409), "CompanyintegratorCin not found!");
        }
    }
}
