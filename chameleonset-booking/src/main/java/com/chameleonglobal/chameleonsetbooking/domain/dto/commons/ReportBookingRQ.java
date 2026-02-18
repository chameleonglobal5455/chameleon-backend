/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ReportBookingRQ extends BasicRQ {
    @XmlElement(name = "SendTo")
    private String sendTo;
    @XmlElement(name = "BookingId")
    private String bookingId;
    @XmlElement(name = "SupplierBookingId")
    private String supplierBookingId;
    @XmlElement(name = "ItemTypeInsideBooking")
    private String itemTypeInsideBooking;
    @XmlElement(name = "TravelProfessionalCode")
    private Long travelProfessionalCode;
    @XmlElement(name = "TravelProfessionalAccessCode")
    private Short travelProfessionalAccessCode;
    @XmlElement(name = "CancellationPolicyStart")
    private Date cancellationPolicyStart;
    @XmlElement(name = "CancellationPolicyEnd")
    private Date cancellationPolicyEnd;
    @XmlElement(name = "Passenger")
    private String passenger;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "StartDateType")
    private String startDateType;
    @XmlElement(name = "DepartureStart")
    private Date departureStart;
    @XmlElement(name = "DepartureEnd")
    private Date departureEnd;
    @XmlElement(name = "CreationDateType")
    private String creationDateType;
    @XmlElement(name = "CreationStart")
    private Date creationStart;
    @XmlElement(name = "CreationEnd")
    private Date creationEnd;
    @XmlElement(name = "PaymentDueDateType")
    private String paymentDueDateType;
    @XmlElement(name = "PaymentStatus")
    private String paymentStatus;
    @XmlElement(name = "PaymentDueDateStart")
    private Date paymentDueDateStart;
    @XmlElement(name = "PaymentDueDateEnd")
    private Date paymentDueDateFinish;
    @XmlElement(name = "ShowCancelled")
    private Boolean showCancelled;
    @XmlElement(name = "ConditionType")
    private String conditionType;
    @XmlElement(name = "ConditionTime")
    private String conditionTime;
    @XmlElement(name = "ShowOwnerContract")
    private String showOwnerContract;
    @XmlElement(name = "InvoiceReference")
    private String invoiceReference;
    @XmlElement(name = "ArrivalStart")
    private Date arrivalStart;
    @XmlElement(name = "ArrivalEnd")
    private Date arrivalEnd;
    @XmlElement(name = "SupplierAgent")
    private SupplierAgent supplierAgent;
    @XmlElement(name = "ReportBookings")
    private ReportBookings reportBookings;
    @XmlElement(name = "FinancialReport")
    private FinancialReport financialReport;
    @XmlElement(name = "MarketPlaceProducts")
    private MarketPlaceProducts marketPlaceProducts;
    @XmlElement(name = "DispatchReportMaintenance")
    private DispatchReport dispatchReportMaintenance;
}
