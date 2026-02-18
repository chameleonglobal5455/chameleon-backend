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
public class BookingHotelCommission implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "HotelId")
    private Integer hotelId;
    @XmlAttribute(name = "CommissionId")
    private Short commissionId;
    @XmlElement(name = "Type")
    private String type;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "Currency")
    private Currency currency;
}
