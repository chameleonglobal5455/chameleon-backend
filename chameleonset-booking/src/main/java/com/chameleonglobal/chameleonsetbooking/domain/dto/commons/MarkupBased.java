package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class MarkupBased {
    @XmlAttribute(name = "BasedId")
    private Short basedId;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Type")
    private String type;
    @XmlElement(name = "Value")
    private BigDecimal value;
    @XmlAttribute(name = "Suppliercode")
    private Short suppliercode;
}
