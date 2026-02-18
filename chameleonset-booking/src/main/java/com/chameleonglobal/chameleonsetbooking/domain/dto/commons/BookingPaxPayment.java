package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingPaxPayment implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "Sequence")
    private BigInteger sequence;
    @XmlElement(name = "GivenName")
    private String givenName;
    @XmlElement(name = "SurName")
    private String surName;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "UUID")
    private String UUID;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "DueDate")
    private Date dueDate;
    @XmlElement(name = "PaymentBalance")
    private BigDecimal paymentBalance;
}
