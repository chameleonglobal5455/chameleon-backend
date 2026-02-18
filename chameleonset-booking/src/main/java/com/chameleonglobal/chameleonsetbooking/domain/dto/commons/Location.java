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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Location implements Serializable {
    @XmlElement(name = "Country")
    private Country country;
    @XmlElement(name = "City")
    private City city;
    @XmlElement(name = "Zone")
    private Zone zone;
    @XmlElement(name = "Airport")
    private Airport airport;
    @XmlElement(name = "DateLocation")
    private Date dateLocation;
    @XmlElement(name = "HourLocation")
    private String hourLocation;
    @XmlAttribute(name = "Code")
    private Long code;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "SupplierLocationCode")
    private String supplierLocationCode;
    @XmlElement(name = "TransferZone")
    private String transferZone;
    @XmlElement(name = "DetailsRequired")
    private String detailsRequired;
    @XmlElement(name = "LocationType")
    private LocationRefType locationType;
    @XmlElement(name = "LocationMeetingPoints")
    private LocationMeetingPoints locationMeetingPoints;
    @XmlElement(name = "FlightCompany")
    private String flightCompany;
    @XmlElement(name = "PickupCode")
    private String pickupCode;
    @XmlElement(name = "PickupNumber")
    private String pickupNumber;
    @XmlElement(name = "PickupHour")
    private String pickupHour;
    @XmlElement(name = "PickupMinute")
    private String pickupMinute;
    @XmlElement(name = "TrainCompanyName")
    private String trainCompanyName;
    @XmlElement(name = "TrainNumber")
    private String trainNumber;
    @XmlElement(name = "TrainHour")
    private String trainHour;
    @XmlElement(name = "TrainMinute")
    private String trainMinute;
    @XmlElement(name = "VesselName")
    private String vesselName;
    @XmlElement(name = "VesselHour")
    private String vesselHour;
    @XmlElement(name = "VesselMinute")
    private String vesselMinute;
    @XmlElement(name = "Address")
    private String address;
    @XmlElement(name = "Latitude")
    private String latitude;
    @XmlElement(name = "Longitude")
    private String longitude;
    @XmlElement(name = "LocationDescription")
    private String locationDescription;
}
