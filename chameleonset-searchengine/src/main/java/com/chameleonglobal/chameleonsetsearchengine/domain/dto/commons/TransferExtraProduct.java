package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferExtraProduct implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "NameEN")
    private String nameEN;
    @XmlElement(name = "NameES")
    private String nameES;
    @XmlElement(name = "NameFR")
    private String nameFR;
    @XmlElement(name = "NamePT")
    private String namePT;
    @XmlElement(name = "NameIT")
    private String nameIT;
    @XmlElement(name = "DescriptionEN")
    private String descriptionEN;
    @XmlElement(name = "DescriptionES")
    private String descriptionES;
    @XmlElement(name = "DescriptionFR")
    private String descriptionFR;
    @XmlElement(name = "DescriptionPT")
    private String descriptionPT;
    @XmlElement(name = "DescriptionIT")
    private String descriptionIT;
    @XmlElement(name = "PricePer")
    private String pricePer;
    @XmlElement(name = "DefaultCurrency")
    private String defaultCurrency;
    @XmlElement(name = "PricePerADT")
    private BigDecimal pricePerADT;
    @XmlElement(name = "PricePerCHD")
    private BigDecimal pricePerCHD;
    @XmlElement(name = "PricePerINF")
    private BigDecimal pricePerINF;
    @XmlElement(name = "Enabled")
    @XmlSchemaType(name = "string")
    private String enabled;
    @XmlAttribute(name = "ExtraID")
    private Integer extraID;
}
