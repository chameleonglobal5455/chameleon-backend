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
public class TourPackageContractPrice implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "ContractId")
    private Long contractId;
    @XmlAttribute(name = "PriceId")
    private Long priceID;
    @XmlElement(name = "TourPackageRoom")
    private TourPackageRoom tourPackageRoom;
    @XmlElement(name = "TourPackageModality")
    private TourPackageModality tourPackageModality;
    @XmlElement(name = "TourPackageCategory")
    private TourPackageCategory tourPackageCategory;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "AllowRequired")
    private boolean allowRequired;
    @XmlElement(name = "ChildPrices_Type")
    private Short childPrices_type;
    @XmlElement(name = "ChildPrices_INF")
    private BigDecimal childPrices_inf;
    @XmlElement(name = "ChildPrices_CHD")
    private BigDecimal childPrices_chd;
    @XmlElement(name = "ExtraNightPrice")
    private BigDecimal extraNightPrice;
    @XmlElement(name = "DurationDay")
    private short durationDay;
}
