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
public class BookingDailyTourPrice implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlElement(name = "DailyTourId")
    private Integer dailyTourId;
    @XmlElement(name = "PriceId")
    private Integer priceId;
    @XmlElement(name = "NettPrice")
    private ObjectPrice nettPrice;
    @XmlElement(name = "SalePrice")
    private ObjectPrice salePrice;
    @XmlElement(name = "Comission")
    private BigDecimal comission;
    @XmlElement(name = "Profit")
    private BigDecimal profit;
    @XmlElement(name = "RatePrice")
    private BigDecimal ratePrice;
    @XmlElement(name = "Date")
    private Date date;
    @XmlElement(name = "MarkupGlobal")
    private BigDecimal markupGlobal;
    @XmlElement(name = "TotalMarkupGlobal")
    private BigDecimal totalMarkupGlobal;
    @XmlElement(name = "MarkupSupplier")
    private BigDecimal markupSupplier;
    @XmlElement(name = "TotalMarkupSupplier")
    private BigDecimal totalMarkupSupplier;
    @XmlElement(name = "MarkupStaff")
    private BigDecimal markupStaff;
    @XmlElement(name = "TotalMarkupStaff")
    private BigDecimal totalMarkupStaff;
    @XmlElement(name = "CreditConvert")
    private BigDecimal creditConvert;
    @XmlElement(name = "ReceiptAmount")
    private ObjectPrice receiptAmount;
}
