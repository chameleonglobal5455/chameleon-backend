package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public abstract class BasicService implements Serializable {
    private static final long serialVersionUID = 1L;
    @XmlAttribute(name = "Supplier")
    private String supplier;
    @XmlAttribute(name = "AmmendType")
    private String ammendType;
    @XmlAttribute(name = "SupplierName")
    private String supplierName;
    @XmlAttribute(name = "SubSupplier")
    private String subSupplier;
    @XmlAttribute(name = "SubSupplierName")
    private String subSupplierName;
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "CodeStatic")
    private String codeStatic;
    @XmlAttribute(name = "Status")
    private String status;
    @XmlElement(name = "Name")
    private String name;
    @XmlAttribute(name = "CodeNumber")
    private String codeNumber;
    @XmlElement(name = "Date")
    private Date date;
    @XmlElement(name = "Comment")
    private String comment;
    @XmlElement(name = "SearchID")
    private String searchID;
    @XmlElement(name = "Address")
    private Address address;
    @XmlElement(name = "PhoneNumber")
    private String phoneNumber;
    @XmlElement(name = "FaxNumber")
    private String faxNumber;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "WebSite")
    private String webSite;
    @XmlElement(name = "Rates")
    private Rates rates;
    @XmlElement(name = "OptionExtras")
    private OptionExtras optionExtras;
    @XmlElement(name = "SupplierNotes")
    private SupplierNotes supplierNotes;
    @XmlElement(name = "SpecialRequest")
    private String specialRequest;
    @XmlElement(name = "SupplierConnected")
    private SupplierConnected supplierConnected;
    @XmlAttribute(name = "PurchaseToken")
    private String purchaseToken;
    @XmlAttribute(name = "SPUI")
    private String spui;
    @XmlAttribute(name = "Network")
    private String network;
    @XmlAttribute(name = "APIIntegration")
    private boolean APIIntegration;
    @XmlAttribute(name = "SupplierPaymentType")
    private String supplierPaymentType;
    @XmlElement(name = "CurrencyQuotes")
    private CurrencyQuotes currencyQuotes;
    @XmlElement(name = "PlanTripID")
    private String planTripID;
    @XmlElement(name = "PlanTripDate")
    private Date planTripDate;
    @XmlElement(name = "PlanTripCityCode")
    private String planTripCityCode;
    @XmlElement(name = "ChameleonSelect")
    private boolean chameleonSelect;
    @XmlElement(name = "ChmlnType")
    private int chmlnType;
    @XmlElement(name = "LowPrice")
    private LowPriceInfo lowPrice;
    @XmlElement(name = "AffiliateLink")
    private AffiliateLink affiliateLink;
}
