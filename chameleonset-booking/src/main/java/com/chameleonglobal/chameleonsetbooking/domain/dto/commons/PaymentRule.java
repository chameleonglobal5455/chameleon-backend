package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class PaymentRule implements Serializable {
    @XmlAttribute(name = "ProductId")
    private Long productId;
    @XmlAttribute(name = "Sequence")
    private BigInteger sequence;
    @XmlAttribute(name = "PaymentType")
    private String paymentType;
    @XmlAttribute(name = "DaysBeforeDeparture")
    private BigInteger daysBeforeDeparture;
    @XmlAttribute(name = "PercentAmount")
    private String percentAmount;
    @XmlAttribute(name = "Amount")
    private BigDecimal amount;
}
