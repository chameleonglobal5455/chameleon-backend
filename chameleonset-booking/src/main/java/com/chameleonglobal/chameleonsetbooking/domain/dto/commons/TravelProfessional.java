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
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TravelProfessional implements Serializable {
    @XmlAttribute(name = "Code")
    private Long code;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "LogoPath")
    private String logoPath;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "EmailLanguage")
    private Language emailLanguage;
    @XmlElement(name = "EmailNotification")
    private String emailNotification;
    @XmlElement(name = "OfficeName")
    private String officeName;
    @XmlElement(name = "Address")
    private Address address;
    @XmlElement(name = "AddressPayment")
    private Address addressPayment;
    @XmlElement(name = "Phone")
    private String phone;
    @XmlElement(name = "CelPhone")
    private String celPhone;
    @XmlElement(name = "Fax")
    private String fax;
    @XmlElement(name = "Website")
    private String webSite;
    @XmlElement(name = "Note")
    private String note;
    @XmlElement(name = "PaymentMethod")
    private String paymentMethod;
    @XmlElement(name = "AllowBooking")
    private String allowBooking;
    @XmlElement(name = "MarkupDailyTour")
    private BigDecimal markupDailyTour;
    @XmlElement(name = "MarkupHotel")
    private BigDecimal markupHotel;
    @XmlElement(name = "MarkupTourPackages")
    private BigDecimal markupTourPackages;
    @XmlElement(name = "MarkupTranfers")
    private BigDecimal markupTranfers;
    @XmlElement(name = "MarkupCarRental")
    private BigDecimal markupCarRental;
    @XmlElement(name = "ContactName")
    private String contactName;
    @XmlElement(name = "BookingEmail")
    private String bookingEmail;
    @XmlElement(name = "AccountEmail")
    private String accountEmail;
    @XmlElement(name = "RegistrationDate")
    private Date registrationDate;
    @XmlElement(name = "NetOrCommissioned")
    private String netOrCommissioned;
    @XmlElement(name = "NetOrCommissionedValue")
    private BigDecimal netOrCommissionedValue;
    @XmlElement(name = "SimpleDescriptionCompany")
    private String simpledescriptioncompany;
    @XmlElement(name = "UrlFacebook")
    private String urlFacebook;
    @XmlElement(name = "UrlTwitter")
    private String urlTwitter;
    @XmlElement(name = "UrlInstagram")
    private String urlInstagram;
    @XmlElement(name = "UrlPinterest")
    private String urlPinterest;
    @XmlElement(name = "UrlYoutube")
    private String urlYoutube;
    @XmlElement(name = "UrlLinkedin")
    private String urlLinkedin;
    @XmlElement(name = "RequiredOpcPermit")
    private boolean requiredOpcPermit;
    @XmlElement(name = "OpcPermit")
    private String opcPermit;
    @XmlElement(name = "ccv")
    private String ccv;
    @XmlElement(name = "TravelProfessionalOwner")
    private TravelProfessional travelProfessionalOwner;
}
