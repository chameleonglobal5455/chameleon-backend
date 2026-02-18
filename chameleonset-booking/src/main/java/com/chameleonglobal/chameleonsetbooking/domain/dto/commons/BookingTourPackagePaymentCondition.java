package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingTourPackagePaymentCondition implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TourPackageId")
    private Integer tourPackageId;
    @XmlAttribute(name = "RoomId")
    private short roomId;
    @XmlAttribute(name = "PaymentConditionId")
    private short paymentConditionId;
    @XmlElement(name = "WhenApplyDays")
    private Short whenApplyDays;
    @XmlElement(name = "WhenApplyType")
    private Short whenApplyType;
    @XmlElement(name = "WhenPenaltyType")
    private Short whenPenaltyType;
    @XmlElement(name = "WhenPenaltyValue")
    private BigDecimal whenPenaltyValue;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "Description")
    private String description;
}
