package com.chameleonglobal.chameleonsetpaymentgateway.service;

import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.Constants;
import com.chameleonglobal.chameleonsetpaymentgateway.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetpaymentgateway.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetpaymentgateway.exception.ChameleonException;
import com.chameleonglobal.chameleonsetpaymentgateway.repository.CompanyintegratorCinRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.model.Refund;
import com.stripe.model.Token;
import com.stripe.net.RequestOptions;
import com.stripe.param.ChargeCreateParams;
import com.stripe.param.TokenCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StripeService extends MainPaymentGateway {
    final CompanyintegratorCinRepository companyintegratorCinRepository;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    private String apiKeyPublishable = "";
    private String apiKeySecret = "";

    protected StripeService(CompanyintegratorCinRepository companyintegratorCinRepository) {
        super(companyintegratorCinRepository);

        this.companyintegratorCinRepository = companyintegratorCinRepository;
    }

    @Override
    public void loadConnectionParameters() throws Exception {
        if (this.companyintegratorCin != null) {
            if ((!StringUtils.hasText(this.apiKeyPublishable)) && (!StringUtils.hasText(this.apiKeySecret))) {
                Set<CompanyintegratorparamCip> companyintegratorparamCips = this.companyintegratorCin
                        .getCompanyintegratorparamCips()
                        .stream().filter(companyintegratorparamCip -> {
                            return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                        })
                        .collect(Collectors.toSet());

                if (CollectionUtils.isEmpty(companyintegratorparamCips))
                    throw new ChameleonException(HttpStatus.BAD_REQUEST, "Params not informed to environment: " + this.ENVIRONMENT);

                CompanyintegratorparamCip cipPublishedKey = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("PUBLISHED_KEY"))
                        .findFirst().orElse(null);

                CompanyintegratorparamCip cipSecretKey = companyintegratorparamCips
                        .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("SECRET_KEY"))
                        .findFirst().orElse(null);

                if ((cipSecretKey == null) && (cipPublishedKey == null))
                    throw new ChameleonException(HttpStatus.BAD_REQUEST, "One or more connection parameters not informed");

                this.apiKeyPublishable = cipPublishedKey.getId().getCipValue();
                this.apiKeySecret = cipSecretKey.getId().getCipValue();

                Stripe.apiKey = this.apiKeyPublishable;
            }
        }
    }

    @Override
    public DefaultRecord.PaymentResponse authorize(DefaultRecord.Payment payment) throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        try {
            TokenCreateParams params =
                    TokenCreateParams.builder()
                            .setCard(
                                    TokenCreateParams.Card.builder()
                                            .setNumber(payment.card().number())
                                            .setExpMonth(payment.card().expiryMonth())
                                            .setExpYear(payment.card().expiryYear())
                                            .setName(payment.card().holder())
                                            .setCvc(payment.card().cvv())
                                            .setAddressCountry(payment.card().country())
                                            .setAddressLine1(payment.card().address())
                                            .setAddressZip(payment.card().postalCode())
                                            .build()
                            ).build();

            final Token token = Token.create(params);
            if (token != null) {
                RequestOptions requestOptions = (new RequestOptions.RequestOptionsBuilder()).setApiKey(this.apiKeySecret).build();

                ChargeCreateParams chargeCreateParams = ChargeCreateParams.builder()
                        .setAmount((long) (payment.card().amount() * 100))
                        .setCurrency(payment.card().currency().toLowerCase())
                        .setSource(token.getId())
                        .setCapture(false)
                        .setDescription(payment.reference() != null ? payment.reference() : "")
                        .build();

                Charge charge = Charge.create(chargeCreateParams, requestOptions);

                if (charge != null) {
                    logger.info("Charge created successfully {}", charge.getId());

                    return new DefaultRecord.PaymentResponse(
                            payment.companyId(),
                            payment.reference(),
                            payment.card(),
                            new DefaultRecord.Authorization(
                                    Constants.PAYMENT_GATEWAY_STATUS.AUTHORIZED,
                                    charge.getId(),
                                    charge.getAuthorizationCode(),
                                    null,
                                    charge.getCaptured()
                            )
                    );
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } catch (StripeException ex) {
            return new DefaultRecord.PaymentResponse(
                    payment.companyId(),
                    payment.reference(),
                    payment.card(),
                    new DefaultRecord.Authorization(
                            Constants.PAYMENT_GATEWAY_STATUS.UNAUTHORIZED,
                            ex.getRequestId(),
                            ex.getCode(),
                            ex.getMessage().split(";")[0],
                            false
                    )
            );
        }
    }

    @Override
    public DefaultRecord.ChargeAndRefundResponse charge(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        try {
            if (!StringUtils.hasText(chargeAndRefundRequest.authorization()))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Authorization id not found.");

            RequestOptions requestOptions = (new RequestOptions.RequestOptionsBuilder()).setApiKey(this.apiKeySecret).build();
            Charge charge = Charge.retrieve(chargeAndRefundRequest.authorization(), requestOptions);

            if (charge != null) {
                charge = charge.capture(requestOptions);

                if (charge != null) {
                    return new DefaultRecord.ChargeAndRefundResponse(
                            chargeAndRefundRequest.companyId(),
                            chargeAndRefundRequest.authorization(),
                            Constants.PAYMENT_GATEWAY_STATUS.CHARGED
                    );
                }
            }

            return null;
        } catch (StripeException ex) {
            logger.error(ex.getMessage());

            if (ex.getStripeError().getCode().equals("charge_already_captured")) {
                return new DefaultRecord.ChargeAndRefundResponse(
                        chargeAndRefundRequest.companyId(),
                        chargeAndRefundRequest.authorization(),
                        Constants.PAYMENT_GATEWAY_STATUS.CHARGED
                );
            } else {
                throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
            }
        }
    }

    @Override
    public DefaultRecord.ChargeAndRefundResponse refund(DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest) throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("charge", chargeAndRefundRequest.authorization());

            RequestOptions requestOptions = (new RequestOptions.RequestOptionsBuilder()).setApiKey(this.apiKeySecret).build();
            Refund refund = Refund.create(params, requestOptions);

            if (refund != null) {
                logger.info("Refund created successfully {}", refund.getId());

                return new DefaultRecord.ChargeAndRefundResponse(
                        chargeAndRefundRequest.companyId(),
                        chargeAndRefundRequest.authorization(),
                        Constants.PAYMENT_GATEWAY_STATUS.CANCELLED
                );
            }

            return null;
        } catch (StripeException ex) {
            logger.error(ex.getMessage());

            return null;
        }
    }
}
