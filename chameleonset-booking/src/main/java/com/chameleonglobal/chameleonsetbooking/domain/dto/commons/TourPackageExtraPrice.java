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
public class TourPackageExtraPrice implements Serializable {
    @XmlAttribute(name = "Tourpackageid")
    private long tourPackageId;
    @XmlAttribute(name = "Extraid")
    private long extraId;
    @XmlAttribute(name = "PaxGroupid")
    private int paxGroupId;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "ChildPrices_PriceMode")
    private Short childPrices_pricemode;
    @XmlElement(name = "ChildPrices_Type")
    private Short childPrices_type;
    @XmlElement(name = "ChildPrices_INF")
    private BigDecimal childPrices_inf;
    @XmlElement(name = "ChildPrices_CHD")
    private BigDecimal childPrices_chd;
}
