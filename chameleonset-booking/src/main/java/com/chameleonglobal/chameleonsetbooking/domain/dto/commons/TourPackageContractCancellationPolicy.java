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
public class TourPackageContractCancellationPolicy implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "ContractId")
    private Long contractId;
    @XmlAttribute(name = "CancellationPolicyId")
    private short cancellationPolicyId;
    @XmlElement(name = "WhenApplyDays")
    private Short whenApplyDays;
    @XmlElement(name = "WhenApplyType")
    private Short whenApplyType;
    @XmlElement(name = "WhenPenaltyType")
    private Short whenPenaltyType;
    @XmlElement(name = "WhenPenaltyValue")
    private BigDecimal whenPenaltyValue;
    @XmlElement(name = "Currency")
    private Currency currency;
}
