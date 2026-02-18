package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentPeriod implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "Index")
    private int index;
    @XmlAttribute(name = "FilterType")
    private String filterType;
    @XmlElement(name = "Year")
    private Long year;
    @XmlElement(name = "Monthy")
    private Long monthy;
    @XmlElement(name = "MonthyYear")
    private Long monthyYear;
    @XmlElement(name = "MonthyFrom")
    private Long monthyFrom;
    @XmlElement(name = "MonthyYearFrom")
    private Long monthyYearFrom;
    @XmlElement(name = "MonthyTo")
    private Long monthyTo;
    @XmlElement(name = "MonthyYearTo")
    private Long monthyYeartTo;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
}
