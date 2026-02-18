/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class AvailableRoom implements Serializable {
    @XmlAttribute(name = "Id")
    private String id;
    @XmlAttribute(name = "TotalAvailRoom")
    private BigDecimal totalAvailRoom;
    @XmlAttribute(name = "CurrencyTotal")
    private String currencyTotal;
    @XmlElement(name = "Contract")
    private Contract contract;
    @XmlAttribute(name = "Supplier")
    private String supplier;
    @XmlAttribute(name = "SupplierName")
    private String supplierName;
    @XmlAttribute(name = "SubSupplier")
    private String subSupplier;
    @XmlAttribute(name = "Network")
    private String network;
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "CodeNumber")
    private String codeNumber;
    @XmlAttribute(name = "ProcessId")
    private String processId;
    @XmlAttribute(name = "SupplierPaymentType")
    private String supplierPaymentType;
    @XmlElement(name = "Room")
    private List<Room> room = new ArrayList<>();
    @XmlElement(name = "RatePlans")
    private RatePlans ratePlans;
    @XmlElement(name = "RoomTypes")
    private RoomTypes roomTypes;
    @XmlElement(name = "RoomRates")
    private RoomRates roomRates;
    @XmlElement(name = "Promotions")
    private Promotions promotions;
    @XmlElement(name = "Display")
    private boolean display;
    @XmlAttribute(name = "DepositRule")
    private String depositRule;
    @XmlAttribute(name = "DepositValue")
    private BigDecimal depositValue;
    @XmlElement(name = "SupplierConnected")
    private SupplierConnected supplierConnected;
    @XmlElement(name = "Selected")
    private boolean selected;
    @XmlElement(name = "BookingPaymentRules")
    private BookingPaymentRules bookingPaymentRules;
}
