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
public class BookingTourPackageExtra implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "Extraid")
    private Long extraid;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "TypePrice")
    private Character typePrice;
    @XmlElement(name = "ChdPrice")
    private BigDecimal chdPrice;
    @XmlElement(name = "InfPrice")
    private BigDecimal infPrice;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "SalesCurrency")
    private Currency salesCurrency;
    @XmlElement(name = "SalesPrice")
    private BigDecimal salesPrice;
    @XmlElement(name = "SalesChdPrice")
    private BigDecimal salesChdPrice;
    @XmlElement(name = "SalesInfPrice")
    private BigDecimal salesInfPrice;
    @XmlElement(name = "Quantity")
    private int quantity;
}
