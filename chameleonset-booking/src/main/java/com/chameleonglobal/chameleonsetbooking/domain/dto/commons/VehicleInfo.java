package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class VehicleInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Id")
    protected Integer id;
    @XmlAttribute(name = "Enabled")
    protected boolean enabled;
    @XmlElement(name = "NameEN")
    protected String nameEN;
    @XmlElement(name = "NamePT")
    protected String namePT;
    @XmlElement(name = "NameES")
    protected String nameES;
    @XmlElement(name = "MinPassenger")
    protected short minPassenger;
    @XmlElement(name = "MaxPassenger")
    protected short maxPassenger;
    @XmlElement(name = "Luggage")
    protected short luggage;
    @XmlElement(name = "DescriptionEN")
    protected String descriptionEN;
    @XmlElement(name = "DescriptionPT")
    protected String descriptionPT;
    @XmlElement(name = "DescriptionES")
    protected String descriptionES;
    @XmlElement(name = "PricePer")
    protected short pricePerPax;
}
