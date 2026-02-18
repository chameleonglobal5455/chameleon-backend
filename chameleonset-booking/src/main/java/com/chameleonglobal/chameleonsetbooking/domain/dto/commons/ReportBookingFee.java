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
public class ReportBookingFee implements Serializable {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "CheckOut")
    private Date checkOut;
    @XmlElement(name = "Fee_Currency")
    private String feeCurrency;
    @XmlElement(name = "Fee_Calculated")
    private BigDecimal feeCalculated;
    @XmlElement(name = "Fee_Cancel")
    private BigDecimal fee_Cancel;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "InvoiceRef")
    private String invoiceRef;
    @XmlElement(name = "TPA_Booking")
    private TravelProfessionalAccess tpaBooking;
    @XmlElement(name = "TVP_OWNERPAYMENT")
    private TravelProfessional tvpOwnerPayment;
    @XmlElement(name = "ClientID")
    private String clientID;
    @XmlElement(name = "ProductID")
    private Long productID;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "ProductType")
    private String productType;
    @XmlElement(name = "SupplierHub")
    private SupplierHub supplierHub;
}
