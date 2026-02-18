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
public class BookingHotelRoomTaxAndFee implements Serializable {
    @XmlAttribute(name = "Type")
    private String type;
    @XmlAttribute(name = "Name")
    private String name;
    @XmlAttribute(name = "SupplierCurrency")
    private String supplierCurrency;
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "RateConvert")
    private BigDecimal rateConvert;
    @XmlAttribute(name = "PaidAtProperty")
    private boolean paidAtProperty;
    @XmlAttribute(name = "IncludedOnFinalPrice")
    private boolean includedOnFinalPrice;
    @XmlElement(name = "Amount")
    private ObjectPriceWithConvertRate amount;
    @XmlElement(name = "Total")
    private ObjectPriceWithConvertRate total;
    @XmlElement(name = "Description")
    private String description;
}
