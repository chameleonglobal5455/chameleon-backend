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
public class BookingHotelRoom {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "HotelId")
    private Integer hotelId;
    @XmlAttribute(name = "RoomId")
    private Short roomId;
    @XmlElement(name = "RoomProviderId")
    private String roomProviderId;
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
    @XmlElement(name = "BookingHotelRoomPaxs")
    private BookingHotelRoomPaxs bookingHotelRoomPaxs;
    @XmlElement(name = "BookingHotelRoomPrices")
    private BookingHotelRoomPrices bookingHotelRoomPrices;
    @XmlElement(name = "BookingHotelCancelPolicies")
    private BookingHotelCancelPolicies bookingHotelCancelPolicies;
    @XmlElement(name = "BookingHotelRoomTaxAndFees")
    private BookingHotelRoomTaxAndFees bookingHotelRoomTaxAndFees;
}
