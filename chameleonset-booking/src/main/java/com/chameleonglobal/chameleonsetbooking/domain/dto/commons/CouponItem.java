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
public class CouponItem implements Serializable {
    @XmlAttribute(name = "Coupon")
    private String coupon;
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "DateUsed")
    private Date dateUsed;
    @XmlElement(name = "SupplierAccountOwner")
    private SupplierAccount supplierAccountOwner;
    @XmlElement(name = "SupplierAccountUser")
    private SupplierAccount supplierAccountUser;
}
