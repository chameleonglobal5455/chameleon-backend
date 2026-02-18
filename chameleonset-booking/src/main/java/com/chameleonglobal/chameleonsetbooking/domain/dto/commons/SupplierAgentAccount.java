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
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentAccount implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "AccountId")
    private short accountId;
    @XmlElement(name = "FirstName")
    private String firstName;
    @XmlElement(name = "LastName")
    private String lastName;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "Enabled")
    private Boolean enabled;
    @XmlElement(name = "EnabledBooking")
    private Boolean enabledBooking;
    @XmlElement(name = "EnabledCancel")
    private Boolean enabledCancel;
    @XmlElement(name = "UserName")
    private String userName;
    @XmlElement(name = "Password")
    private String password;
    @XmlElement(name = "Hash")
    private String hash;
    @XmlElement(name = "EnabledHotel")
    private Boolean enabledHotel;
    @XmlElement(name = "EnabledDailyTour")
    private Boolean enabledDailytour;
    @XmlElement(name = "EnabledTourPackages")
    private Boolean enabledTourpackages;
    @XmlElement(name = "EnabledTransfer")
    private Boolean enabledTransfers;
    @XmlElement(name = "EnabledCarRental")
    private Boolean enabledCarRental;
    @XmlElement(name = "EnabledHotelShowTab")
    private boolean enabledHotelShowTab;
    @XmlElement(name = "EnabledDailyTourShowTab")
    private boolean enabledDailytourShowTab;
    @XmlElement(name = "EnabledPackageShowTab")
    private boolean enabledPackageShowTab;
    @XmlElement(name = "EnabledTransferShowTab")
    private boolean enabledTransfersShowTab;
    @XmlElement(name = "EnabledCarRentalShowTab")
    private boolean enabledCarRentalShowTab;
    @XmlElement(name = "RegistrationDate")
    private Date registrationDate;
    @XmlElement(name = "LastLogin")
    private Date lastLogin;
    @XmlElement(name = "B2BORB2C")
    private String b2borb2c;
    @XmlElement(name = "Profile")
    private String profile;
    @XmlElement(name = "SupplierAgent")
    private SupplierAgent supplierAgent;
    @XmlElement(name = "Showdlg_Welcome")
    private Boolean showdlg_Welcome;
    @XmlElement(name = "Showdlg_Marketplace")
    private Boolean showdlg_Marketplace;
    @XmlElement(name = "AllowDispatchSystem")
    private boolean allowDispatchSystem;
    @XmlElement(name = "ShowMarketplace")
    private Boolean showMarketplace;
    @XmlElement(name = "ShowOnList")
    private Boolean showOnList;
    @XmlElement(name = "EnabledDynamicPackage")
    private Boolean enabledDynamicPackage;
    @XmlElement(name = "IsCommissionable")
    private Boolean isCommissionable;
    @XmlElement(name = "CommissionedHotel")
    private MarkupPrice commissionedHotel;
    @XmlElement(name = "CommissionedDailyTour")
    private MarkupPrice commissionedDailyTour;
    @XmlElement(name = "CommissionedTourPackage")
    private MarkupPrice commissionedTourPackage;
    @XmlElement(name = "CommissionedTransfer")
    private MarkupPrice commissionedTransfer;
    @XmlElement(name = "CommissionedCarRental")
    private MarkupPrice commissionedCarRental;
    @XmlElement(name = "IsOutsideAgent")
    private Boolean isOutsideAgent;
    @XmlElement(name = "AgencyName")
    private String agencyName;
    @XmlElement(name = "EnabledCruise")
    private boolean enabledCruise;
    @XmlElement(name = "EnabledTravelInsurance")
    private boolean enabledTravelInsurance;
    @XmlElement(name = "EnabledAir")
    private boolean enabledAir;
    @XmlElement(name = "EnabledRoadBus")
    private boolean enabledRoadBus;
    @XmlElement(name = "EnabledCruiseShowTab")
    private boolean enabledCruiseShowTab;
    @XmlElement(name = "EnabledInsuranceShowTab")
    private boolean enabledInsuranceShowTab;
    @XmlElement(name = "EnabledAirShowTab")
    private boolean enabledAirShowTab;
    @XmlElement(name = "EnabledRoadBusShowTab")
    private boolean enabledRoadBusShowTab;
    @XmlElement(name = "EnabledDynamicShowTab")
    private boolean enabledDynamicShowTab;
    @XmlElement(name = "AllowRRI")
    private boolean allowRRI;
    @XmlElement(name = "AllowMUPT")
    private boolean allowMUPT;
    @XmlElement(name = "AllowCommAP")
    private boolean allowCommAP;
    @XmlElement(name = "AllowCommAR")
    private boolean allowCommAR;
    @XmlElement(name = "CommissionCountries")
    private List<CommissionCountry> commissionCountries;
}
