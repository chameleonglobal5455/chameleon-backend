package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingHotel {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "HotelId")
    private Integer hotelId;
    @XmlAttribute(name = "BookingRef")
    private String bookingRef;
    @XmlElement(name = "ClientId")
    private String clientId;
    @XmlElement(name = "ProviderId")
    private String providerId;
    @XmlElement(name = "ProviderName")
    private String providerName;
    @XmlElement(name = "ClientIdRebook")
    private String clientIdRebook;
    @XmlElement(name = "ProviderIdRebook")
    private String providerIdRebook;
    @XmlElement(name = "SubSupplier")
    private String subSupplier;
    @XmlElement(name = "HotelCode")
    private String hotelCode;
    @XmlElement(name = "HotelName")
    private String hotelName;
    @XmlElement(name = "CreationName")
    private Date creationName;
    @XmlElement(name = "MealPlan")
    private String mealPlan;
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "StatusResponseProvider")
    private String statusResponseProvider;
    @XmlElement(name = "ReserveStatusProvider")
    private String reserveStatusProvider;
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
    @XmlElement(name = "HotelCategory")
    private String hotelCategory;
    @XmlElement(name = "Destination")
    private String destination;
    @XmlElement(name = "ContractName")
    private String contractName;
    @XmlElement(name = "IncommingOffice")
    private String incommingOffice;
    @XmlElement(name = "CommentContract")
    private String commentContract;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "SPUI")
    private String spui;
    @XmlElement(name = "VatNumber")
    private String vatNumber;
    @XmlElement(name = "Supplier")
    private String supplier;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "TotalCancellationPolicy")
    private BigDecimal totalCancellationPolicy;
    @XmlElement(name = "Address")
    private Address address;
    @XmlElement(name = "BookingHotelCommissions")
    private BookingHotelCommissions bookingHotelCommissions;
    @XmlElement(name = "BookingHotelRooms")
    private BookingHotelRooms bookingHotelRooms;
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
    @XmlElement(name = "Rebooked")
    private boolean rebooked;
    @XmlElement(name = "Network")
    private String network;
    @XmlElement(name = "ImagePathBarCode")
    private String imagePathBarCode;
}
