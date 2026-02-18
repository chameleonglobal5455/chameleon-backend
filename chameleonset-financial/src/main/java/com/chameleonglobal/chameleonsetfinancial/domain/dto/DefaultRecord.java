package com.chameleonglobal.chameleonsetfinancial.domain.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class DefaultRecord implements Serializable {

    public record Money(String currency, BigDecimal value) implements Serializable {}

    public record Message(Constants.MESSAGE_TYPES type, String code, String message, LocalDateTime timestamp) implements Serializable {}

    public record AccountInfo(UUID company, Integer companySequence, UUID integrator, UUID user) implements Serializable {}

    public record FinancialAccountSimple(UUID uuid, Constants.ACCOUNT_TYPE type, AccountInfo accountInfo, String name) implements Serializable {}

    public record FinancialAccount(UUID uuid, Constants.ACCOUNT_TYPE type, AccountInfo accountInfo, String name, String contactName, String email,
                                   String phone, LocalDate create, boolean enable, String notes) implements Serializable {}

    public record Log(LocalDateTime date, Constants.LOG_TYPE type, String description) implements Serializable {}

    public record BookingReference(UUID number, UUID productId, Integer sequence) implements Serializable {}

    public record AccountsItem(UUID uuid, Integer sequence, Constants.PRODUCT_TYPE type, String description, BookingReference bookingReference,
                               Money total) implements Serializable {}

    public record Attach(Integer sequence, LocalDate date, String path) implements Serializable {}

    public record Payment(int sequence, LocalDate date, LocalDate dueDate, Constants.PAYMENT_STATUS status,
                          Constants.PAYMENT_METHOD type, Money total, String invoice, String description,
                          List<Attach> attaches) implements Serializable {}

    @JsonPropertyOrder({"uuid", "from", "to", "type", "commissionType", "status", "create", "due", "total", "logs", "items", "payments", "finalClient", "notes"})
    public record AccountsPayable(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to, Constants.FINANCIAL_TO_TYPE type,
                                  Constants.COMMISSION_TYPE commissionType, Constants.PAYMENT_STATUS status, LocalDateTime create,
                                  LocalDate due, Money total,
                                  List<Log> logs, List<AccountsItem> items, List<Payment> payments,
                                  String notes) implements Serializable {}

    public record InvoiceReceive(Integer sequence, LocalDate date, Constants.PAYMENT_TYPE type, Money total, String description,
                                 List<Attach> attaches) implements Serializable {}

    public record Invoice(UUID uuid, String reference, Constants.PAYMENT_STATUS status, LocalDateTime create, LocalDate due,
                          LocalDateTime sentDate, Money total, BigDecimal discount, BigDecimal vat, String notes,
                          List<InvoiceReceive> receives) implements Serializable {}

    public record AccountsReceivableInvoice(Invoice invoice, LocalDate date) implements Serializable {}

    @JsonPropertyOrder({"uuid", "from", "to", "type", "commissionType", "status", "create", "due", "total", "logs", "items", "invoices", "finalClient", "notes"})
    public record AccountsReceivable(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to, Constants.FINANCIAL_TO_TYPE type,
                                     Constants.COMMISSION_TYPE commissionType, Constants.RECEIVE_STATUS status, LocalDateTime create,
                                     LocalDate due, Money total,
                                     List<Log> logs,  List<AccountsItem> items, List<AccountsReceivableInvoice> invoices,
                                     String notes) implements Serializable {}

    public record Financial(List<AccountsPayable> accountsPayableList,
                            List<AccountsReceivable> accountsReceivableList,
                            Message message) implements Serializable {}

    public record FinancialRequest(UUID bookingId, boolean createOnlyCommission) implements Serializable {}

    public record BookingInformation(UUID number, UUID productId, Integer sequence, String reference) implements Serializable {}

    public record AccountsPayableSimple(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to, Constants.FINANCIAL_TO_TYPE type,
                                        Constants.PAYMENT_STATUS status, BookingInformation bookingReference, LocalDateTime create, LocalDate due, Money total) implements Serializable {}

    public record AccountsReceivableSimple(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to, Constants.FINANCIAL_TO_TYPE type,
                                           Constants.RECEIVE_STATUS status, BookingInformation bookingReference, LocalDateTime create, LocalDate due, Money total) implements Serializable {}
}
