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

/**
 *
 * @author Alexandre.Oliveira
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingSumary {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlElement(name = "BookingDate")
    private Date bookingDate;
    @XmlElement(name = "PaymentDueDate")
    private Date paymentDueDate;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "TotalSalePrice")
    private BigDecimal totalSaleprice;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "LastUpdate")
    private Date lastUpdate;
    @XmlElement(name = "Status")
    private ObjectSimpleCode status;
    @XmlElement(name = "TotalItensDailyTour")
    private Integer totalItensDailyTour;
    @XmlElement(name = "TotalItensTransfers")
    private Integer totalItensTransfers;
    @XmlElement(name = "TotalItensHotels")
    private Integer totalItensHotels;
    @XmlElement(name = "TotalTourPackages")
    private Integer totalTourPackages;
    @XmlElement(name = "FirstPax")
    private String firstPax;
    @XmlElement(name = "ManagedCompany")
    private String managedCompany;
    @XmlElement(name = "ManagedUser")
    private String managedUser;
    @XmlElement(name = "BookingTotalPrices")
    private BookingTotalPrices bookingTotalPrices;
    @XmlElement(name = "TotalPaid")
    private BigDecimal totalPaid;
    @XmlElement(name = "TotalDispatch")
    private Integer totalDispatch;
    @XmlElement(name = "SupplierAgentAccountBookedBy")
    private SupplierAgentAccount supplierAgentAccountBookedBy;
}
