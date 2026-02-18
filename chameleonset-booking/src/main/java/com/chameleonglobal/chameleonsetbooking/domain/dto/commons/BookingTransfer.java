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
public class BookingTransfer implements Serializable {
    @XmlAttribute(name = "BookingId")
    private long bookingId;
    @XmlAttribute(name = "TransferId")
    private int transferId;
    @XmlAttribute(name = "TransferCode")
    private String transfercode;
    @XmlAttribute(name = "BookingRef")
    private String bookingRef;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "ProviderId")
    private String providerid;
    @XmlElement(name = "TransferName")
    private String transferName;
    @XmlElement(name = "TransferDate")
    private Date transferDate;
    @XmlElement(name = "Paymenttype")
    private String paymentType;
    @XmlElement(name = "StatusResponseProvider")
    private String statusResponseProvider;
    @XmlElement(name = "ReserveStattusProvider")
    private String reserveStattusProvider;
    @XmlElement(name = "ConfirmationNumber")
    private String confirmationNumber;
    @XmlElement(name = "DtCancel")
    private Date dtCancel;
    @XmlElement(name = "Statuscancel")
    private String statusCancel;
    @XmlElement(name = "CancelNote")
    private String cancelNote;
    @XmlElement(name = "PickupHour")
    private String pickupHour;
    @XmlElement(name = "PickupMinute")
    private String pickupMinute;
    @XmlElement(name = "OriginAirport")
    private String originAirport;
    @XmlElement(name = "FlightArrivalHour")
    private String flightArrivalHour;
    @XmlElement(name = "FlightArrivalMinute")
    private String flightArrivalMinute;
    @XmlElement(name = "FlightNumber")
    private String flightNumber;
    @XmlElement(name = "Airline")
    private String Airline;
    @XmlElement(name = "DropOffDetails")
    private String dropOffDetails;
    @XmlElement(name = "JourneyType")
    private String journeyType;
    @XmlElement(name = "Transfertype")
    private String transferType;
    @XmlElement(name = "SPUI")
    private String spui;
    @XmlElement(name = "VatNumber")
    private String vatNumber;
    @XmlElement(name = "Supplier")
    private Supplier supplier;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "IncommingOffice")
    private String incommingOffice;
    @XmlElement(name = "CommentContract")
    private String commentContract;
    @XmlElement(name = "TravelAccountCancel")
    private TravelProfessionalAccess travelProfessionalAccess;
    @XmlElement(name = "BookingTransferPrices")
    private BookingTransferPrices bookingTransferPrices;
    @XmlElement(name = "BookingTransferCancellationPolicies")
    private BookingTransferCancellationPolicies bookingTransferCancellationPolicies;
    @XmlElement(name = "BookingTransferExtras")
    private BookingTransferExtras bookingTransferExtras;
    @XmlElement(name = "Guests")
    private Guests guest;
    @XmlElement(name = "Transfer")
    private Transfer transfer;
    @XmlElement(name = "Status")
    private String status;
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
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "Vouchersenddate")
    private Date vouchersenddate;
    @XmlElement(name = "VoucherTravelAccount")
    private TravelProfessionalAccess voucherTravelAccount;
    @XmlElement(name = "SpecialRequest")
    private String specialRequest;
    @XmlElement(name = "DestinyFlightHour")
    private String destinyflighthour;
    @XmlElement(name = "DestinyFlightMinute")
    private String destinyflightminute;
    @XmlElement(name = "DestinyAirport")
    private String destinyairport;
    @XmlElement(name = "DestinyFlightNumber")
    private String destinyflightnumber;
    @XmlElement(name = "DestinyAirline")
    private String destinyairline;
    @XmlElement(name = "LocationType")
    private String locationType;
    @XmlElement(name = "TransferPickUpTime")
    private String transferPickUpTime;
    @XmlElement(name = "TransferPickUpInformation")
    private String transferPickUpInformation;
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
    @XmlElement(name = "Qttadt")
    private Short qttadt;
    @XmlElement(name = "Chdages")
    private String chdages;
    @XmlElement(name = "Comment")
    private String comment;
    @XmlElement(name = "QttVehicle")
    private Short qttVehicle;
    @XmlElement(name = "LocationTypeDest")
    private String locationTypeDest;
    @XmlElement(name = "ServiceType")
    private String serviceType;
    @XmlElement(name = "FullPaxInform")
    private boolean fullPaxInform;
    @XmlElement(name = "RoundTrip")
    private String roundTrip;
    @XmlElement(name = "Network")
    private String network;
    @XmlElement(name = "SubSupplier")
    private String subSupplier;
    @XmlElement(name = "Confirmed")
    private String confirmed;
    @XmlElement(name = "Last_Dispatch_Update")
    private Date last_Dispatch_Update;
    @XmlElement(name = "Change_Status_By")
    private String change_Status_By;
    @XmlElement(name = "SupplierAgentAccount_DispacthUpdate")
    private SupplierAgentAccount supplierAgentAccount_DispacthUpdate;
    @XmlElement(name = "User_DispacthUpdate")
    private User user_DispacthUpdate;
    @XmlElement(name = "TransferResources")
    private TransferResources transferResources;
    @XmlElement(name = "ImagePathBarCode")
    private String imagePathBarCode;
}
