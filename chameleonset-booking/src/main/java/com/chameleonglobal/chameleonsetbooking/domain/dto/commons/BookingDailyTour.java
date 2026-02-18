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
public class BookingDailyTour implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "DailyTourId")
    private Integer dailyTourId;
    @XmlAttribute(name = "BookingRef")
    private String bookingRef;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "DailyTourCode")
    private String dailyTourcode;
    @XmlElement(name = "dailyTourName")
    private String dailyTourName;
    @XmlElement(name = "creationDate")
    private Date creationDate;
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "StatusResponseProvider")
    private String statusResponseProvider;
    @XmlElement(name = "ReserveStattusProvider")
    private String reserveStattusProvider;
    @XmlElement(name = "ConfirmationNumber")
    private String confirmationNumber;
    @XmlElement(name = "DtCancel")
    private Date dtCancel;
    @XmlElement(name = "StatusCancel")
    private String statusCancel;
    @XmlElement(name = "TravelAccountCancel")
    private TravelProfessionalAccess travelProfessionalAccess;
    @XmlElement(name = "CancelNote")
    private String cancelNote;
    @XmlElement(name = "ProviderId")
    private String providerId;
    @XmlElement(name = "SubProviderId")
    private String subProviderId;
    @XmlElement(name = "Languages")
    private String languages;
    @XmlElement(name = "ServiceDate")
    private Date serviceDate;
    @XmlElement(name = "DestinationCity")
    private City destinationCity;
    @XmlElement(name = "Modality")
    private ObjectSimpleCode modality;
    @XmlElement(name = "Categorie")
    private ObjectSimpleCode categorie;
    @XmlElement(name = "Duration")
    private Long duration;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "ContractName")
    private String contractName;
    @XmlElement(name = "IncommingOffice")
    private String incommingOffice;
    @XmlElement(name = "CommentContract")
    private String commentContract;
    @XmlElement(name = "Combo")
    private String combo;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Program")
    private String program;
    @XmlElement(name = "PriceIncludes")
    private String priceIncludes;
    @XmlElement(name = "PriceNonIncludes")
    private String priceNonIncludes;
    @XmlElement(name = "ModalityDetail")
    private String modalityDetails;
    @XmlElement(name = "SPUI")
    private String spui;
    @XmlElement(name = "VatNumber")
    private String vatNumber;
    @XmlElement(name = "Supplier")
    private String supplier;
    @XmlElement(name = "SupplierName")
    private String supplierName;
    @XmlElement(name = "SubSupplier")
    private String subSupplier;
    @XmlElement(name = "SupplierCode")
    private Short supplierCode;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "TotalADT")
    private Short totalADT;
    @XmlElement(name = "AgeCHD1")
    private Short ageCHD1;
    @XmlElement(name = "AgeCHD2")
    private Short ageCHD2;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "BookingDailyTourPrices")
    private BookingDailyTourPrices bookingDailyTourPrices;
    @XmlElement(name = "BookingDailyCancellationPolicies")
    private BookingDailyCancellationPolicies bookingDailyCancellationPolicies;
    @XmlElement(name = "BookingDailyTourExtras")
    private BookingDailyTourExtras bookingDailyTourExtras;
    @XmlElement(name = "Guests")
    private Guests guest;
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
    @XmlElement(name = "MeetingPointInformed")
    private String meetingPointInformed;
    @XmlElement(name = "MeetingPointDetail")
    private String meetingPointDetail;
    @XmlElement(name = "SupplierVoucherNote")
    private String supplierVoucherNote;
    @XmlElement(name = "VoucherNote")
    private String voucherNote;
    @XmlElement(name = "DestinationId")
    private Integer destinationId;
    @XmlElement(name = "FullPaxInformation")
    private String fullPaxInformation;
    @XmlElement(name = "OwnerContract")
    private String ownerContract;
    @XmlElement(name = "RequestXML")
    private String requestXML;
    @XmlElement(name = "ResponseXML")
    private String responseXML;
    @XmlElement(name = "AcceptRekectDescr")
    private String acceptRekectDescr;
    @XmlElement(name = "TimeId")
    private String timeId;
    @XmlElement(name = "BookingDailyTourETickets")
    private BookingDailyTourETickets bookingDailyTourETickets;
    @XmlElement(name = "AccommodationAddress")
    private String accommodationAddress;
    @XmlElement(name = "Confirmed")
    private String confirmed;
    @XmlElement(name = "Network")
    private String network;
    @XmlElement(name = "Last_Dispatch_Update")
    private Date last_Dispatch_Update;
    @XmlElement(name = "Change_Status_By")
    private String change_Status_By;
    @XmlElement(name = "SupplierAgentAccount_DispacthUpdate")
    private SupplierAgentAccount supplierAgentAccount_DispacthUpdate;
    @XmlElement(name = "User_DispacthUpdate")
    private User user_DispacthUpdate;
    @XmlElement(name = "DailyTourResources")
    private DailyTourResources dailyTourResources;
    @XmlElement(name = "DurationType")
    private String durationType;
    @XmlElement(name = "BookingDailyTourDayByDays")
    private BookingDailyTourDayByDays bookingDailyTourDayByDays;
    @XmlElement(name = "ImagePathBarCode")
    private String imagePathBarCode;
}
