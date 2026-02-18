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
public class BookingTransferExtra implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TranferId")
    private Integer tranferId;
    @XmlAttribute(name = "ExtraId")
    private Integer extraId;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "PricePer")
    private String pricePer;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "PriceCHD")
    private BigDecimal priceCHD;
    @XmlElement(name = "PriceINF")
    private BigDecimal priceINF;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "Required")
    private Boolean required;
    @XmlElement(name = "DateTo")
    private Date dateTo;
}
