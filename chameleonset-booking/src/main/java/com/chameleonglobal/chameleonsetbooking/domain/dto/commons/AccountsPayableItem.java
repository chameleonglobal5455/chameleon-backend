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
public class AccountsPayableItem implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "ProductId")
    private int productId;
    @XmlAttribute(name = "RoomId")
    private Long roomId;
    @XmlAttribute(name = "PriceId")
    private Long priceId;
    @XmlAttribute(name = "PriceCalcId")
    private Long priceCalcId;
    @XmlElement(name = "SupplierAgentFrom")
    private SupplierAgent supplierAgentFrom;
    @XmlElement(name = "SupplierAgentTo")
    private SupplierAgent supplierAgentTo;
    @XmlElement(name = "Nett")
    private Price nett;
    @XmlElement(name = "Sale")
    private Price sale;
    @XmlElement(name = "PaymentDate")
    private Date paymentDate;
    @XmlElement(name = "PaymentAmount")
    private Price paymentAmount;
    @XmlElement(name = "SupplierAgentAccountPayment")
    private SupplierAgentAccount supplierAgentAccountPayment;
    @XmlElement(name = "PaymentStatus")
    private String paymentStatus;
    @XmlAttribute(name = "ProductType")
    private String productType;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "InvoiceRef")
    private String invoiceRef;
    @XmlElement(name = "InvoiceDate")
    private Date invoiceDate;
    @XmlElement(name = "FirstPax")
    private String firstPax;
    @XmlElement(name = "BookingRef")
    private String bookingRef;
    @XmlAttribute(name = "BookingStatus")
    private String bookingStatus;
    @XmlElement(name = "ToPay")
    private String toPay;
    @XmlElement(name = "Supplier")
    private String supplier;
    @XmlElement(name = "SupplierCode")
    private String supplierCode;
    @XmlElement(name = "Provider")
    private String provider;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "InvoiceType")
    private String invoiceType;
    @XmlElement(name = "InvoiceNote")
    private String invoiceNote;
    @XmlElement(name = "InvoiceBank")
    private String invoiceBank;
    @XmlElement(name = "InvoiceDueDate")
    private Date invoiceDueDate;
    @XmlElement(name = "VerifiedChecked")
    private BigDecimal verifiedChecked;
    @XmlElement(name = "InvoiceAmount")
    private BigDecimal invoiceAmount;
    @XmlElement(name = "Receivable")
    private Price receivable;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "ActionType")
    private String actionType;
    @XmlElement(name = "InternalRemarks")
    private String internalRemarks;
    @XmlElement(name = "ExternalRemarks")
    private String externalRemarks;
    @XmlElement(name = "PaymentNote")
    private String paymentAmountNote;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
}
