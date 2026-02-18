package com.chameleonglobal.chameleonsetcontroller.service;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcontroller.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcontroller.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetcontroller.domain.model.*;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ControllerService {
    private static final Logger logger = LoggerFactory.getLogger(ControllerService.class);

    private final CompanyComRepository companyComRepository;
    private final ContactusCusRepository contactusCusRepository;
    private final CompanyuserCouRepository companyuserCouRepository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyuserlogCulRepository companyuserlogCulRepository;
    private final SendEmail sendEmail;
    private final MessageSource messageSource;
    final SendEmailAzure sendEmailAzure;
    final BookingBokRepository bookingBookRepository;
    private final LibraryCommons libraryCommons;

    public ControllerService(CompanyComRepository companyComRepository, ContactusCusRepository contactusCusRepository, CompanyuserCouRepository companyuserCouRepository, PasswordEncoder passwordEncoder, CompanyuserlogCulRepository companyuserlogCulRepository, SendEmail sendEmail, MessageSource messageSource, SendEmailAzure sendEmailAzure, BookingBokRepository bookingBookRepository, LibraryCommons libraryCommons) {
        this.companyComRepository = companyComRepository;
        this.contactusCusRepository = contactusCusRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.passwordEncoder = passwordEncoder;
        this.companyuserlogCulRepository = companyuserlogCulRepository;
        this.sendEmail = sendEmail;
        this.messageSource = messageSource;
        this.sendEmailAzure = sendEmailAzure;
        this.bookingBookRepository = bookingBookRepository;
        this.libraryCommons = libraryCommons;
    }

    private CompanyCom validateCompany(DefaultRecord.Company company) {
        if (company == null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Object Company is null");

        CompanyCom companyCom = companyComRepository.findCompanyCom(company.id(),
                company.sequence());

        if (companyCom == null)
            throw new ChameleonException(HttpStatusCode.valueOf(404), "Company not found");

        return companyCom;
    }

    private void validateUserOnSignUp(DefaultRecord.CompanyUser companyUser) {
        CompanyuserCou companyuserCou = this.companyuserCouRepository.findByCouUsername(companyUser.username());
        if (companyuserCou != null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Username already exists");

        companyuserCou = this.companyuserCouRepository.findByCouEmail(companyUser.email());
        if (companyuserCou != null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Email already registered");
    }

    public DefaultRecord.ContactUs contactUs(DefaultRecord.ContactUs contactUs) {
        CompanyCom companyCom = validateCompany(contactUs.company());

        ContactusCus contactusCus = new ContactusCus(
                new ContactusCusId(
                        UUID.randomUUID(),
                        contactUs.company().id(),
                        contactUs.company().sequence()
                ),
                new CompanyCom(companyCom.getId()),
                LocalDateTime.now(),
                contactUs.name(),
                contactUs.email(),
                contactUs.phone(),
                contactUs.message(),
                false
        );

        this.contactusCusRepository.save(contactusCus);

        return convertContactUs(contactusCus);
    }

    private DefaultRecord.ContactUs convertContactUs(ContactusCus contactusCus) {
        return DefaultRecord.ContactUs.builder()
                .company(DefaultRecord.Company.builder()
                        .id(contactusCus.getId().getCusCompany())
                        .sequence(contactusCus.getId().getCusCompanySequence())
                        .build())
                .id(contactusCus.getId().getCusId())
                .date(contactusCus.getCusDate())
                .name(contactusCus.getCusName())
                .email(contactusCus.getCusEmail())
                .phone(contactusCus.getCusPhone())
                .message(contactusCus.getCusMessage())
                .build();
    }

    public DefaultRecord.CompanyUser signUp(DefaultRecord.CompanyUser companyUser) {
        CompanyCom companyCom = validateCompany(companyUser.company());

        validateUserOnSignUp(companyUser);

        CompanyuserCou companyuserCou = new CompanyuserCou(
                new CompanyuserCouId(UUID.randomUUID(),
                        companyUser.company().id(),
                        companyUser.company().sequence()),
                companyCom,
                companyUser.firstName(),
                companyUser.lastName(),
                companyUser.phone(),
                companyUser.email(),
                companyUser.username(),
                passwordEncoder.encode(companyUser.password()),
                companyUser.role().code,
                companyUser.enabled(),
                LocalDateTime.now(),
                LocalDateTime.now(),
                null,
                companyUser.aditionalService(),
                null,
                Constants.MARKUP_TYPE.PERCENT.code,
                BigDecimal.ZERO,
                Constants.MARKUP_TYPE.PERCENT.code,
                BigDecimal.ZERO,
                Constants.MARKUP_TYPE.PERCENT.code,
                BigDecimal.ZERO,
                Constants.MARKUP_TYPE.PERCENT.code,
                BigDecimal.ZERO,
                Constants.MARKUP_TYPE.PERCENT.code,
                BigDecimal.ZERO
        );

        this.companyuserCouRepository.save(companyuserCou);

        this.companyuserlogCulRepository.save(new CompanyuserlogCul(
                new CompanyuserlogCulId(
                        LocalDateTime.now(),
                        companyuserCou.getId().getCouCompany(),
                        companyuserCou.getId().getCouCompanySeq(),
                        companyuserCou.getId().getCouId()
                ),
                companyuserCou,
                "SIGN-UP",
                "SIGN-UP"
        ));

        //We will send an e-mail to the user with registration
        sendConfirmRegistrationEmail(companyCom, companyUser);

        return convertCompanyUser(companyuserCou);
    }

    private void sendConfirmRegistrationEmail(CompanyCom companyCom, DefaultRecord.CompanyUser companyUser) {
        Locale locale = new Locale(Constants.LANGUAGES_CODE.EN.code);

        sendEmailAzure.sendEmail(new DefaultRecord.SendMail(
                companyCom.getId().getComId().toString(),
                companyCom.getId().getComSequence(),
                "REGISTER_CONFIRMATION",
                "admin@staydiumtravel.com",
                companyCom.getComName(),
                companyUser.email(),
                null,
                "alex@chameleon.global,alex@chameleon.global",
                "Welcome to " + companyCom.getComName() + " - Your Account is Ready!",
                createConfirmRegistrationEmailBody(companyCom, companyUser, locale).toString()
        ));


    }

    private StringBuilder createConfirmRegistrationEmailBody(CompanyCom companyCom, DefaultRecord.CompanyUser companyUser, Locale locale) {
        StringBuilder body = new StringBuilder();
        body.append("<!DOCTYPE html>");
        body.append("    <html lang=\"en\">");
        body.append("    <head>");
        body.append("      <meta charset=\"UTF-8\">");
        body.append("      <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        body.append("      <title>Welcome to StayStadium</title>");
        body.append("      <style>");
        body.append("        body {");
        body.append("          font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
        body.append("          line-height: 1.6;");
        body.append("          color: #333;");
        body.append("          max-width: 800px;");
        body.append("          margin: 0 auto;");
        body.append("          padding: 20px;");
        body.append("          background-color: #f8fafc;");
        body.append("        }");
        body.append("        .container {");
        body.append("          background: white;");
        body.append("          border-radius: 12px;");
        body.append("          padding: 40px;");
        body.append("          box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);");
        body.append("        }");
        body.append("        .header {");
        body.append("          text-align: center;");
        body.append("          margin-bottom: 40px;");
        body.append("          padding-bottom: 20px;");
        body.append("          border-bottom: 3px solid #3b82f6;");
        body.append("        }");
        body.append("        .logo {");
        body.append("          font-size: 28px;");
        body.append("          font-weight: bold;");
        body.append("          color: #1e40af;");
        body.append("          margin-bottom: 10px;");
        body.append("        }");
        body.append("        .welcome-title {");
        body.append("          color: #1e40af;");
        body.append("          font-size: 24px;");
        body.append("          margin-bottom: 20px;");
        body.append("          text-align: center;");
        body.append("        }");
        body.append("        .user-info {");
        body.append("          background: linear-gradient(135deg, #3b82f6 0%, #1d4ed8 100%);");
        body.append("          color: white;");
        body.append("          padding: 30px;");
        body.append("          border-radius: 8px;");
        body.append("          margin: 30px 0;");
        body.append("        }");
        body.append("        .user-info h3 {");
        body.append("          margin-top: 0;");
        body.append("          font-size: 20px;");
        body.append("          margin-bottom: 20px;");
        body.append("        }");
        body.append("        .info-grid {");
        body.append("          display: grid;");
        body.append("          grid-template-columns: 1fr 1fr;");
        body.append("          gap: 15px;");
        body.append("        }");
        body.append("        .info-item {");
        body.append("          background: rgba(255, 255, 255, 0.1);");
        body.append("          padding: 15px;");
        body.append("          border-radius: 6px;");
        body.append("          backdrop-filter: blur(10px);");
        body.append("        }");
        body.append("        .info-label {");
        body.append("          font-size: 12px;");
        body.append("          text-transform: uppercase;");
        body.append("          letter-spacing: 1px;");
        body.append("          opacity: 0.8;");
        body.append("          margin-bottom: 5px;");
        body.append("        }");
        body.append("        .info-value {");
        body.append("          font-size: 16px;");
        body.append("          font-weight: 600;");
        body.append("        }");
        body.append("        .features {");
        body.append("          margin: 30px 0;");
        body.append("        }");
        body.append("        .feature-item {");
        body.append("          display: flex;");
        body.append("          align-items: center;");
        body.append("          margin-bottom: 15px;");
        body.append("          padding: 15px;");
        body.append("          background: #f1f5f9;");
        body.append("          border-radius: 8px;");
        body.append("        }");
        body.append("        .feature-icon {");
        body.append("          width: 24px;");
        body.append("          height: 24px;");
        body.append("          background: #3b82f6;");
        body.append("          border-radius: 50%;");
        body.append("          margin-right: 15px;");
        body.append("          display: flex;");
        body.append("          align-items: center;");
        body.append("          justify-content: center;");
        body.append("          color: white;");
        body.append("          font-weight: bold;");
        body.append("        }");
        body.append("        .cta-button {");
        body.append("          display: inline-block;");
        body.append("          background: linear-gradient(135deg, #3b82f6 0%, #1d4ed8 100%);");
        body.append("          color: white;");
        body.append("          padding: 15px 30px;");
        body.append("          text-decoration: none;");
        body.append("          border-radius: 8px;");
        body.append("          font-weight: 600;");
        body.append("          text-align: center;");
        body.append("          margin: 20px 0;");
        body.append("          transition: transform 0.2s;");
        body.append("        }");
        body.append("        .cta-button:hover {");
        body.append("          transform: translateY(-2px);");
        body.append("        }");
        body.append("        .footer {");
        body.append("          text-align: center;");
        body.append("          margin-top: 40px;");
        body.append("          padding-top: 20px;");
        body.append("          border-top: 1px solid #e2e8f0;");
        body.append("          color: #64748b;");
        body.append("          font-size: 14px;");
        body.append("        }");
        body.append("        @media (max-width: 600px) {");
        body.append("          .info-grid {");
        body.append("            grid-template-columns: 1fr;");
        body.append("          }");
        body.append("          .container {");
        body.append("            padding: 20px;");
        body.append("          }");
        body.append("        }");
        body.append("      </style>");
        body.append("    </head>");
        body.append("    <body>");
        body.append("      <div class=\"container\">");
        body.append("        <div class=\"header\">");
        body.append("          <div class=\"logo\">");
        body.append("            <img src=\"https://staydium-travel.s3.us-east-2.amazonaws.com/images/logo/logo_192_85.webp\" alt=\"Logo\" style=\"height: 85px;\">");
        body.append("          </div>");
        body.append("          <p style=\"margin: 0; color: #64748b;\">You customize your dreams, we deliver the experience</p>");
        body.append("        </div>");

        body.append("        <h1 class=\"welcome-title\">Welcome to ").append(companyCom.getComName()).append(", ").append(companyUser.firstName()).append(" ").append(companyUser.lastName()).append("! 🎉</h1>");
        body.append("        ");
        body.append("        <p style=\"font-size: 16px; margin-bottom: 20px; text-align: center;\">");
        body.append("          Thank you for joining ").append(companyCom.getComName()).append("! Your account has been successfully created and you're now ready to explore and book tickets for the most exciting events.");
        body.append("        </p>");

        body.append("        <div class=\"user-info\">");
        body.append("          <h3>📋 Your Account Details</h3>");
        body.append("          <div class=\"info-grid\">");
        body.append("            <div class=\"info-item\">");
        body.append("              <div class=\"info-label\">Full Name</div>");
        body.append("              <div class=\"info-value\">").append(companyUser.firstName()).append(" ").append(companyUser.lastName()).append("</div>");
        body.append("            </div>");
        body.append("            <div class=\"info-item\">");
        body.append("              <div class=\"info-label\">Username</div>");
        body.append("              <div class=\"info-value\">").append(companyUser.username()).append("</div>");
        body.append("            </div>");
        body.append("            <div class=\"info-item\">");
        body.append("              <div class=\"info-label\">Email Address</div>");
        body.append("              <div class=\"info-value\">").append(companyUser.email()).append("</div>");
        body.append("            </div>");
        body.append("            <div class=\"info-item\">");
        body.append("              <div class=\"info-label\">Phone Number</div>");
        body.append("              <div class=\"info-value\">").append(companyUser.phone()).append("</div>");
        body.append("            </div>");
        body.append("          </div>");
        body.append("        </div>");

        body.append("        <div style=\"text-align: center;\">");
        body.append("          <a href=\"https://").append(companyCom.getComDomainname()).append("/\" class=\"cta-button\">🚀 Start Exploring Events</a>");
        body.append("        </div>");

        body.append("        <div style=\"background: #fef3c7; padding: 20px; border-radius: 8px; margin: 30px 0; border-left: 4px solid #f59e0b;\">");
        body.append("          <h4 style=\"color: #92400e; margin-top: 0;\">🔐 Important Security Information</h4>");
        body.append("          <p style=\"color: #92400e; margin-bottom: 0;\">");
        body.append("            <strong>Your temporary password:</strong> ").append(companyUser.password()).append("<br>");
        body.append("            Please log in and change your password immediately for security purposes.");
        body.append("          </p>");
        body.append("        </div>");

        body.append("        <div class=\"footer\">");
        body.append("          <p><strong>Need Help?</strong></p>");
        body.append("          <p>Contact our support team at <a href=\"mailto:").append(companyCom.getComEmail()).append("\" style=\"color: #3b82f6;\">").append(companyCom.getComEmail()).append("</a></p>");
        body.append("          <p style=\"margin-top: 20px;\">");
        body.append("            ©").append(LocalDate.now().getYear()).append(" ").append(companyCom.getComName()).append(". All rights reserved.<br>");
        body.append("            This email was sent to ").append(companyCom.getComEmail());
        body.append("          </p>");
        body.append("        </div>");
        body.append("      </div>");
        body.append("    </body>");
        body.append("    </html>");

        return body;
    }

    private DefaultRecord.CompanyUser convertCompanyUser(CompanyuserCou companyuserCou) {
        return DefaultRecord.CompanyUser.builder()
                .company(DefaultRecord.Company.builder()
                        .id(companyuserCou.getId().getCouCompany())
                        .sequence(companyuserCou.getId().getCouCompanySeq())
                        .build())
                .id(companyuserCou.getId().getCouId())
                .firstName(companyuserCou.getCouFirstname())
                .lastName(companyuserCou.getCouLastname())
                .phone(companyuserCou.getCouPhone())
                .email(companyuserCou.getCouEmail())
                .username(companyuserCou.getCouUsername())
                .password(companyuserCou.getCouPassword())
                .role(Arrays.stream(Constants.USER_ROLE.values())
                        .filter(e -> e.code.equals(companyuserCou.getConRole()))
                        .findFirst().orElse(Constants.USER_ROLE.USER))
                .enabled(companyuserCou.getCouEnabled())
                .build();
    }

    private DefaultRecord.CompanyUserLogin convertCompanyUserLogin(CompanyuserCou companyuserCou) {
        return DefaultRecord.CompanyUserLogin.builder()
                .company(DefaultRecord.Company.builder()
                        .id(companyuserCou.getId().getCouCompany())
                        .sequence(companyuserCou.getId().getCouCompanySeq())
                        .build())
                .id(companyuserCou.getId().getCouId())
                .firstName(companyuserCou.getCouFirstname())
                .lastName(companyuserCou.getCouLastname())
                .role(Arrays.stream(Constants.USER_ROLE.values())
                        .filter(e -> e.code.equals(companyuserCou.getConRole()))
                        .findFirst().orElse(Constants.USER_ROLE.USER))
                .paymentType(Arrays.stream(Constants.PAYMENT_TYPE.values())
                        .filter(e -> e.onDB.equals(companyuserCou.getCompanyCom().getComPaymenttype()))
                        .findFirst().orElse(Constants.PAYMENT_TYPE.CREDIT_CARD))
                .aditionalService(companyuserCou.isCouAdditionalServices())
                .build();
    }

    public DefaultRecord.CompanyUserLogin login(String companyId, String username, String password) {
        CompanyuserCou companyuserCou = companyuserCouRepository.findLogin(UUID.fromString(companyId), username);
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatusCode.valueOf(401), "Username not found.");

        if (!passwordEncoder.matches(password, companyuserCou.getCouPassword()))
            throw new ChameleonException(HttpStatusCode.valueOf(401), "Password not match.");

        this.companyuserlogCulRepository.save(new CompanyuserlogCul(
                new CompanyuserlogCulId(
                        LocalDateTime.now(),
                        companyuserCou.getId().getCouCompany(),
                        companyuserCou.getId().getCouCompanySeq(),
                        companyuserCou.getId().getCouId()
                ),
                companyuserCou,
                "LOGIN",
                "LOGIN"
        ));

        return convertCompanyUserLogin(companyuserCou);
    }

    public DefaultRecord.CompanyUserLogin updatePassword(DefaultRecord.UpdatePassword updatePassword) {
        CompanyuserCou companyuserCou = companyuserCouRepository.findLoginById(updatePassword.company().id(),
                updatePassword.company().sequence(), updatePassword.id());
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatusCode.valueOf(404), "Username not found.");

        companyuserCou.setCouPassword(passwordEncoder.encode(updatePassword.newPassword()));
        this.companyuserCouRepository.save(companyuserCou);

        this.companyuserlogCulRepository.save(new CompanyuserlogCul(
                new CompanyuserlogCulId(
                        LocalDateTime.now(),
                        companyuserCou.getId().getCouCompany(),
                        companyuserCou.getId().getCouCompanySeq(),
                        companyuserCou.getId().getCouId()
                ),
                companyuserCou,
                "UPDATE_PASSWORD",
                "UPDATE_PASSWORD"
        ));

        return convertCompanyUserLogin(companyuserCou);
    }

    public DefaultRecord.ForgotPassword forgotPasswordEmail(DefaultRecord.ForgotPassword forgotPassword) {
        CompanyuserCou companyuserCou = companyuserCouRepository.findLogin(forgotPassword.company().id(), forgotPassword.username());
        if (companyuserCou == null) {
            //Search by email
            companyuserCou = companyuserCouRepository.findLoginByEmail(forgotPassword.company().id(),
                    forgotPassword.company().sequence(), forgotPassword.username());

            if (companyuserCou == null)
                throw new ChameleonException(HttpStatusCode.valueOf(401), "User not found.");
        }

        Locale locale = new Locale(forgotPassword.language() != null ? forgotPassword.language().code : Constants.LANGUAGES_CODE.EN.code);

        sendEmailAzure.sendEmail(new DefaultRecord.SendMail(
                forgotPassword.company().id().toString(),
                forgotPassword.company().sequence(),
                "BCC_FORGOT_PASSWORD",
                "admin@staydiumtravel.com",
                companyuserCou.getCompanyCom().getComName(),
                companyuserCou.getCouEmail(),
                null,
                null,
                companyuserCou.getCompanyCom().getComName() + " - " + "Reset your password",
                createForgotPasswrodEmailBody(companyuserCou, locale).toString()
        ));

        return forgotPassword;
    }

    private StringBuilder createForgotPasswrodEmailBody(CompanyuserCou companyuserCou, Locale locale) {
        //Default CTS Logo for bookings
        String logoCompany = companyuserCou.getCompanyCom().getComLogoheader();
        String altLogo = companyuserCou.getCompanyCom().getComName();

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<!DOCTYPE html>");
        stringBuilder.append("<html lang=\"en\">");
        stringBuilder.append("<head>");
        stringBuilder.append("    <meta charset=\"UTF-8\">");
        stringBuilder.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        stringBuilder.append("    <title>").append("Reset your password").append("</title>");
        stringBuilder.append("    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css\">");
        stringBuilder.append(this.sendEmail.createEmailHeader());
        stringBuilder.append("</head>");
        stringBuilder.append("<body>");
        stringBuilder.append("    <div class=\"container\">");
        stringBuilder.append("        <div class=\"header\">");
        stringBuilder.append("            <img src=\"").append(logoCompany).append("\" alt=\"").append(altLogo).append("\"");
        stringBuilder.append("                class=\"header__logo\">");
        stringBuilder.append("            <div class=\"header__reservation-info\">");
        stringBuilder.append("            </div>");
        stringBuilder.append("        </div>");
        stringBuilder.append("        <div class=\"body\">");
        stringBuilder.append("            <div class=\"title-confirmation\">");
        stringBuilder.append("                <h2>").append("Reset your password").append("</h2>");
        stringBuilder.append("            </div>");

        stringBuilder.append("            <div class=\"tour-item\" style=\"background-color: #eadede;\">");
        stringBuilder.append("            </div>");

        stringBuilder.append("            <h3 class=\"tour-item__title\">Dear").append(companyuserCou.getCouFirstname()).append(" ")
                .append(companyuserCou.getCouLastname()).append(",</h3>");

        stringBuilder.append("            <p>This email has been sent in order to reset the password of your account</p>");
        stringBuilder.append("            <p>To change your password, click the link below or you can also copy and paste this link into your browser:</p>");
        stringBuilder.append("            <p><strong>Username:").append(companyuserCou.getCouUsername()).append("</strong></p>");
        stringBuilder.append("            <p><strong>Link do reset: <a href='https://").append(companyuserCou.getCompanyCom().getComDomainname())
                .append("/reset_password?hash=").append(companyuserCou.getId().getCouId())
                .append("'/></strong></p>");

        stringBuilder.append("            <p>Please note that you have a limited time to perform the password change and also that, through this email, you can change the password only once.</p>");
        stringBuilder.append("            <p>If you did not request to reset your password and if you think the integrity of your account on ")
                .append(companyuserCou.getCompanyCom().getComDomainname())
                .append(" may have been compromised, we suggest you to contact our Support staff.</p>");

        stringBuilder.append("        </div>");

        String address = null;
        String cityName = null;
        String countryName = null;
        String phoneNumber = null;
        String email = null;
        if (companyuserCou.getCompanyCom().getComAddress1() != null) {
            if (StringUtils.hasText(companyuserCou.getCompanyCom().getComAddress1()))
                address = companyuserCou.getCompanyCom().getComAddress1();

            if (companyuserCou.getCompanyCom().getComCity() != null) {
                cityName = companyuserCou.getCompanyCom().getComCity().getCitNameEn();
                countryName = companyuserCou.getCompanyCom().getComCity().getCitCountry().getCtrNameEn();
            }

            if (StringUtils.hasText(companyuserCou.getCompanyCom().getComPhone()))
                phoneNumber = companyuserCou.getCompanyCom().getComPhone();

            if (StringUtils.hasText(companyuserCou.getCompanyCom().getComEmail()))
                email = companyuserCou.getCompanyCom().getComEmail();
        }

        stringBuilder.append("        <div class=\"footer\">");
        stringBuilder.append("            <img src=\"").append(logoCompany).append("\" alt=\"").append(altLogo).append("\"");
        stringBuilder.append("                class=\"footer__logo\">");
        stringBuilder.append("            <div class=\"footer__info\">");
        stringBuilder.append("                <p>")
                .append(address == null ? "" : address)
                .append(address == null ? "" : ", ")
                .append(cityName == null ? "" : cityName)
                .append(cityName == null ? "" : ", ")
                .append(countryName == null ? "" : countryName)
                .append("</p>");
        stringBuilder.append("                <p>")
                .append(phoneNumber == null ? "" : phoneNumber)
                .append(phoneNumber == null ? "" : " | ")
                .append(email == null ? "" : email)
                .append("</p>");
        stringBuilder.append("                <p>");

        if (StringUtils.hasText(companyuserCou.getCompanyCom().getComFacebook()))
            stringBuilder.append("<a href=\"").append(companyuserCou.getCompanyCom().getComFacebook()).append("\"><i class=\"fab fa-facebook iconfooter\"></i></a>");

        if (StringUtils.hasText(companyuserCou.getCompanyCom().getComYoutube()))
            stringBuilder.append("<a href=\"").append(companyuserCou.getCompanyCom().getComYoutube()).append("\"><i class=\"fab fa-youtube iconfooter\"></i></a>");

        if (StringUtils.hasText(companyuserCou.getCompanyCom().getComInstagram()))
            stringBuilder.append("<a href=\"").append(companyuserCou.getCompanyCom().getComInstagram()).append("\"><i class=\"fab fa-instagram iconfooter\"></i></a>");

        if (StringUtils.hasText(companyuserCou.getCompanyCom().getComX()))
            stringBuilder.append("<a href=\"").append(companyuserCou.getCompanyCom().getComX()).append("\"><i class=\"fab fa-linkedin iconfooter\"></i></a>");

        stringBuilder.append("                </p>");
        stringBuilder.append("            </div>");
        stringBuilder.append("        </div>");
        stringBuilder.append("    </div>");
        stringBuilder.append("</body>");
        stringBuilder.append("</html>");

        return stringBuilder;
    }

    public List<DefaultRecord.CompanyMaintenance> listClient(String companyId, int companySequence) {
        List<DefaultRecord.CompanyMaintenance> companyMaintenance = null;

        List<CompanyCom> companyComList = companyComRepository.findCompanyComB2B(UUID.fromString(companyId));
        if (!CollectionUtils.isEmpty(companyComList))
            companyMaintenance = new ArrayList<>(companyComList.stream().map(this::convertToCompanyMaintenance).toList());

        return companyMaintenance;
    }

    public List<DefaultRecord.CompanyMaintenance> listClientWL(String companyId, int companySequence) {
        List<DefaultRecord.CompanyMaintenance> companyMaintenance = null;

        List<CompanyCom> companyComList = companyComRepository.findCompanyComB2BWL(UUID.fromString(companyId));
        if (!CollectionUtils.isEmpty(companyComList))
            companyMaintenance = new ArrayList<>(companyComList.stream().map(this::convertToCompanyMaintenance).toList());

        return companyMaintenance;
    }

    private DefaultRecord.CompanyMaintenance convertToCompanyMaintenance(CompanyCom companyCom) {
        return new DefaultRecord.CompanyMaintenance(
                companyCom.getId().getComId(),
                companyCom.getId().getComSequence(),
                companyCom.getComName(),
                Arrays.stream(Constants.COMPANY_TYPE.values())
                        .filter(e -> e.name().equals(companyCom.getComType()))
                        .findFirst().orElse(Constants.COMPANY_TYPE.B2B),
                new DefaultRecord.LogoOption(
                        companyCom.getComLogoheader(),
                        companyCom.getComLogofooter()
                ),
                new DefaultRecord.Address(
                        companyCom.getComAddress1(),
                        companyCom.getComAddress2(),
                        companyCom.getComCity().getCitNameEn(),
                        companyCom.getComPostalcode(),
                        companyCom.getComCity().getCitCountry() != null ? companyCom.getComCity().getCitCountry().getCtrNameEn() : "null",
                        companyCom.getComLatitude(),
                        companyCom.getComLongitude()
                ),
                companyCom.getComPhone(),
                companyCom.getComEmail(),
                companyCom.getComOfficehours(),
                companyCom.getComDefaultForB2c(),
                new DefaultRecord.SocialMedia(
                        companyCom.getComFacebook(),
                        companyCom.getComInstagram(),
                        companyCom.getComX(),
                        companyCom.getComTiktok(),
                        companyCom.getComYoutube()
                ),
                new DefaultRecord.MarkupGeral(
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyCom.getComMkpTicketType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyCom.getComMkpTicketValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyCom.getComMkpFlightType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyCom.getComMkpFlightValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyCom.getComMkpTourType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyCom.getComMkpTourValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyCom.getComMkpTransferType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyCom.getComMkpTransferValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyCom.getComMkpHotelType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyCom.getComMkpHotelValue()
                        )
                ),
                null,
                null,
                companyCom.getComSalesCurrency(),
                Arrays.stream(Constants.PAYMENT_TYPE.values())
                        .filter(e -> e.onDB.equals(companyCom.getComPaymenttype()))
                        .findFirst().orElse(Constants.PAYMENT_TYPE.CREDIT_CARD),
                companyCom.getComPaymentgateway(),
                companyCom.getComEnabled(),
                companyCom.getComRegistration(),
                companyCom.getComLastupdate(),
                companyCom.getComDomainname(),
                companyCom.getComIntegrationkey()
        );
    }

    private CompanyCom convertToCompanyCom(CompanyCom companyCom, DefaultRecord.CompanyMaintenance companyMaintenance,
                                           UUID companyId, Integer sequence) {
        if (companyCom == null)
            companyCom = new CompanyCom();

        companyCom.setId(new CompanyComId(companyId, sequence));
        companyCom.setComName(companyMaintenance.name());
        companyCom.setComType(companyMaintenance.type().name());
        companyCom.setComLogoheader(companyMaintenance.logo().logoHeader());
        companyCom.setComLogofooter(companyMaintenance.logo().logoFooter());
        companyCom.setComAddress1(companyMaintenance.address().line1());
        companyCom.setComAddress2(companyMaintenance.address().line2());
        companyCom.setComCity(new CityCit(UUID.fromString(companyMaintenance.address().city())));
        companyCom.setComPostalcode(companyMaintenance.address().postalCode());
        companyCom.setComLatitude(companyMaintenance.address().latitude());
        companyCom.setComLongitude(companyMaintenance.address().longitude());
        companyCom.setComPhone(companyMaintenance.phone());
        companyCom.setComEmail(companyMaintenance.email());
        companyCom.setComOfficehours(companyMaintenance.officeHours());
        companyCom.setComDefaultForB2c(companyMaintenance.defaultForB2C());
        companyCom.setComFacebook(companyMaintenance.socialMedia().facebook());
        companyCom.setComInstagram(companyMaintenance.socialMedia().instagram());
        companyCom.setComX(companyMaintenance.socialMedia().x());
        companyCom.setComTiktok(companyMaintenance.socialMedia().tiktok());
        companyCom.setComYoutube(companyMaintenance.socialMedia().youtube());
        companyCom.setComMkpTicketType(companyMaintenance.markup().ticket().type().code);
        companyCom.setComMkpTicketValue(companyMaintenance.markup().ticket().value());
        companyCom.setComMkpFlightType(companyMaintenance.markup().flight().type().code);
        companyCom.setComMkpFlightValue(companyMaintenance.markup().flight().value());
        companyCom.setComMkpTourType(companyMaintenance.markup().tour().type().code);
        companyCom.setComMkpTourValue(companyMaintenance.markup().tour().value());
        companyCom.setComMkpTransferType(companyMaintenance.markup().transfer().type().code);
        companyCom.setComMkpTransferValue(companyMaintenance.markup().transfer().value());
        companyCom.setComMkpHotelType(companyMaintenance.markup().hotel().type().code);
        companyCom.setComMkpHotelValue(companyMaintenance.markup().hotel().value());
        companyCom.setComMkpB2CTicketType(companyMaintenance.markupB2C().ticket().type().code);
        companyCom.setComMkpB2CTicketValue(companyMaintenance.markupB2C().ticket().value());
        companyCom.setComMkpB2CFlightType(companyMaintenance.markupB2C().flight().type().code);
        companyCom.setComMkpB2CFlightValue(companyMaintenance.markupB2C().flight().value());
        companyCom.setComMkpB2CTourType(companyMaintenance.markupB2C().tour().type().code);
        companyCom.setComMkpB2CTourValue(companyMaintenance.markupB2C().tour().value());
        companyCom.setComMkpB2CTransferType(companyMaintenance.markupB2C().transfer().type().code);
        companyCom.setComMkpB2CTransferValue(companyMaintenance.markupB2C().transfer().value());
        companyCom.setComMkpB2CHotelType(companyMaintenance.markupB2C().hotel().type().code);
        companyCom.setComMkpB2CHotelValue(companyMaintenance.markupB2C().hotel().value());
        companyCom.setComCommTicketType(companyMaintenance.commission().ticket().type().code);
        companyCom.setComCommTicketValue(companyMaintenance.commission().ticket().value());
        companyCom.setComCommFlightType(companyMaintenance.commission().flight().type().code);
        companyCom.setComCommFlightValue(companyMaintenance.commission().flight().value());
        companyCom.setComCommTourType(companyMaintenance.commission().tour().type().code);
        companyCom.setComCommTourValue(companyMaintenance.commission().tour().value());
        companyCom.setComCommTransferType(companyMaintenance.commission().transfer().type().code);
        companyCom.setComCommTransferValue(companyMaintenance.commission().transfer().value());
        companyCom.setComCommHotelType(companyMaintenance.commission().hotel().type().code);
        companyCom.setComCommHotelValue(companyMaintenance.commission().hotel().value());
        companyCom.setComSalesCurrency(companyMaintenance.salesCurrency());
        companyCom.setComPaymenttype(companyMaintenance.payment().onDB);
        companyCom.setComPaymentgateway(companyMaintenance.paymentGateway());
        companyCom.setComEnabled(companyMaintenance.enabled());
        companyCom.setComRegistration(companyMaintenance.registration());
        companyCom.setComLastupdate(companyMaintenance.lastUpdate());
        companyCom.setComDomainname(companyMaintenance.domain());
        companyCom.setComIntegrationkey(companyMaintenance.integrationKey());

        return companyCom;
    }

    public DefaultRecord.CompanyMaintenance createClient(DefaultRecord.CompanyMaintenance companyMaintenance) {
        UUID companyId = null;
        BigInteger nextSequence = BigInteger.ZERO;
        if (companyMaintenance.id() != null) {
            CompanyCom companyCom = companyComRepository.findCompanyCom(companyMaintenance.id(), 0);
            if (companyCom == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

            companyId = companyCom.getId().getComId();

            //Get Max Sequence
            nextSequence = companyComRepository.getNextSequence(companyMaintenance.id());
            nextSequence = nextSequence.add(BigInteger.ONE);
        } else {
            companyId = UUID.randomUUID();
        }

        return convertToCompanyMaintenance(companyComRepository.saveAndFlush(
                convertToCompanyCom(null, companyMaintenance, companyId, nextSequence.intValue()))
        );
    }

    public DefaultRecord.CompanyMaintenance updateClient(DefaultRecord.CompanyMaintenance companyMaintenance) {
        CompanyCom companyCom = companyComRepository.findCompanyCom(companyMaintenance.id(), companyMaintenance.sequence());
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        return convertToCompanyMaintenance(companyComRepository.saveAndFlush(
                convertToCompanyCom(companyCom, companyMaintenance, companyCom.getId().getComId(), companyMaintenance.sequence()))
        );
    }

    public void deleteClient(DefaultRecord.CompanyMaintenance companyMaintenance) {
        CompanyCom companyCom = companyComRepository.findCompanyCom(companyMaintenance.id(), companyMaintenance.sequence());
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        //Check if we have any booking with this company
        if (!CollectionUtils.isEmpty(bookingBookRepository.findAllBookingBok(companyCom.getId().getComId(), companyCom.getId().getComSequence())))
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company have booking, cannot be deleted");

        companyComRepository.delete(companyCom);
    }

    public List<DefaultRecord.CompanyUserMaintenance> listClientUser(String companyId, int companySequence) {
        List<DefaultRecord.CompanyUserMaintenance> companyUserMaintenance = null;
        CompanyCom companyCom = companyComRepository.findCompanyCom(UUID.fromString(companyId), companySequence);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        if (!CollectionUtils.isEmpty(companyCom.getCompanyuserCous())) {
            companyUserMaintenance = new ArrayList<>(companyCom.getCompanyuserCous().stream().map(this::convertToCompanyUserMaintenance).toList());
        }

        return companyUserMaintenance;
    }

    private DefaultRecord.CompanyUserMaintenance convertToCompanyUserMaintenance(CompanyuserCou companyuserCou) {
        return new DefaultRecord.CompanyUserMaintenance(
                companyuserCou.getId().getCouCompany(),
                companyuserCou.getId().getCouCompanySeq(),
                companyuserCou.getId().getCouId(),
                companyuserCou.getCouFirstname(),
                companyuserCou.getCouLastname(),
                companyuserCou.getCouPhone(),
                companyuserCou.getCouEmail(),
                companyuserCou.getCouUsername(),
                null,
                Arrays.stream(Constants.USER_ROLE.values())
                        .filter(e -> e.code.equals(companyuserCou.getConRole()))
                        .findFirst().orElse(Constants.USER_ROLE.USER),
                companyuserCou.getCouEnabled(),
                new DefaultRecord.MarkupGeral(
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyuserCou.getCouCommTicketType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyuserCou.getCouCommTicketValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyuserCou.getCouCommFlightType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyuserCou.getCouCommFlightValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyuserCou.getCouCommTourType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyuserCou.getCouCommTourValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyuserCou.getCouCommTransferType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyuserCou.getCouCommTransferValue()
                        ),
                        new DefaultRecord.FinancialType(
                                Arrays.stream(Constants.MARKUP_TYPE.values())
                                        .filter(e -> e.code.equals(companyuserCou.getCouCommHotelType()))
                                        .findFirst().orElse(Constants.MARKUP_TYPE.PERCENT),
                                companyuserCou.getCouCommHotelValue()
                        )
                ),
                companyuserCou.getCouCreate(),
                companyuserCou.getCouUpdate(),
                companyuserCou.isCouAdditionalServices()
        );
    }

    public DefaultRecord.CompanyUserMaintenance addClientUser(String companyId, int companySequence, DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        //Validate the user
        validateUserOnSignUp(DefaultRecord.CompanyUser.builder()
                .username(companyUserMaintenance.username())
                .email(companyUserMaintenance.email())
                .build());

        return convertToCompanyUserMaintenance(companyuserCouRepository.saveAndFlush(createCompanyuserCou(companyId, companySequence, companyUserMaintenance, null)));
    }

    public DefaultRecord.CompanyUserMaintenance updateClientUser(String companyId, int companySequence, DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        CompanyuserCou companyuserCou = companyuserCouRepository.findLoginById(UUID.fromString(companyId), companySequence, companyUserMaintenance.id());
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company User Not Found");

        return convertToCompanyUserMaintenance(companyuserCouRepository.saveAndFlush(createCompanyuserCou(companyId, companySequence, companyUserMaintenance, companyuserCou)));
    }

    public void deleteClientUser(String companyId, int companySequence, DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        //Validate the user
        List<BookingBok> bookingBokList = bookingBookRepository.findAllBookingBokUser(companyUserMaintenance.companyId(), companyUserMaintenance.sequence(), companyUserMaintenance.id());
        if (!CollectionUtils.isEmpty(bookingBokList))
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company User have booking, cannot be deleted");

        CompanyuserCou companyuserCou = companyuserCouRepository.findLoginById(UUID.fromString(companyId), companySequence, companyUserMaintenance.id());
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company User Not Found");

        companyuserCouRepository.delete(companyuserCou);
    }

    public CompanyuserCou createCompanyuserCou(String companyId, int companySequence,
                                               DefaultRecord.CompanyUserMaintenance companyUserMaintenance, CompanyuserCou companyuserCou) {
        if (companyuserCou == null) {
            companyuserCou = new CompanyuserCou();
            companyuserCou.setId(new CompanyuserCouId(
                    UUID.randomUUID(),
                    UUID.fromString(companyId),
                    companySequence
            ));

            companyuserCou.setCouPassword(passwordEncoder.encode(companyUserMaintenance.password()));
            companyuserCou.setCouUsername(companyUserMaintenance.username());
            companyuserCou.setCompanyCom(new CompanyCom(new CompanyComId(UUID.fromString(companyId), companySequence)));
        }

        companyuserCou.setCouFirstname(companyUserMaintenance.firstName());
        companyuserCou.setCouLastname(companyUserMaintenance.lastName());
        companyuserCou.setCouPhone(companyUserMaintenance.phone());
        companyuserCou.setCouEmail(companyUserMaintenance.email());
        companyuserCou.setConRole(companyUserMaintenance.role().code);
        companyuserCou.setCouEnabled(companyUserMaintenance.enabled());
        companyuserCou.setCouCreate(companyUserMaintenance.create());
        companyuserCou.setCouUpdate(companyUserMaintenance.update());
        companyuserCou.setCouAdditionalServices(companyUserMaintenance.additionalService());
        companyuserCou.setCouCommTicketType(companyUserMaintenance.commission().ticket().type().code);
        companyuserCou.setCouCommTicketValue(companyUserMaintenance.commission().ticket().value());
        companyuserCou.setCouCommFlightType(companyUserMaintenance.commission().flight().type().code);
        companyuserCou.setCouCommFlightValue(companyUserMaintenance.commission().flight().value());
        companyuserCou.setCouCommTourType(companyUserMaintenance.commission().tour().type().code);
        companyuserCou.setCouCommTourValue(companyUserMaintenance.commission().tour().value());
        companyuserCou.setCouCommTransferType(companyUserMaintenance.commission().transfer().type().code);
        companyuserCou.setCouCommTransferValue(companyUserMaintenance.commission().transfer().value());
        companyuserCou.setCouCommHotelType(companyUserMaintenance.commission().hotel().type().code);
        companyuserCou.setCouCommHotelValue(companyUserMaintenance.commission().hotel().value());

        return companyuserCou;
    }

    public DefaultRecord.CompanyMaintenance addClientLogo(UUID companyId, int companySequence,
                                                          Constants.LOGO_TYPE logoType,
                                                          MultipartFile fileToUpload) {
        CompanyCom companyCom = companyComRepository.findCompanyCom(companyId, companySequence);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        //Save the object inside the S2 - AWS first after that save the information
        String pathToUpload = "chameleonset/images/logo/" + companyId + "/";

        String fileCompletePath = libraryCommons.uploadFileToS3Bucket(pathToUpload, fileToUpload);

        if (logoType == Constants.LOGO_TYPE.HEADER) {
            companyCom.setComLogoheader(fileCompletePath);
        } else if (logoType == Constants.LOGO_TYPE.FOOTER) {
            companyCom.setComLogofooter(fileCompletePath);
        }

        companyComRepository.saveAndFlush(companyCom);

        return convertToCompanyMaintenance(companyCom);
    }
}
