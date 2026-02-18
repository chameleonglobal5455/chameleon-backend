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
public class CommissionItem implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "ProductId")
    private Long productId;
    @XmlAttribute(name = "RoomId")
    private Long roomId;
    @XmlAttribute(name = "PriceId")
    private Long priceId;
    @XmlAttribute(name = "PriceCalcId")
    private Long priceCalcId;
    @XmlElement(name = "CommissionPercent")
    private BigDecimal commissionPercent;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "CommissionValue")
    private BigDecimal commissionValue;
    @XmlElement(name = "CommissionExtraPriceValue")
    private BigDecimal commissionExtraPriceValue;
    @XmlElement(name = "CommissionExtraPriceTotal")
    private BigDecimal commissionExtraPriceTotal;
    @XmlElement(name = "CommissionTotal")
    private BigDecimal commissionTotal;
    @XmlElement(name = "CommissionDueDate")
    private Date commissionDueDate;
    @XmlElement(name = "ProductCode")
    private String productCode;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "DueDate")
    private Date dueDate;
    @XmlElement(name = "Passager")
    private String passager;
    @XmlElement(name = "SupplierAgent")
    private SupplierAgent supplierAgent;
    @XmlElement(name = "SupplierAgentAccount")
    private SupplierAgentAccount supplierAgentAccount;
    @XmlElement(name = "CommissionType")
    private String commissionType;
    @XmlElement(name = "ProductType")
    private String productType;
}
