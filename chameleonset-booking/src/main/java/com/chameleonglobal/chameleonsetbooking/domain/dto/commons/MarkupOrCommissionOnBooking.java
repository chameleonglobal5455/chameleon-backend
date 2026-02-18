package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class MarkupOrCommissionOnBooking implements Serializable {
    @XmlAttribute(name = "MarkupTypeOrigin")
    private String markupTypeOrigin;
    @XmlAttribute(name = "MarkupBaseType")
    private String markupBaseType;
    @XmlAttribute(name = "MarkupType")
    private String markupType;
    @XmlAttribute(name = "MarkupValue")
    private BigDecimal markupValue;
}