/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Rate implements Serializable {
    @XmlAttribute(name = "Id")
    private String id;
    @XmlAttribute(name = "RateDate")
    private String rateDate;
    @XmlAttribute(name = "OwnerCode")
    private String ownerCode;
    @XmlAttribute(name = "SupplierOwnerCode")
    private String supplierOwnerCode;
    @XmlElement(name = "Availability")
    private ObjectSimpleCode availability;
    @XmlElement(name = "PaxGroupNumber")
    private Short paxGroupNumber;
    @XmlElement(name = "CancelHours")
    private Integer cancelHours;
    @XmlElement(name = "Vehicle")
    private Vehicle vehicle;
    @XmlElement(name = "RoomType")
    private ObjectSimpleCode roomType;
    @XmlElement(name = "Modality")
    private Modality modality;
    @XmlElement(name = "Category")
    private ObjectSimpleCode category;
    @XmlElement(name = "Price")
    private Price price;
    @XmlElement(name = "Route")
    private Route route;
    @XmlElement(name = "CarProgram")
    private CarProgram carProgram;
    @XmlElement(name = "CancellationPolicies")
    private CancellationPolicies cancellationPolicies;
    @XmlElement(name = "PaymentConditions")
    private PaymentConditions paymentConditions;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "DepartureTimes")
    private DepartureTimes departureTimes;
    @XmlElement(name = "BookingPaymentRules")
    private BookingPaymentRules bookingPaymentRules;
    @XmlElement(name = "Money")
    private DefaultRecord.MoneyWithRate money;
}
