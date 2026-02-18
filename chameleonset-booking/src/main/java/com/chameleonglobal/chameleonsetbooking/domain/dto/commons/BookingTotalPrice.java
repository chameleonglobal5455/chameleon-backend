package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingTotalPrice {
    @XmlAttribute(name = "BookingId")
    private long bookingid;
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "TotalNetPrice")
    private BigDecimal totalnetprice;
    @XmlAttribute(name = "TotalProfit")
    private BigDecimal totalprofit;
    @XmlAttribute(name = "TotalSalePrice")
    private BigDecimal totalsaleprice;
    @XmlAttribute(name = "TotalCancellationPolicy")
    private BigDecimal totalcancellationpolicy;
    @XmlAttribute(name = "MarkupTravelProf")
    private BigDecimal markuptravelprof;
    @XmlAttribute(name = "TotalMarkupTravelProf")
    private BigDecimal totalmarkuptravelprof;
    @XmlAttribute(name = "CcTaxaValue")
    private BigDecimal ccTaxaValue;
    @XmlAttribute(name = "CcTaxaCurrency")
    private String ccTaxaCurrency;
    @XmlAttribute(name = "TotalPriceOrExtraMarkup")
    private String totalPriceOrExtraMarkup;
    @XmlAttribute(name = "TypeOfDiscount")
    private String typeOfDiscount;
    @XmlAttribute(name = "ValueDiscount")
    private BigDecimal valueDiscount;
}
