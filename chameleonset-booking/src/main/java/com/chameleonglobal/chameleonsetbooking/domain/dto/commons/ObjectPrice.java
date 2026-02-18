package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ObjectPrice {
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "Type")
    private String type;
    @XmlValue
    private BigDecimal value;
}
