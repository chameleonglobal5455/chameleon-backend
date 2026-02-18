package com.chameleonglobal.chameleonsetcontroller.service;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcontroller.domain.model.WlparamsWlp;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.repository.WlparamsWlpRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;

@Service
public class SendEmail {
    private DefaultRecord.SendMailConfig sendMailConfig;
    private JavaMailSenderImpl mailSender;

    final WlparamsWlpRepository wlparamsWlpRepository;

    public SendEmail(WlparamsWlpRepository wlparamsWlpRepository) {
        this.wlparamsWlpRepository = wlparamsWlpRepository;
    }

    private WlparamsWlp findSearchwlparamsWlp(Set<WlparamsWlp> wlparamsWlp, String paramSearch) {
        return wlparamsWlp.stream().filter(wlparamsWlp1 -> {
            return wlparamsWlp1.getId().getWlpCode().equals(paramSearch);
        }).findFirst().orElse(null);
    }

    private void loadSendMailConfig(DefaultRecord.SendMail sendMail) {
        Set<WlparamsWlp> wlparamsWlpList = wlparamsWlpRepository.findByWlparamsWlp(UUID.fromString(sendMail.company()),
                sendMail.sequence());

        if (CollectionUtils.isEmpty(wlparamsWlpList))
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Send mail config not found.");

        WlparamsWlp wlpHost = findSearchwlparamsWlp(wlparamsWlpList, "HOST");
        WlparamsWlp wlpPort = findSearchwlparamsWlp(wlparamsWlpList, "PORT");
        WlparamsWlp wlpUsername = findSearchwlparamsWlp(wlparamsWlpList, "USERNAME");
        WlparamsWlp wlpPassword = findSearchwlparamsWlp(wlparamsWlpList, "PASSWORD");

        if (wlpHost == null || wlpPort == null || wlpUsername == null || wlpPassword == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "All email config has not been set.");

        this.sendMailConfig = DefaultRecord.SendMailConfig.builder()
                .host(wlpHost.getId().getWlpValue())
                .port(Integer.parseInt(wlpPort.getId().getWlpValue()))
                .username(wlpUsername.getId().getWlpValue())
                .password(wlpPassword.getId().getWlpValue())
                .build();
    }

    private void loadJavaMailSenderImpl() {
        this.mailSender = new JavaMailSenderImpl();
        this.mailSender.setHost(this.sendMailConfig.host());
        this.mailSender.setPort(this.sendMailConfig.port());
        this.mailSender.setUsername(this.sendMailConfig.username());
        this.mailSender.setPassword(this.sendMailConfig.password());

        // Set additional properties if needed
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "false");
        props.put("mail.smtp.ssl.enable", "true");
    }

    public StringBuilder createEmailHeader() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("    <style>");
        stringBuilder.append("        /* Estilos gerais */");
        stringBuilder.append("        body {");
        stringBuilder.append("            font-family: Arial, sans-serif;");
        stringBuilder.append("            margin: 0;");
        stringBuilder.append("            padding: 0;");
        stringBuilder.append("            background-color: #f6f6f6;");
        stringBuilder.append("        }");
        stringBuilder.append("        .container {");
        stringBuilder.append("            max-width: 800px;");
        stringBuilder.append("            margin: 0 auto;");
        stringBuilder.append("            padding: 20px;");
        stringBuilder.append("            background-color: #ffffff;");
        stringBuilder.append("            border-radius: 5px;");
        stringBuilder.append("            box-shadow: 0px 2px 10px rgba(0, 0, 0, 0.1);");
        stringBuilder.append("        }");
        stringBuilder.append("        /* Cabeçalho */");
        stringBuilder.append("        .header {");
        stringBuilder.append("            display: flex;");
        stringBuilder.append("            align-items: center;");
        stringBuilder.append("            justify-content: space-between;");
        stringBuilder.append("            margin-bottom: 30px;");
        stringBuilder.append("            background-color: #2158ac;");
        stringBuilder.append("            color: #ffffff;");
        stringBuilder.append("            padding: 20px;");
        stringBuilder.append("            border-radius: 5px 5px 0 0;");
        stringBuilder.append("        }");
        stringBuilder.append("        .header__logo {");
        stringBuilder.append("            max-width: 150px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .header__reservation-info {");
        stringBuilder.append("            text-align: right;");
        stringBuilder.append("        }");
        stringBuilder.append("        .header__reservation-info p {");
        stringBuilder.append("            margin: 5px 0;");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .header__reservation-info strong {");
        stringBuilder.append("            color: #f2c94c;");
        stringBuilder.append("        }");
        stringBuilder.append("        .header_customer-info p {");
        stringBuilder.append("            margin: 5px 0;");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("        }");
        stringBuilder.append("        /* Corpo */");
        stringBuilder.append("        .body {");
        stringBuilder.append("            margin-bottom: 30px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .title-confirmation {");
        stringBuilder.append("            text-align: center;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item {");
        stringBuilder.append("            margin-bottom: 20px;");
        stringBuilder.append("            padding: 20px;");
        stringBuilder.append("            background-color: #f5f5f5;");
        stringBuilder.append("            border-radius: 5px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__title {");
        stringBuilder.append("            margin: 0;");
        stringBuilder.append("            font-size: 18px;");
        stringBuilder.append("            color: #333333;");
        stringBuilder.append("            display: flex;");
        stringBuilder.append("            align-items: center;");
        stringBuilder.append("            margin-bottom: 5px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__title i {");
        stringBuilder.append("            margin-right: 10px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__info {");
        stringBuilder.append("            margin-top: 20px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__column {");
        stringBuilder.append("            display: grid;");
        stringBuilder.append("            grid-template-columns: 1fr 1fr;");
        stringBuilder.append("            gap: 10px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__column p {");
        stringBuilder.append("            margin: 0;");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            display: flex;");
        stringBuilder.append("            align-items: center;");
        stringBuilder.append("        }");
        stringBuilder.append("        @media (max-width: 767px) {");
        stringBuilder.append("            .tour-item__column {");
        stringBuilder.append("                display: contents;");
        stringBuilder.append("                grid-template-columns: 1fr 1fr;");
        stringBuilder.append("                gap: 10px;");
        stringBuilder.append("                color: #555555;");
        stringBuilder.append("            }");
        stringBuilder.append("            .tour-item__column p {");
        stringBuilder.append("                margin: 10px 0;");
        stringBuilder.append("            }");
        stringBuilder.append("        }");
        stringBuilder.append("        .tour-item__column p i {");
        stringBuilder.append("            margin-right: 10px;");
        stringBuilder.append("        }");
        stringBuilder.append("        /* Rodapé */");
        stringBuilder.append("        .footer {");
        stringBuilder.append("            text-align: center;");
        stringBuilder.append("            background-color: #2158ac;");
        stringBuilder.append("            color: #ffffff;");
        stringBuilder.append("            padding: 20px;");
        stringBuilder.append("            border-radius: 0 0 5px 5px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .footer__logo {");
        stringBuilder.append("            max-width: 150px;");
        stringBuilder.append("            margin-bottom: 10px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .footer__info {");
        stringBuilder.append("            margin-bottom: 10px;");
        stringBuilder.append("            font-size: 12px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .footer __info p {");
        stringBuilder.append("            margin:");
        stringBuilder.append("                5px 0;");
        stringBuilder.append("        }");
        stringBuilder.append("        strong {");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("        }");
        stringBuilder.append("        label {");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("        }");
        stringBuilder.append("        .iconfooter {");
        stringBuilder.append("            font-size: 30px;");
        stringBuilder.append("            margin: 5px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .title_item_14 {");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("            font-weight: 600;");
        stringBuilder.append("            margin-bottom: 5px;");
        stringBuilder.append("        }");
        stringBuilder.append("        .description_item_14 {");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("        }");
        stringBuilder.append("        .title_itinerary {");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("            font-weight: 600;");
        stringBuilder.append("        .sub_title_itinerary {");
        stringBuilder.append("            font-size: 14px;");
        stringBuilder.append("            color: #555555;");
        stringBuilder.append("            font-weight: 400;");
        stringBuilder.append("        }");
        stringBuilder.append("        .hr-doted {");
        stringBuilder.append("            border-top: 1px dashed #555555;");
        stringBuilder.append("        } ");
        stringBuilder.append("    </style>");

        return stringBuilder;
    }

    public void sendEmail(DefaultRecord.SendMail sendMail) {
        try {
            loadSendMailConfig(sendMail);

            loadJavaMailSenderImpl();

            // Create a MimeMessage
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Set email details
            helper.setFrom(new InternetAddress(sendMail.from(), sendMail.fromName()));
            helper.setFrom(sendMail.from());
            helper.setTo(sendMail.to());

            if (StringUtils.hasText(sendMail.cc()))
                helper.setCc(sendMail.cc());

            if (StringUtils.hasText(sendMail.bcc()))
                helper.setBcc(sendMail.bcc());

            helper.setSubject(sendMail.subject());

            // Set the email body as HTML
            helper.setText(sendMail.body(), true); // The second parameter "true" indicates HTML content

            this.mailSender.send(message);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}
