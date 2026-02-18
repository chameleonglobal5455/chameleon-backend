package com.chameleonglobal.chameleonsetcontroller.integration.twilio;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetcontroller.service.MainCacheIntegrator;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class TwilioClient extends MainCacheIntegrator {
    private String accountSid;
    private String authToken;
    private String twilioNumber;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    public TwilioClient(CompanyintegratorCinRepository companyintegratorCinRepository) {
        super(companyintegratorCinRepository);

        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.supplierHubId = Constants.SUPPLIER_HUB_ID.TWILIO.code;
    }

    @Override
    public void loadConnectionParameters() {
        if (!StringUtils.hasText(accountSid) && !StringUtils.hasText(authToken) && !StringUtils.hasText(twilioNumber)) {
            CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findByComId(
                    UUID.fromString(this.companyId), this.supplierHubId);

            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream().filter(companyintegratorparamCip -> {
                        return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                    })
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Params not informed to environment: " + this.ENVIRONMENT);

            CompanyintegratorparamCip cipAccountSid = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("ACCOUNTSID"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipAuthToken = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("AUTH_TOKEN"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipTwilioNumber = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("NUMBER"))
                    .findFirst().orElse(null);

            if ((cipAccountSid == null) || (cipAuthToken == null) || (cipTwilioNumber == null))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "One or more connection parameters not informed");

            this.accountSid = cipAccountSid.getId().getCipValue();
            this.authToken = cipAuthToken.getId().getCipValue();
            this.twilioNumber = cipTwilioNumber.getId().getCipValue();
        }
    }

    public String twilioSendMessage(String companyId, String projectName,
                                    String phoneNumber, String code) throws Exception {
        this.companyId = companyId;

        loadCompanyIntegrator();

        loadConnectionParameters();

        Twilio.init(this.accountSid, this.authToken);

        Message message = Message.creator(
                        new com.twilio.type.PhoneNumber(phoneNumber),
                        new com.twilio.type.PhoneNumber("+" + this.twilioNumber),
                       "Your " + projectName + " verification code is: "+ code)
                .create();

        return message.getBody();
    }
}
