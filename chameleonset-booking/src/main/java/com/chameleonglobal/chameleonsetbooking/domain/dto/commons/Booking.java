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

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Booking {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "BookingUUID")
    private String bookingUUID;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "Status")
    private ObjectSimpleCode status;
    @XmlElement(name = "LastUpdate")
    private Date lastUpdate;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "CheckOut")
    private Date checkOut;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "TotalPrice")
    private BigDecimal totalPrice;
    @XmlElement(name = "TotalProfit")
    private BigDecimal totalProfit;
    @XmlElement(name = "TotalSalePrice")
    private BigDecimal totalSaleprice;
    @XmlElement(name = "TotalPaid")
    private BigDecimal totalPaid;
    @XmlElement(name = "TotalBookingFee")
    private BigDecimal totalBookingFee;
    @XmlElement(name = "MarkupGlobal")
    private BigDecimal markupGlobal;
    @XmlElement(name = "TotalMarkupGlobal")
    private BigDecimal totalMarkupGlobal;
    @XmlElement(name = "TotalMarkupTravelProfessional")
    private BigDecimal totalMarkupTravelProfessional;
    @XmlElement(name = "MarkupTravelStaff")
    private BigDecimal markupTravelStaff;
    @XmlElement(name = "TotalMarkupStaff")
    private BigDecimal totalMarkupStaff;
    @XmlElement(name = "TravelAccount")
    private TravelProfessionalAccess travelProfessionalAccess;
    @XmlElement(name = "SupplierAgentAccount")
    private SupplierAgentAccount supplierAgentAccount;
    @XmlElement(name = "SupplierAgentAccountBookedBy")
    private SupplierAgentAccount supplierAgentAccountBookedBy;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "BookingDailyTours")
    private BookingDailyTours bookingDailyTours;
    @XmlElement(name = "BookingTransfers")
    private BookingTransfers bookingTransfers;
    @XmlElement(name = "BookingHotels")
    private BookingHotels bookingHotels;
    @XmlElement(name = "BookingTourPackages")
    private BookingTourPackages bookingTourPackages;
//    @XmlElement(name = "BookingRentalCars")
//    private BookingRentalCars bookingRentalCars;
    @XmlElement(name = "BookingPayments")
    private BookingPayments bookingPayments;
    @XmlElement(name = "Guests")
    private Guests guest;
    @XmlElement(name = "PrintBooking")
    private String printBooking;
    @XmlElement(name = "BookingTotalPrices")
    private BookingTotalPrices bookingTotalPrices;
    @XmlElement(name = "Obs")
    private String obs;
    @XmlElement(name = "PrivateObs")
    private String privateObs;
    @XmlAttribute(name = "CompanyOwnerId")
    private Long companyOwnerId;
    @XmlAttribute(name = "B2C_OwnerCode")
    private Long b2c_OwnerCode;
    @XmlElement(name = "B2C_Email")
    private String b2c_Email;
    @XmlElement(name = "BookingLogs")
    private BookingLogs bookingLogs;
    @XmlElement(name = "BookingMerges")
    private BookingMerges bookingMerges;
    @XmlElement(name = "DispatchBookings")
    private DispatchBookings dispatchBookings;
    @XmlElement(name = "BookingFeeReports")
    private BookingFeeReports bookingFeeReports;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "CouponUsed")
    private String couponUsed;
    @XmlElement(name = "BookingPaymentRules")
    private BookingPaymentRules bookingPaymentRules;
    @XmlElement(name = "Quotationid")
    private Long quotationid;
    @XmlElement(name = "Quotationversion")
    private Long quotationversion;
}
