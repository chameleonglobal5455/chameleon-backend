package com.chameleonglobal.chameleonsetpaymentgateway.service;

import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.Constants;
import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetpaymentgateway.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetpaymentgateway.exception.ChameleonException;
import com.chameleonglobal.chameleonsetpaymentgateway.repository.CompanyComRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentGatewayService {
    static final Logger logger = LoggerFactory.getLogger(PaymentGatewayService.class);

    final CompanyComRepository companyComRepository;

    final StripeService stripeService;

    public PaymentGatewayService(CompanyComRepository companyComRepository, StripeService stripeService) {
        this.companyComRepository = companyComRepository;
        this.stripeService = stripeService;
    }

    private MainPaymentGateway findMainPaymentGateway(String companyId) {
        CompanyCom companyCom = this.companyComRepository.findByCompanyCom(UUID.fromString(companyId), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found.");

        //Now we need to check the payment gateway informed on the company
        MainPaymentGateway mainPaymentGateway = null;
        if (companyCom.getComPaymentgateway().equals(Constants.PAYMENT_GATEWAY.STRIPE.code)) {
            mainPaymentGateway = stripeService;
            mainPaymentGateway.supplierHubId = Constants.PAYMENT_GATEWAY.STRIPE.code;
        } else if (companyCom.getComPaymentgateway().equals(Constants.PAYMENT_GATEWAY.BRAINTREE.code)) {
            mainPaymentGateway = stripeService;
            mainPaymentGateway.supplierHubId = Constants.PAYMENT_GATEWAY.BRAINTREE.code;
        }

        if (mainPaymentGateway != null) {
            mainPaymentGateway.companyId = companyId;
            return mainPaymentGateway;
        }

        return null;
    }

    public DefaultRecord.PaymentResponse authorize(DefaultRecord.Payment payment) throws Exception {
        //Now we need to check the payment gateway informed on the company
        MainPaymentGateway mainPaymentGateway = findMainPaymentGateway(payment.companyId());

        if (mainPaymentGateway != null) {
            DefaultRecord.PaymentResponse paymentResponse = mainPaymentGateway.authorize(payment);

            if (paymentResponse != null) {
                logger.info("Payment Authorized Successfully. {}", paymentResponse);

                return paymentResponse;
            }
        } else {
            throw new ChameleonException(HttpStatus.BAD_REQUEST, "Payment Gateway Not Found.");
        }

        return null;
    }

    public DefaultRecord.ChargeAndRefundResponse charge(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        MainPaymentGateway mainPaymentGateway = findMainPaymentGateway(chargeAndRefundRequest.companyId());

        if (mainPaymentGateway != null) {
            DefaultRecord.ChargeAndRefundResponse chargeAndRefundResponse = mainPaymentGateway.charge(chargeAndRefundRequest);

            if (chargeAndRefundResponse != null) {
                logger.info("Payment Charged Successfully. {}", chargeAndRefundResponse);

                return chargeAndRefundResponse;
            }
        } else {
            throw new ChameleonException(HttpStatus.BAD_REQUEST, "Payment Gateway Not Found.");
        }

        return null;
    }

    public DefaultRecord.ChargeAndRefundResponse refund(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        MainPaymentGateway mainPaymentGateway = findMainPaymentGateway(chargeAndRefundRequest.companyId());

        if (mainPaymentGateway != null) {
            DefaultRecord.ChargeAndRefundResponse chargeAndRefundResponse = mainPaymentGateway.refund(chargeAndRefundRequest);

            if (chargeAndRefundResponse != null) {
                logger.info("Payment Refund Successfully. {}", chargeAndRefundResponse);

                return chargeAndRefundResponse;
            }
        } else {
            throw new ChameleonException(HttpStatus.BAD_REQUEST, "Payment Gateway Not Found.");
        }

        return null;
    }
}
