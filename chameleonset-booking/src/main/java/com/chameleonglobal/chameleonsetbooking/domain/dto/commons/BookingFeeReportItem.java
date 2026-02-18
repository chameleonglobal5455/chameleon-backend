package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingFeeReportItem {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "IndexId")
    private Long indexID;
    @XmlAttribute(name = "GroupId")
    private Long groupId;
    @XmlElement(name = "Total")
    private BigDecimal total;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "PercenteBookingFee")
    private BigDecimal percenteBookingFee;
    @XmlElement(name = "BookingFeeValue")
    private BigDecimal bookingFeeValue;
    @XmlElement(name = "CreatePayment")
    private Date createPayment;
    @XmlElement(name = "PaymentStatus")
    private String paymentStatus;
    @XmlElement(name = "PaymentDate")
    private Date paymentDate;
    @XmlElement(name = "PaymentValue")
    private BigDecimal paymentValue;
    /**
     * 1 - Cash
     * 2 - Check
     * 3 - Bank transfer
     * 4 - Credit card
     * 5 - Mail order
     * 6 - Journal entry
     * 7 - Confirming
     * 8 - Promissory note
     * 9 - Virtual credit card
     */
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "PaymentReference")
    private String paymentReference;
    @XmlElement(name = "PaymentNote")
    private String paymentNote;
    @XmlElement(name = "BookingDailyTour")
    private BookingDailyTour bookingDailyTour;
    @XmlElement(name = "BookingHotel")
    private BookingHotel bookingHotel;
    @XmlElement(name = "BookingTransfer")
    private BookingTransfer bookingTransfer;
    @XmlElement(name = "BookingTourPackage")
    private BookingTourPackage bookingTourPackage;
    @XmlElement(name = "InvoiceItem")
    private InvoiceItem invoiceItem;
    @XmlElement(name = "SupplierAgentFrom")
    private SupplierAgent supplierAgentFrom;
    @XmlElement(name = "SupplierAgentTo")
    private SupplierAgent supplierAgentTo;
    @XmlElement(name = "SupplierAgentAccountPayment")
    private SupplierAgentAccount SupplierAgentAccountPayment;
    @XmlElement(name = "BookingCreateDate")
    private Date bookingCreateDate;
    @XmlElement(name = "Country")
    private Country country;
    @XmlElement(name = "CreateBooking_DateFrom")
    private Date createBooking_DateFrom;
    @XmlElement(name = "CreateBooking_DateTo")
    private Date createBooking_DateTo;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "CheckOut")
    private Date checkOut;
    @XmlElement(name = "TotalPurchase")
    private BigDecimal totalPurchase;
    @XmlElement(name = "PercentBookingFeeSupplier")
    private BigDecimal percentBookingFeeSupplier;
    @XmlElement(name = "TotalOBookingFeeSupplier")
    private BigDecimal totalOBookingFeeSupplier;
}
