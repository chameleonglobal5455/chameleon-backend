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
public class ReportBooking implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "ManagedByCompany")
    private String managedByCompany;
    @XmlElement(name = "ManagedByCompanyID")
    private String managedByCompanyID;
    @XmlElement(name = "ManagedByName")
    private String managedByName;
    @XmlElement(name = "FirstPax")
    private String firstPax;
    @XmlElement(name = "DepartureDate")
    private Date departureDate;
    @XmlElement(name = "ArrivalDate")
    private Date arrivalDate;
    @XmlElement(name = "CancellationPolicy")
    private Date cancellationPolicy;
    @XmlElement(name = "Destination")
    private String destination;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "Priority")
    private String priority;
    @XmlElement(name = "PriorityID")
    private int priorityID;
    @XmlElement(name = "TotalHotel")
    private int totalHotel;
    @XmlElement(name = "TotalDailyTour")
    private int totalDailyTour;
    @XmlElement(name = "TotalTransfer")
    private int totalTransfer;
    @XmlElement(name = "TotalTourPackage")
    private int totalTourPackage;
    @XmlElement(name = "BookingCurrency")
    private String bookingCurrency;
    @XmlElement(name = "BookingCurrencySales")
    private String bookingCurrencySales;
    @XmlElement(name = "TotalPrice")
    private BigDecimal totalPrice;
    @XmlElement(name = "TotalSalePrice")
    private BigDecimal totalSalePrice;
    @XmlElement(name = "TotalProfit")
    private BigDecimal totalProfit;
    @XmlElement(name = "TotalMarkup")
    private BigDecimal totalMarkup;
    @XmlElement(name = "PercentProfit")
    private BigDecimal percentProfit;
    @XmlElement(name = "ReportBookingItems")
    private ReportBookingItems reportBookingItems;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "Status")
    private ObjectSimpleCode status;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "TotalPaid")
    private BigDecimal totalPaid;
    @XmlElement(name = "ToPay")
    private BigDecimal ToPay;
    @XmlElement(name = "ToPaySales")
    private BigDecimal ToPaySales;
    @XmlAttribute(name = "ProviderId")
    private String providerId;
    @XmlAttribute(name = "ProviderPaid")
    private String providerPaid;
    @XmlAttribute(name = "ClientId")
    private String clientId;
    @XmlElement(name = "DtCancel")
    private Date dtCancel;
    @XmlElement(name = "BookigItem")
    private String bookigItem;
    @XmlElement(name = "ItemId")
    private String itemId;
    @XmlElement(name = "InvoiceSufix")
    private String invoiceSufix;
    @XmlElement(name = "InvoiceNumber")
    private Long invoiceNumber;
    @XmlElement(name = "InvoiceType")
    private int invoiceType;
    @XmlElement(name = "InvoiceMethod")
    private String invoiceMethod;
    @XmlElement(name = "InvoiceStatus")
    private String invoiceStatus;
    @XmlElement(name = "InvoiceDate")
    private Date invoiceDate;
    @XmlElement(name = "InvoiceAmount")
    private BigDecimal invoiceAmount;
    @XmlElement(name = "InvoiceBankCost")
    private BigDecimal invoiceBankCost;
    @XmlElement(name = "InvoiceBankAccount")
    private String invoiceBankAccount;
    @XmlElement(name = "InvoiceReference")
    private String invoiceReference;
    @XmlElement(name = "InvoiceChmlnReference")
    private String invoiceChmlnReference;
    @XmlElement(name = "InvoiceNote")
    private String invoiceNote;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "Rebooked")
    private boolean rebooked;
}
