package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingHotelRoomPax {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "HotelId")
    private Integer hotelId;
    @XmlAttribute(name = "RoomId")
    private Short roomId;
    @XmlAttribute(name = "PaxId")
    private Short paxId;
    @XmlElement(name = "GivenName")
    private String givenName;
    @XmlElement(name = "SurName")
    private String surName;
    @XmlElement(name = "Age")
    private Short age;
    @XmlElement(name = "Title")
    private String title;
    @XmlElement(name = "PaxType")
    private String paxType;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "Phone")
    private String phone;
}
