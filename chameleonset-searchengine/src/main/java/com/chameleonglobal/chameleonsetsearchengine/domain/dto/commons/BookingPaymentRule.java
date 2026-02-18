package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingPaymentRule implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "PaymentType")
    private String paymentType;
    @XmlAttribute(name = "DateToProcess")
    private Date dateToProcess;
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "Amount")
    private BigDecimal amount;
    @XmlAttribute(name = "ProcessDate")
    private Date processDate;
    @XmlAttribute(name = "Status")
    private String status;
    @XmlAttribute(name = "PercentAmount")
    private String percentAmount;
    @XmlAttribute(name = "CalcAmount")
    private BigDecimal calcAmount;
    @XmlAttribute(name = "AuthorizationId")
    private String authorizationId;
    @XmlAttribute(name = "ProcessId")
    private String processId;
    @XmlAttribute(name = "Message")
    private String message;
}
