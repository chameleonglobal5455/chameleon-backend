package com.chameleonglobal.chameleonsetpaymentgateway.service;

import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetpaymentgateway.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetpaymentgateway.repository.CompanyintegratorCinRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public abstract class MainPaymentGateway {
    Logger logger = LoggerFactory.getLogger(MainPaymentGateway.class);

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    protected CompanyintegratorCin companyintegratorCin;

    protected String companyId;

    protected String supplierHubId;

    protected MainPaymentGateway(CompanyintegratorCinRepository companyintegratorCinRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    public abstract void loadConnectionParameters() throws Exception;

    public abstract DefaultRecord.PaymentResponse authorize(DefaultRecord.Payment payment) throws Exception;

    public abstract DefaultRecord.ChargeAndRefundResponse charge(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception;

    public abstract DefaultRecord.ChargeAndRefundResponse refund(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception;

    protected void loadCompanyIntegrator() throws Exception {
        if ((companyId != null) && (supplierHubId != null)) {
            this.companyintegratorCin = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId), this.supplierHubId);
            if (companyintegratorCin == null)
                throw new Exception("companyintegratorCin not found!");
        }
    }
}
