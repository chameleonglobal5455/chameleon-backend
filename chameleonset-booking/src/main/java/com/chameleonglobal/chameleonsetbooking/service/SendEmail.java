package com.chameleonglobal.chameleonsetbooking.service;

import jakarta.activation.DataHandler;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.logging.Level;

@Component
public class SendEmail {

    final JavaMailSender mailSender;

    public SendEmail(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendBookingConfirmationEmail(String subject, String from, String fromName, String[] to, String[] cc, String[] bcc, StringBuilder emailBody) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            if (cc != null)
                if (cc.length > 0)
                    helper.setCc(cc);
            if (bcc != null)
                if (bcc.length > 0)
                    helper.setBcc(bcc);

            helper.setFrom(new InternetAddress(from, fromName));
            helper.setSubject(subject);

            message.setHeader("Content-Type", "text/html; charset=iso-8859-1");
            message.setContentLanguage(new String[]{"pt-br"});
            message.setContent(emailBody.toString(), "text/html; charset=iso-8859-1");
            message.setSentDate(new Date());
            message.setDataHandler(new DataHandler(emailBody.toString(), "text/html; charset=iso-8859-1"));

            mailSender.send(message);
        } catch (Exception e) {
            java.util.logging.Logger.getLogger(this.getClass().getName()).log(Level.INFO, "Send email error : " + e.getMessage());
        }
    }

}
