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
public class TourPackageInstallment implements Serializable {
    @XmlAttribute(name = "Tourpackageid")
    private Long tourpackageid;
    @XmlAttribute(name = "Enabled")
    private String enabled;
    @XmlAttribute(name = "CardFlag")
    private String cardFlag;
    @XmlElement(name = "Installment_Number")
    private Short installment_Number;
    @XmlElement(name = "Installment_Number_Interest_Free")
    private Short installment_Number_Interest_Free;
    @XmlElement(name = "InterestType")
    private String interestType;
    @XmlElement(name = "InterestValue")
    private BigDecimal interestValue;
}
