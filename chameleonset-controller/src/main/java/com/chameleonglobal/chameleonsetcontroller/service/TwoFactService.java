package com.chameleonglobal.chameleonsetcontroller.service;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcontroller.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyComId;
import com.chameleonglobal.chameleonsetcontroller.domain.model.TwofactTfc;
import com.chameleonglobal.chameleonsetcontroller.domain.model.TwofactTfcId;
import com.chameleonglobal.chameleonsetcontroller.integration.numverify.NumVerifyClient;
import com.chameleonglobal.chameleonsetcontroller.integration.numverify.pojo.NumVerifyResponse;
import com.chameleonglobal.chameleonsetcontroller.integration.twilio.TwilioClient;
import com.chameleonglobal.chameleonsetcontroller.repository.TwofactTfcRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
public class TwoFactService {
    private final TwofactTfcRepository twofactTfcRepository;
    private final TwilioClient twilioClient;
    private final NumVerifyClient numVerifyClient;

    public TwoFactService(TwofactTfcRepository twofactTfcRepository, TwilioClient twilioClient, NumVerifyClient numVerifyClient) {
        this.twofactTfcRepository = twofactTfcRepository;
        this.twilioClient = twilioClient;
        this.numVerifyClient = numVerifyClient;
    }

    public DefaultRecord.DefaultResponse sendMessage(DefaultRecord.TwoFactRequest twoFactRequest) throws Exception {
        DefaultRecord.DefaultResponse defaultResponse = null;
        Boolean isNumberValid = verifyIfNumberExists(twoFactRequest.company().id().toString(), twoFactRequest.cellphone().trim());
        if (!isNumberValid) {
            defaultResponse = new DefaultRecord.DefaultResponse(
                    new DefaultRecord.Message(
                            Constants.MESSAGE_TYPES.ERROR, null, "The number is invalid", LocalDateTime.now()
                    )
            );
            return defaultResponse;
        }

        TwofactTfc twofactTfc = twofactTfcRepository.findByPhone(twoFactRequest.company().id(),
                twoFactRequest.company().sequence(), twoFactRequest.cellphone().trim());

        //Random number
        String registerCodeUpdated = String.valueOf(new Random().nextInt(900000) + 100000);

        if (twofactTfc != null) {
            twofactTfc.setTfcRegistercode(registerCodeUpdated);
        } else {
            twofactTfc = new TwofactTfc(
                    new TwofactTfcId(twoFactRequest.company().id(), twoFactRequest.company().sequence(), UUID.randomUUID()),
                    new CompanyCom(new CompanyComId(twoFactRequest.company().id(), twoFactRequest.company().sequence())),
                    twoFactRequest.cellphone().trim(),
                    registerCodeUpdated,
                    LocalDateTime.now(),
                    false,
                    null
            );
        }

        twofactTfcRepository.save(twofactTfc);

        String messageTwillio = twilioClient.twilioSendMessage(twoFactRequest.company().id().toString(),
                twoFactRequest.projectName(), twoFactRequest.cellphone().trim(),
                twofactTfc.getTfcRegistercode());

        defaultResponse = new DefaultRecord.DefaultResponse(
                new DefaultRecord.Message(
                        Constants.MESSAGE_TYPES.INFO, null, messageTwillio, LocalDateTime.now()
                )
        );

        return defaultResponse;
    }

    public DefaultRecord.DefaultResponse confirmRegisterCode(DefaultRecord.TwoFactRequest twoFactRequest) {
        DefaultRecord.DefaultResponse defaultResponse = null;

        TwofactTfc twofactTfc = twofactTfcRepository.findByTfcCellphoneAndTfcValidatedUnEnabledaAndTfcRegisterCode(
                twoFactRequest.company().id(), twoFactRequest.company().sequence(), twoFactRequest.cellphone(),
                twoFactRequest.registrationCode());

        if (twofactTfc != null) {
            if (twofactTfc.getTfcValidated()) {
                defaultResponse = new DefaultRecord.DefaultResponse(
                        new DefaultRecord.Message(
                                Constants.MESSAGE_TYPES.INFO, null, "Your code has already been validated", LocalDateTime.now()
                        )
                );

                return defaultResponse;
            } else {
                twofactTfc.setTfcValidateddate(LocalDateTime.now());
                twofactTfc.setTfcValidated(true);
                twofactTfcRepository.save(twofactTfc);

                defaultResponse = new DefaultRecord.DefaultResponse(
                        new DefaultRecord.Message(
                                Constants.MESSAGE_TYPES.INFO, null, "Your code has been successfully validated", LocalDateTime.now()
                        )
                );

                return defaultResponse;
            }
        }

        defaultResponse = new DefaultRecord.DefaultResponse(
                new DefaultRecord.Message(
                        Constants.MESSAGE_TYPES.ERROR, null, "The registered code is invalid", LocalDateTime.now()
                )
        );

        return defaultResponse;
    }

    public Boolean verifyIfNumberExists(String companyId, String phoneNumber) throws Exception {
        NumVerifyResponse numVerifyResponse = this.numVerifyClient.numVerifyResponse(companyId, phoneNumber);

        if (numVerifyResponse != null)
            if (numVerifyResponse.getValid() != null)
                return numVerifyResponse.getValid();

        return false;
    }
}
