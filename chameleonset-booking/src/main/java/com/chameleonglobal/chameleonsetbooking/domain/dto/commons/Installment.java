package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Installment implements Serializable {
    @XmlElement(name = "Flag")
    private String flag;
    @XmlElement(name = "Installment_1")
    private BigDecimal installment_1;
    @XmlElement(name = "Installment_2")
    private BigDecimal installment_2;
    @XmlElement(name = "Installment_3")
    private BigDecimal installment_3;
    @XmlElement(name = "Installment_4")
    private BigDecimal installment_4;
    @XmlElement(name = "Installment_5")
    private BigDecimal installment_5;
    @XmlElement(name = "Installment_6")
    private BigDecimal installment_6;
    @XmlElement(name = "Installment_7")
    private BigDecimal installment_7;
    @XmlElement(name = "Installment_8")
    private BigDecimal installment_8;
    @XmlElement(name = "Installment_9")
    private BigDecimal installment_9;
    @XmlElement(name = "Installment_10")
    private BigDecimal installment_10;
    @XmlElement(name = "Installment_11")
    private BigDecimal installment_11;
    @XmlElement(name = "Installment_12")
    private BigDecimal installment_12;
    @XmlElement(name = "Additional")
    private BigDecimal additional;
}
