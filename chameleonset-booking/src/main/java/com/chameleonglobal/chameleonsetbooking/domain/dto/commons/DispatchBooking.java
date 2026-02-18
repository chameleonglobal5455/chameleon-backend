package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispatchBooking {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "DispatchId")
    private Long dispatchId;
    @XmlAttribute(name = "InsertOrUpdateOrDelete")
    private String insertOrUpdateOrDelete;
    @XmlElement(name = "ProductType")
    private CMSEnums.DispProductType productType;
    @XmlElement(name = "DispExtra")
    private DispExtra dispExtra;
    @XmlElement(name = "DispGuide")
    private DispGuide dispGuide;
    @XmlElement(name = "DispThirdParty")
    private DispThirdParty dispThirdParty;
    @XmlElement(name = "DispVehicle")
    private DispVehicle dispVehicle;
    @XmlElement(name = "Price")
    private DefaultPrice price;
    @XmlElement(name = "BookingHotel")
    private BookingHotel bookingHotel;
    @XmlElement(name = "BookingDailyTour")
    private BookingDailyTour bookingDailyTour;
    @XmlElement(name = "BookingTransfer")
    private BookingTransfer bookingTransfer;
    @XmlElement(name = "BookingTourPackage")
    private BookingTourPackage bookingTourPackage;
    @XmlElement(name = "Note")
    private String note;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "DateInsert")
    private Date dateInsert;
    @XmlElement(name = "LastUpdate")
    private Date lastUpdate;
    @XmlElement(name = "ServiceDate")
    private Date serviceDate;
}
