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
public class TravelProfessionalAccess implements Serializable {
    @XmlAttribute(name = "TravelProfessionalCode")
    private Long travelProfessionalCode;
    @XmlAttribute(name = "IdAccount")
    private Short idAccount;
    @XmlElement(name = "FirstName")
    private String firstName;
    @XmlElement(name = "LastName")
    private String lastName;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "EmailLanguage")
    private Language emailLanguage;
    @XmlElement(name = "Enabled")
    private String enabled;
    @XmlElement(name = "UserName")
    private String userName;
    @XmlElement(name = "Password")
    private String password;
    @XmlElement(name = "TravelProfessionalOwnewId")
    private Long travelProfessionalOwnewId;
    @XmlElement(name = "NewPassword")
    private String newPassword;
    @XmlElement(name = "Hash")
    private String hash;
    @XmlElement(name = "MarkupHotel")
    private BigDecimal markupHotel;
    @XmlElement(name = "MarkupDailyTour")
    private BigDecimal markupDailyTour;
    @XmlElement(name = "MarkupTransfers")
    private BigDecimal markupTranfers;
    @XmlElement(name = "MarkupTourPackages")
    private BigDecimal markupTourPackages;
    @XmlElement(name = "MarkupCarRental")
    private BigDecimal markupCarRental;
    @XmlElement(name = "RegistrationDate")
    private Date registrationDate;
    @XmlElement(name = "LastLogin")
    private Date lastLogin;
    @XmlElement(name = "OwnerTravelAgency")
    private String ownerTravelAgency;
    @XmlElement(name = "OwnerSystem")
    private String ownerSystem;
    @XmlElement(name = "EnableXMLConnection")
    private String enableXmlConnection;
    @XmlElement(name = "UseForWhiteLabel")
    private String useForWhiteLabel;
    @XmlElement(name = "HubXmlClient")
    private String hubXMLClient;
    @XmlElement(name = "Concierge")
    private String concierge;
    @XmlElement(name = "ShowHeader")
    private String showHeader;
    @XmlElement(name = "ShowFooter")
    private String showFooter;
    @XmlElement(name = "IFrame")
    private String IFrame;
    @XmlElement(name = "ShowLogo")
    private String showLogo;
    @XmlElement(name = "UrlImageNotLogged")
    private String urlImagenotlogged;
    @XmlElement(name = "UrlImageLogged")
    private String urlImagelogged;
    @XmlElement(name = "ShowToursBoard")
    private String showToursboard;
    @XmlElement(name = "ShowMoreDestination")
    private String showmoredestination;
    @XmlElement(name = "ShowHorizontalBanner")
    private String showHorizontalBanner;
    @XmlElement(name = "B2BOrB2C")
    private String b2bOrB2c;
    @XmlElement(name = "EnableCurrencyQuote")
    private String enableCurrencyQuote;
    @XmlElement(name = "EnableSupplierFilter")
    private String enableSupplierFilter;
    @XmlElement(name = "EnablePaymentInfo")
    private String enablePaymentInfo;
    @XmlElement(name = "EnableCacheXML")
    private String enableCacheXML;
    @XmlElement(name = "SearchOnHtlSup")
    private String searchOnHtlSup;
    @XmlElement(name = "CancelBooking")
    private String cancelBooking;
    @XmlElement(name = "ReturnAvailMethod")
    private String returnAvailMethod;
    @XmlElement(name = "DisplayChameleonSup")
    private String displayChameleonSup;
    @XmlElement(name = "CVV")
    private String cvv;
    @XmlElement(name = "TravelProfessional")
    private TravelProfessional travelProfessional;
    @XmlElement(name = "EnableChangeClient")
    private String enableChangeClient;
    @XmlElement(name = "DisplaySupplierInfo")
    private String displaySupplierInfo;
    @XmlElement(name = "IsBuyer")
    private String isBuyer;
    @XmlElement(name = "ClientBuyer")
    private BigDecimal clientBuyer;
    @XmlElement(name = "EnableSalesReports")
    private String enableSalesReports;
    @XmlElement(name = "EnableFinancialReports")
    private String enableFinancialReports;
    @XmlElement(name = "Profile")
    private String profile;
    @XmlElement(name = "ViewClientsBookings")
    private String viewClientsBookings;
    @XmlElement(name = "ViewAgentsBookings")
    private String viewAgentsBookings;
    @XmlElement(name = "Showdlg_Welcome")
    private boolean showdlg_Welcome;
}
