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
public class TourPackageContract implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "ContractId")
    private Long contractId;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Bookable")
    private String bookable;
    @XmlElement(name = "Type")
    private String type;
    @XmlElement(name = "PeriodStart")
    private Date periodStart;
    @XmlElement(name = "PeriodEnd")
    private Date periodEnd;
    @XmlElement(name = "Release")
    private short release;
    @XmlElement(name = "ChildPrices_PriceMode")
    private short childPrices_PriceMode;
    @XmlElement(name = "ChildPrices_Type")
    private short childPrices_Type;
    @XmlElement(name = "ChildPrices_INF")
    private BigDecimal childPrices_INF;
    @XmlElement(name = "ChildPrices_CHD")
    private BigDecimal childPrices_CHD;
    @XmlElement(name = "ChildPrices_CHD2")
    private BigDecimal childPrices_CHD2;
    @XmlElement(name = "OpeSun")
    private boolean operSun;
    @XmlElement(name = "OpeMon")
    private boolean operMon;
    @XmlElement(name = "OpeTue")
    private boolean operTue;
    @XmlElement(name = "OpeWed")
    private boolean operWed;
    @XmlElement(name = "OpeThu")
    private boolean operThu;
    @XmlElement(name = "OpeFri")
    private boolean operFri;
    @XmlElement(name = "OpeSat")
    private boolean operSat;
    @XmlElement(name = "TourPackageContractPrices")
    private TourPackageContractPrices tourPackageContractPrices;
    @XmlElement(name = "TourPackageContractCancellationPolicies")
    private TourPackageContractCancellationPolicies tourPackageContractCancellationPolicies;
    @XmlElement(name = "TourPackageContractPaymentConditions")
    private TourPackageContractPaymentConditions tourPackageContractPaymentConditions;
}
