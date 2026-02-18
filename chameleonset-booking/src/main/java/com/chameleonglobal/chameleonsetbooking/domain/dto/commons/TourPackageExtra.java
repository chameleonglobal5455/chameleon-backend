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
public class TourPackageExtra implements Serializable {
    @XmlAttribute(name = "Tourpackageid")
    private Long tourpackageid;
    @XmlAttribute(name = "Extraid")
    private Long extraid;
    @XmlElement(name = "Description_EN")
    private String description_EN;
    @XmlElement(name = "Description_ES")
    private String description_ES;
    @XmlElement(name = "Description_PT")
    private String description_PT;
    @XmlElement(name = "Description_IT")
    private String description_IT;
    @XmlElement(name = "Description_FR")
    private String description_FR;
    @XmlElement(name = "Name_EN")
    private String name_EN;
    @XmlElement(name = "Name_ES")
    private String name_ES;
    @XmlElement(name = "Name_PT")
    private String name_PT;
    @XmlElement(name = "Name_IT")
    private String name_IT;
    @XmlElement(name = "Name_FR")
    private String name_FR;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "TypePrice")
    private String typePrice;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "ChdPrice")
    private BigDecimal chdPrice;
    @XmlElement(name = "InfPrice")
    private BigDecimal infPrice;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "ExtraPrice")
    private Price extraPrice;
    @XmlElement(name = "AddToBooking")
    private boolean addToBooking;
    @XmlElement(name = "Quantity")
    private int quantity;
    @XmlElement(name = "TourPackageExtraPrices")
    private TourPackageExtraPrices tourPackageExtraPrices;
}
