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
public class SupplierGlobalConnect implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private Integer agentId;
    @XmlElement(name = "Main_Index")
    private String mainIndex;
    @XmlElement(name = "Main_ContactUs")
    private String mainContactUs;
    @XmlElement(name = "RegisterBg")
    private String registerBg;
    @XmlElement(name = "General")
    private String general;
    @XmlElement(name = "AboutUs")
    private String aboutUs;
    @XmlElement(name = "ContactUs")
    private String contactUs;
    @XmlElement(name = "TermsAndConditions")
    private String termsAndConditions;
    @XmlElement(name = "Privacity")
    private String privacity;
    @XmlElement(name = "BookingView")
    private String bookingView;
    @XmlElement(name = "MyReservation")
    private String myReservation;
    @XmlElement(name = "Tours")
    private String tours;
    @XmlElement(name = "Hotels")
    private String hotels;
    @XmlElement(name = "Transfers")
    private String transfers;
    @XmlElement(name = "Packages")
    private String packages;
    @XmlElement(name = "PackageCalendar")
    private String packageCalendar;
    @XmlElement(name = "LastUpdate")
    private Date lastUpdate;
    @XmlElement(name = "Hash")
    private String hash;
    @XmlElement(name = "SupplierHubID")
    private String supplierHubID;
    @XmlElement(name = "TextsGlobalConnect")
    private TextsGlobalConnect textsGlobalConnect;
}
