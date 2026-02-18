package com.chameleonglobal.chameleonsetcontroller.service;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcontroller.domain.model.WlparamsWlp;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.repository.WlparamsWlpRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Component
public class SendEmailAzure {
    private String senderUserId;
    private String accessToken;

    final GraphTokenService tokenService;
    final WebClient webClient;

    final WlparamsWlpRepository wlparamsWlpRepository;

    public SendEmailAzure(GraphTokenService tokenService, WlparamsWlpRepository wlparamsWlpRepository) {
        this.tokenService = tokenService;
        this.wlparamsWlpRepository = wlparamsWlpRepository;
        this.webClient = WebClient.builder()
                .baseUrl("https://graph.microsoft.com/v1.0")
                .build();
    }

    private WlparamsWlp findSearchwlparamsWlp(Set<WlparamsWlp> wlparamsWlp, String paramSearch) {
        return wlparamsWlp.stream().filter(wlparamsWlp1 -> {
            return wlparamsWlp1.getId().getWlpCode().equals(paramSearch);
        }).findFirst().orElse(null);
    }

    private void loadSendMailConfig(UUID company, int sequence) {
        Set<WlparamsWlp> wlparamsWlpList = wlparamsWlpRepository.findByWlparamsWlp(company, sequence);

        if (CollectionUtils.isEmpty(wlparamsWlpList))
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Send mail config not found.");

        WlparamsWlp wlpSenderUserId = findSearchwlparamsWlp(wlparamsWlpList, "USER");
        WlparamsWlp wlpTenantId = findSearchwlparamsWlp(wlparamsWlpList, "TENANT");
        WlparamsWlp wlpClientId = findSearchwlparamsWlp(wlparamsWlpList, "CLIENT");
        WlparamsWlp wlpSecretId = findSearchwlparamsWlp(wlparamsWlpList, "SECRET");

        if (wlpSenderUserId == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "All email config has not been set.");

        this.senderUserId = wlpSenderUserId.getId().getWlpValue();
        this.tokenService.setTenantId(wlpTenantId.getId().getWlpValue());
        this.tokenService.setClientId(wlpClientId.getId().getWlpValue());
        this.tokenService.setClientSecret(wlpSecretId.getId().getWlpValue());

        this.accessToken = tokenService.getAccessToken();
    }

    public void sendEmail(DefaultRecord.SendMail sendMail) {
        loadSendMailConfig(UUID.fromString(sendMail.company()), sendMail.sequence());

        if (this.accessToken != null) {
            Map<String, Object> messageMap = new HashMap<>();
            messageMap.put("subject", sendMail.subject());

            messageMap.put("from", Map.of(
                    "emailAddress", Map.of(
                            "address", sendMail.from(),
                            "name", sendMail.fromName()
                    )
            ));

            messageMap.put("body", Map.of(
                    "contentType", "HTML",
                    "content", sendMail.body()
            ));

            messageMap.put("toRecipients", List.of(
                    Map.of("emailAddress", Map.of("address", sendMail.to()))
            ));

            if (sendMail.cc() != null && !sendMail.cc().isBlank()) {
                String[] itemCCString = sendMail.cc().split(",");
                for (String s : itemCCString) {
                    messageMap.put("ccRecipients", List.of(
                            Map.of("emailAddress", Map.of("address", s))
                    ));
                }
            }

            if (sendMail.bcc() != null && !sendMail.bcc().isBlank()) {
                String[] itemBCCString = sendMail.bcc().split(",");
                for (String s : itemBCCString) {
                    messageMap.put("bccRecipients", List.of(
                            Map.of("emailAddress", Map.of("address", s))
                    ));
                }
            }

            Map<String, Object> emailPayload = Map.of("message", messageMap);

            this.webClient.post()
                    .uri("/users/" + this.senderUserId + "/sendMail")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(emailPayload)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        }
    }
}
