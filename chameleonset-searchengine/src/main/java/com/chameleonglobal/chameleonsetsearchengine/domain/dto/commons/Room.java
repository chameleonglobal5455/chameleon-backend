/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;


import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Room implements Serializable {
    @XmlAttribute(name = "Id")
    private String id;
    @XmlAttribute(name = "Refundable")
    private Boolean refundable;
    @XmlAttribute(name = "Packaging")
    private boolean packaging;
    @XmlAttribute(name = "Token")
    private String token;
    @XmlAttribute(name = "Quantity")
    private Integer quantity;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "CheckInDate")
    private String checkInDate;
    @XmlElement(name = "CheckOutDate")
    private String checkOutDate;
    @XmlElement(name = "Board")
    private ObjectSimpleCodeWithSupplier board;
    @XmlElement(name = "Offer")
    private ObjectSimpleCode offer;
    @XmlElement(name = "EssentialInformations")
    private EssentialInformations essentialInformations;
    @XmlElement(name = "RoomType")
    private RoomType roomType;
    @XmlElement(name = "Availability")
    private ObjectSimpleCode availability;
    @XmlAttribute(name = "roomCandidateRefId")
    private String roomCandidateRefId;
    @XmlElement(name = "Category")
    private ObjectSimpleCode category;
    @XmlElement(name = "Price")
    private Price price;
    @XmlElement(name = "TaxAndFees")
    private TaxAndFees taxAndFees;
    @XmlElement(name = "PurchaseToken")
    private String purchaseToken;
    @XmlElement(name = "CancellationPolicies")
    private CancellationPolicies cancellationPolicies;
    @XmlElement(name = "RoomSupplements")
    private RoomSupplements roomSupplements;
    @XmlElement(name = "Rate")
    private List<Rate> rate = new ArrayList<>();
    @XmlElement(name = "Rates")
    private Rates rates;
    @XmlElement(name = "RoomDescription")
    private String roomDescription;
    @XmlElement(name = "PriceChanged")
    private Boolean priceChanged;
    @XmlElement(name = "ExtraNightsBefore")
    private Short extraNightsBefore;
    @XmlElement(name = "ExtraNightsAfter")
    private Short extraNightsAfter;
    @XmlElement(name = "Promotions")
    private Promotions promotions;
    @XmlElement(name = "RoomRates")
    private RoomRates roomRates;
    @XmlElement(name = "Money")
    private DefaultRecord.MoneyWithRate money;
}
