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
public class BookingTourPackage implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TourPackageId")
    private Integer tourPackageId;
    @XmlElement(name = "ProviderId")
    private String providerID;
    @XmlAttribute(name = "BookingRef")
    private String bookingRef;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "TourPackageCode")
    private String tourPackageCode;
    @XmlElement(name = "TourPackageName")
    private String tourPackageName;
    @XmlElement(name = "TourPackageDate")
    private Date tourPackageDate;
    @XmlElement(name = "DurationDay")
    private Short durationDay;
    @XmlElement(name = "DurationNight")
    private Short durationNight;
    @XmlElement(name = "DurationNightToCalc")
    private Short durationNightToCalc;
    @XmlElement(name = "Languages")
    private String languages;
    @XmlElement(name = "DestinationCity")
    private City destinationCity;
    @XmlElement(name = "AccommodationCategoty")
    private ObjectSimpleCode accommodationCategoty;
    @XmlElement(name = "MealPlan")
    private ObjectSimpleCode mealPlan;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Program")
    private String program;
    @XmlElement(name = "ProgramInclude")
    private String programInclude;
    @XmlElement(name = "ProgramNonInclude")
    private String programNonInclude;
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "StatusResponseProvider")
    private String statusResponseProvider;
    @XmlElement(name = "ReserveStatusProvider")
    private String reserveStatusProvider;
    @XmlElement(name = "ConfirmationNumber")
    private String confirmationNumber;
    @XmlElement(name = "CreationDate")
    private Date creationDate;
    @XmlElement(name = "dtCancel")
    private Date dtCancel;
    @XmlElement(name = "StatusCancel")
    private String statusCancel;
    @XmlElement(name = "TravelAccountCancel")
    private TravelProfessionalAccess travelProfessionalAccess;
    @XmlElement(name = "CancelNote")
    private String cancelNote;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "InvoiceType")
    private int invoiceType;
    @XmlElement(name = "InvoiceMethod")
    private String invoiceMethod;
    @XmlElement(name = "InvoiceStatus")
    private String invoiceStatus;
    @XmlElement(name = "InvoiceDate")
    private Date invoiceDate;
    @XmlElement(name = "InvoiceAmount")
    private BigDecimal invoiceAmount;
    @XmlElement(name = "InvoiceBankCost")
    private BigDecimal invoiceBankCost;
    @XmlElement(name = "InvoiceReference")
    private String invoiceReference;
    @XmlElement(name = "InvoiceChmlnReference")
    private String invoiceChmlnReference;
    @XmlElement(name = "InvoiceNote")
    private String invoiceNote;
    @XmlElement(name = "InvoiceTravelAccount")
    private TravelProfessionalAccess invoiceTravelAccount;
    @XmlElement(name = "Vouchersenddate")
    private Date vouchersenddate;
    @XmlElement(name = "VoucherTravelAccount")
    private TravelProfessionalAccess voucherTravelAccount;
    @XmlElement(name = "SpecialRequest")
    private String specialRequest;
    @XmlElement(name = "Supplier")
    private Supplier supplier;
    @XmlElement(name = "NeedFullPaxInfo")
    private String needFullPaxInfo;
    @XmlElement(name = "BookingTourPackageRooms")
    private BookingTourPackageRooms bookingTourPackageRooms;
    @XmlElement(name = "DestinationId")
    private Integer destinationId;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "RequestXML")
    private String requestXML;
    @XmlElement(name = "ResponseXML")
    private String responseXML;
    @XmlElement(name = "AcceptRekectDescr")
    private String acceptRekectDescr;
    @XmlElement(name = "BookingTourPackageExtras")
    private BookingTourPackageExtras bookingTourPackageExtras;
    @XmlElement(name = "RequiredNationality")
    private Boolean requiredNationality;
    @XmlElement(name = "RequiredBirthdate")
    private Boolean requiredBirthdate;
    @XmlElement(name = "RequiredPassport")
    private Boolean requiredPassport;
    @XmlElement(name = "TimeId")
    private String timeId;
    @XmlElement(name = "SubCategory")
    private String subCategory;
    @XmlElement(name = "Confirmed")
    private String confirmed;
    @XmlElement(name = "AccommodationAddress")
    private String accommodationAddress;
    @XmlElement(name = "Last_Dispatch_Update")
    private Date last_Dispatch_Update;
    @XmlElement(name = "Change_Status_By")
    private String change_Status_By;
    @XmlElement(name = "SupplierAgentAccount_DispacthUpdate")
    private SupplierAgentAccount supplierAgentAccount_DispacthUpdate;
    @XmlElement(name = "User_DispacthUpdate")
    private User user_DispacthUpdate;
    @XmlElement(name = "Network")
    private String network;
    @XmlElement(name = "TourPackageResources")
    private TourPackageResources tourPackageResources;
    @XmlElement(name = "SubSupplier")
    private String subSupplier;
}
