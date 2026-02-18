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
public class BookingMerge implements Serializable {
    @XmlAttribute(name = "BookingOwner")
    private Long bookingOwner;
    @XmlAttribute(name = "BookingMerged")
    private Long bookingMerged;
    @XmlElement(name = "BookingTotalPrices")
    private BookingTotalPrices bookingTotalPrices;
    @XmlElement(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "SupplierAgentAccount")
    private SupplierAgentAccount supplierAgentAccount;
}
