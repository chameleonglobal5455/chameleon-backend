package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingDispatchControl implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "ProductId")
    private Long productId;
    @XmlAttribute(name = "ProductType")
    private String productType;
    @XmlAttribute(name = "ProductCode")
    private String productCode;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "ServiceHours")
    private String serviceHours;
    @XmlElement(name = "MainPassager")
    private String mainPassager;
    @XmlElement(name = "DepartureDate")
    private Date departureDate;
    @XmlElement(name = "TotalDispatchConfig")
    private Long totalDispatchConfig;
}
