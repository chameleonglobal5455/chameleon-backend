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
public class AccountsReceivableItem implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "BookingRef")
    private String bookingRef;
    @XmlAttribute(name = "BookingStatus")
    private String bookingStatus;
    @XmlAttribute(name = "ProductType")
    private String productType;
    @XmlAttribute(name = "ProductId")
    private int productId;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "YearMonth")
    private String yearMonth;
    @XmlElement(name = "YearMonthDetail")
    private String yearMonthDetail;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "CPolicy")
    private BigDecimal cPolicy;
    @XmlElement(name = "Nett")
    private Price nett;
    @XmlElement(name = "Receivable")
    private Price receivable;
    @XmlElement(name = "Receipt")
    private Price receipt;
    @XmlElement(name = "Sale")
    private Price sale;
    @XmlElement(name = "BookingFee")
    private BigDecimal bookingFee;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "ProfitNet")
    private BigDecimal profitNet;
    @XmlElement(name = "PercentCutNet")
    private BigDecimal percentCutNet;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "ManagedBy")
    private String managedBy;
    @XmlElement(name = "InvoiceReference")
    private String invoiceReference;
    @XmlElement(name = "InvoiceDate")
    private Date invoiceDate;
    @XmlElement(name = "FirstPax")
    private String firstPax;
    @XmlElement(name = "Supplier")
    private String supplier;
    @XmlElement(name = "Provider")
    private String provider;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "PrivateObs")
    private String privateObs;
    @XmlElement(name = "TravelProfessional")
    private TravelProfessional travelProfessional;
    @XmlElement(name = "SupplierAgent")
    private SupplierAgent supplierAgent;
    @XmlElement(name = "Confirmed")
    private boolean confirmed;
    @XmlAttribute(name = "RoomId")
    private Long roomId;
    @XmlAttribute(name = "PriceId")
    private Long priceId;
    @XmlAttribute(name = "PriceCalcId")
    private Long priceCalcId;
    @XmlElement(name = "SupplierCode")
    private String supplierCode;
    @XmlElement(name = "ReceivableDate")
    private Date receivableDate;
    @XmlElement(name = "ReceivableStatus")
    private String receivableStatus;
    @XmlElement(name = "ReceivableType")
    private String receivableType;
    @XmlElement(name = "ReceivableNote")
    private String receivableNote;
    @XmlElement(name = "SupplierAgentAccountReceivable")
    private SupplierAgentAccount supplierAgentAccountReceivable;
}
