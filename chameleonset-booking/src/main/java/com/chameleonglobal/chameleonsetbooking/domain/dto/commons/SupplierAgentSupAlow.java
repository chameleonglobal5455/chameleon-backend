package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentSupAlow implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "SupplierHubId")
    private String supplierHubId;
    @XmlAttribute(name = "SupplierName")
    private String supplierName;
    @XmlElement(name = "EnableSupplier")
    private boolean enableSupplier;
    @XmlElement(name = "EnableHtl")
    private boolean enableHtl;
    @XmlElement(name = "EnableDTour")
    private boolean enableDTour;
    @XmlElement(name = "EnableTranfer")
    private boolean enableTransfer;
    @XmlElement(name = "EnableTPackage")
    private boolean enableTPackage;
    @XmlElement(name = "EnableCar")
    private boolean enableCar;
    @XmlElement(name = "EnableCruise")
    private boolean enableCruise;
    @XmlElement(name = "EnableFlight")
    private boolean enableFlight;
    @XmlElement(name = "EnableTicket")
    private boolean enableTicket;
    @XmlElement(name = "MarkupHtl")
    private MarkupPrice markupHtl;
    @XmlElement(name = "MarkupDTour")
    private MarkupPrice markupDTour;
    @XmlElement(name = "MarkupTransfer")
    private MarkupPrice markupTransfer;
    @XmlElement(name = "MarkupTPackage")
    private MarkupPrice markupTPackage;
    @XmlElement(name = "MarkupCar")
    private MarkupPrice markupCar;
    @XmlElement(name = "MarkupCruise")
    private MarkupPrice markupCruise;
    @XmlElement(name = "MarkupFlight")
    private MarkupPrice markupFlight;
    @XmlElement(name = "MarkupTicket")
    private MarkupPrice markupTicket;
    @XmlElement(name = "EnableApi")
    private boolean enableApi;
    @XmlElement(name = "ShowSupplier")
    private boolean showSupplier;
    @XmlElement(name = "ShowSupplierOnfilter")
    private boolean showSupplierOnFilter;
    @XmlElement(name = "InsertDate")
    private Date insertDate;
    @XmlElement(name = "PaymentDueDateRuleDays")
    private BigDecimal paymentDueDateRuleDays;
    @XmlElement(name = "PaymentDueDateRule")
    private String paymentDueDateRule;
    @XmlElement(name = "ReleaseDays")
    private Short releaseDays;
    @XmlElement(name = "DepositRule")
    private String depositRule;
    @XmlElement(name = "DepositValue")
    private BigDecimal depositValue;
    @XmlElement(name = "SupplierAgentInsert")
    private SupplierAgent supplierAgentInsert;
    @XmlElement(name = "ParamsSuppliers")
    private ParamsSuppliers paramsSuppliers;
}
