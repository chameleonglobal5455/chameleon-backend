package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingPayment implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "BookingItem")
    private String bookingItem;
    @XmlAttribute(name = "ItemId")
    private String itemId;
    @XmlAttribute(name = "PaymentId")
    private Short paymentId;
    @XmlElement(name = "PaymentType")
    private Short paymentType;
    @XmlElement(name = "PaymentMethod")
    private String paymentMethod;
    @XmlElement(name = "BankAccount")
    private String bankAccount;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "Date")
    private Date date;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "BankCost")
    private BigDecimal bankCost;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "ChmlnReference")
    private String chmlnReference;
    @XmlElement(name = "Note")
    private String note;
    @XmlElement(name = "NoteReverse")
    private String noteReverse;
    @XmlElement(name = "CreditCard")
    private CreditCard creditCard;
    @XmlElement(name = "BankSlip")
    private BankSlip bankSlip;
    @XmlElement(name = "TransactionID")
    private String transactionID;
    @XmlElement(name = "ProcessCode")
    private String processCode;
    @XmlElement(name = "RefundTransactionID")
    private String refundTransactionID;
    @XmlElement(name = "BookingPaxPayments")
    private BookingPaxPayments bookingPaxPayments;
}
