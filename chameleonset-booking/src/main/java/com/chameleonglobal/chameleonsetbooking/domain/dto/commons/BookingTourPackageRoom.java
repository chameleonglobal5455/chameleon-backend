package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingTourPackageRoom {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TourPackageId")
    private Integer tourPackageId;
    @XmlAttribute(name = "RoomId")
    private Short roomId;
    @XmlElement(name = "RoomProviderId")
    private String roomProviderId;
    @XmlElement(name = "TotalADT")
    private Short totalADT;
    @XmlElement(name = "AgeChd1")
    private Short ageCHD1;
    @XmlElement(name = "AgeChd2")
    private Short ageCHD2;
    @XmlElement(name = "RoomCode")
    private String roomCode;
    @XmlElement(name = "RoomDescription")
    private String roomDescription;
    @XmlElement(name = "TotalPrice")
    private BigDecimal totalPrice;
    @XmlElement(name = "TotalSalePrice")
    private BigDecimal totalSalePrice;
    @XmlElement(name = "RoomToken")
    private String roomToken;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "BoardCode")
    private String boardCode;
    @XmlElement(name = "BoardDescription")
    private String boardDescription;
    @XmlElement(name = "RoomCharacteristics")
    private String roomCharacteristics;
    @XmlElement(name = "BookingTourPackageCancellationPolicies")
    private BookingTourPackageCancellationPolicies bookingTourPackageCancellationPolicies;
    @XmlElement(name = "BookingTourPackagePaymentConditions")
    private BookingTourPackagePaymentConditions bookingTourPackagePaymentConditions;
    @XmlElement(name = "Guests")
    private Guests guest;
    @XmlElement(name = "BookingTourPackagePrices")
    private BookingTourPackagePrices bookingTourPackagePrices;
    @XmlElement(name = "ExtraNightsBefore")
    private Short extraNightsBefore;
    @XmlElement(name = "ExtraNightsAfter")
    private Short extraNightsAfter;
}
