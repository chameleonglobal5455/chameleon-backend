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
public class Coupon implements Serializable {
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "Quantity")
    private short quantity;
    @XmlElement(name = "Used")
    private short used;
    @XmlElement(name = "StartDate")
    private Date startDate;
    @XmlElement(name = "EndDate")
    private Date endDate;
    @XmlElement(name = "Enabled")
    private boolean enabled;
    @XmlElement(name = "CouponValidPerClient")
    private boolean couponValidPerClient;
    @XmlElement(name = "DiscountType")
    private String discountType;
    @XmlElement(name = "DiscountValue")
    private BigDecimal discountValue;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "CouponItems")
    private CouponItems couponItems;
    @XmlElement(name = "SupplierAgent")
    private SupplierAgent supplierAgent;
}
