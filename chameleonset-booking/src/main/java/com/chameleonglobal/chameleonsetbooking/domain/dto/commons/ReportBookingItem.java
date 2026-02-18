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
public class ReportBookingItem implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlElement(name = "ProviderId")
    private String providerId;
    @XmlElement(name = "Supplier")
    private String supplier;
    @XmlElement(name = "CompanyName")
    private String CompanyName;
    @XmlElement(name = "TravelCode")
    private String travelCode;
    @XmlElement(name = "OwnerTravelCode")
    private String ownerTravelCode;
    @XmlElement(name = "BookingClientId")
    private String bookingClientId;
    @XmlElement(name = "CurrencyNet")
    private String currencyNet;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "Markup")
    private BigDecimal markup;
    @XmlElement(name = "MarkupValue")
    private BigDecimal markupValue;
    @XmlElement(name = "Commission")
    private BigDecimal commission;
    @XmlElement(name = "CommissionValue")
    private BigDecimal commissionValue;
    @XmlElement(name = "SalePrice")
    private BigDecimal salePrice;
    @XmlElement(name = "ProfitChameleon")
    private BigDecimal profitChameleon;
    @XmlElement(name = "PercChameleon")
    private BigDecimal percChameleon;
    @XmlElement(name = "ProfitCommission")
    private BigDecimal profitCommission;
    @XmlElement(name = "RatePrice")
    private BigDecimal ratePrice;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
}