/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
public class TravelAccountReceivable implements Serializable {
    @XmlAttribute(name = "Code")
    private Long code;
    @XmlAttribute(name = "ProcessType")
    private String processType;
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "BookingStatus")
    private String bookingStatus;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "FutureReceivable")
    private FutureReceivable futureReceivable;
    @XmlElement(name = "PastDueReceivable")
    private PastDueReceivable pastDueReceivable;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "YearMonth")
    private String yearMonth;
    @XmlElement(name = "YearMonthDetail")
    private String yearMonthDetail;
    @XmlElement(name = "ToPay")
    private BigDecimal toPay;
    @XmlElement(name = "ToReceive")
    private BigDecimal toReceive;
    @XmlElement(name = "BookingFee")
    private BigDecimal bookingFee;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "ManagedBy")
    private BigDecimal managedBy;
    @XmlElement(name = "FirstPax")
    private String firstPax;
}
