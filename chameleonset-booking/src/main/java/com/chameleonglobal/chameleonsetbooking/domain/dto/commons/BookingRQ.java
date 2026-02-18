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
import java.util.Date;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingRQ extends BasicRqWithPax implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "AmmendType")
    private String ammendType;
    @XmlAttribute(name = "BookingUUID")
    private String bookingUUID;
    @XmlElement(name = "SupplierFileNumber")
    private String supplierFileNumber;
    @XmlElement(name = "SupplierOffice")
    private String supplierOffice;
    @XmlElement(name = "ReportBookingRQ")
    private ReportBookingRQ reportBookingRQ;
    @XmlElement(name = "Hotels")
    private Hotels hotels;
    @XmlElement(name = "DailyTours")
    private DailyTours dailyTours;
    @XmlElement(name = "Transfers")
    private Transfers transfers;
    @XmlElement(name = "TourPackages")
    private TourPackages tourPackages;
    @XmlElement(name = "BookingPayments")
    private BookingPayments bookingPayments;
    @XmlElement(name = "BookingPaymentRules")
    private BookingPaymentRules bookingPaymentRules;
    @XmlElement(name = "BookingHotels")
    private BookingHotels bookingHotels;
    @XmlElement(name = "BookingTransfers")
    private BookingTransfers bookingTransfer;
    @XmlElement(name = "BookingTourPackages")
    private BookingTourPackages bookingTourPackage;
    @XmlElement(name = "BookingDailyTours")
    private BookingDailyTours bookingDailyTours;
    @XmlElement(name = "CustomerRemarks")
    private String customerRemarks;
    @XmlElement(name = "InternalRemarks")
    private String internalRemarks;
    @XmlElement(name = "CompanyNameMain")
    private String companyNameMain;
    @XmlElement(name = "CompanyIdMain")
    private String companyIdMain;
    @XmlElement(name = "RequestDate")
    private Date requestDate;
    @XmlElement(name = "BookingMerges")
    private BookingMerges bookingMerges;
    @XmlElement(name = "SearchAllDispatch")
    private boolean searchAllDispatch;
    @XmlElement(name = "SearchResourceOnProducts")
    private boolean searchResourceOnProducts;
    @XmlElement(name = "SupplierAgentAccountBookedBy")
    private SupplierAgentAccountBookedBy supplierAgentAccountBookedBy;
    @XmlElement(name = "Coupon")
    private Coupon coupon;
    @XmlElement(name = "DiscountByValue")
    private DiscountByValue discountByValue;
    @XmlElement(name = "BookingDispatchControl")
    private BookingDispatchControl bookingDispatchControl;
    @XmlElement(name = "MarkupsOrCommissionsOnBooking")
    private List<MarkupOrCommissionOnBooking> markupOrCommissionOnBooking;
    @XmlElement(name = "Obs")
    private String obs;
    @XmlElement(name = "Reference")
    private String reference;
}
