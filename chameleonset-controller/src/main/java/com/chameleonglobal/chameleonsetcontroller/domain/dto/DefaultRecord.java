package com.chameleonglobal.chameleonsetcontroller.domain.dto;

import lombok.Builder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class DefaultRecord implements Serializable {
    public static final long serialVersionUID = 1L;

    @Builder
    public record Company(UUID id, int sequence) implements Serializable {}

    @Builder
    public record ContactUs(Company company, UUID id, LocalDateTime date, String name, String email, String phone,
                            String message, boolean completed) implements Serializable {}

    @Builder
    public record CompanyUser(Company company, UUID id, String firstName, String lastName, String phone,
                              String email, String username, String password, Constants.USER_ROLE role, boolean enabled,
                              boolean aditionalService) implements Serializable {}

    @Builder
    public record UpdatePassword(Company company, UUID id, String newPassword) implements Serializable {}

    @Builder
    public record CompanyUserLogin(Company company, UUID id, String firstName, String lastName,
                                   Constants.USER_ROLE role, Constants.PAYMENT_TYPE paymentType, boolean aditionalService) implements Serializable {}

    @Builder
    public record Message(Constants.MESSAGE_TYPES type, String code, String message, LocalDateTime timestamp) implements Serializable {}

    @Builder
    public record DefaultResponse(Message message) implements Serializable {}

    @Builder
    public record TwoFactRequest(Company company, String projectName, String cellphone, String registrationCode) implements Serializable {}

    @Builder
    public record ForgotPassword(Company company, String username, Constants.LANGUAGES_CODE language) implements Serializable {}

    @Builder
    public record SendMailConfig(String host, int port, String username, String password) implements Serializable {}

    @Builder
    public record SendMail(String company, int sequence, String process, String from, String fromName,
                           String to, String cc, String bcc, String subject, String body) implements Serializable {}

    public record LogoOption(String logoHeader, String logoFooter) implements Serializable {}

    public record Address(String line1, String line2, String city, String country, String postalCode, Double latitude, Double longitude) implements Serializable {}

    public record SocialMedia(String facebook, String instagram, String x, String tiktok, String youtube) implements Serializable {}

    public record FinancialType(Constants.MARKUP_TYPE type, BigDecimal value) implements Serializable {}

    public record MarkupGeral(FinancialType ticket, FinancialType flight, FinancialType tour, FinancialType transfer, FinancialType hotel) implements Serializable {}

    public record CompanyMaintenance(UUID id, Integer sequence, String name, Constants.COMPANY_TYPE type,
                                     LogoOption logo, Address address, String phone, String email,
                                     String officeHours, boolean defaultForB2C, SocialMedia socialMedia,
                                     MarkupGeral markup, MarkupGeral markupB2C, MarkupGeral commission,
                                     String salesCurrency, Constants.PAYMENT_TYPE payment, String paymentGateway,
                                     boolean enabled, LocalDate registration, LocalDate lastUpdate,
                                     String domain, String integrationKey) implements Serializable {}

    public record CompanyUserMaintenance(UUID companyId, Integer sequence, UUID id, String firstName, String lastName, String phone,
                                         String email, String username, String password, Constants.USER_ROLE role,
                                         boolean enabled, MarkupGeral commission, LocalDateTime create, LocalDateTime update,
                                         boolean additionalService) implements Serializable {}
}
