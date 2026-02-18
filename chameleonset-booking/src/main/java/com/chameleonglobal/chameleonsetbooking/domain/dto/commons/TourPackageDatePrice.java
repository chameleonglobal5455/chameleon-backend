package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TourPackageDatePrice implements Serializable {
    @XmlAttribute(name = "Id")
    private String id;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "Modality")
    private ObjectSimpleCode modality;
    @XmlElement(name = "Category")
    private ObjectSimpleCode category;
    @XmlElement(name = "Room")
    private ObjectSimpleCode room;
    @XmlElement(name = "Availability")
    private ObjectSimpleCode availability;
    @XmlElement(name = "Price")
    private Price price;
    @XmlElement(name = "DepartureTimes")
    private DepartureTimes times;
    @XmlElement(name = "Rooms")
    private Rooms rooms;
    @XmlElement(name = "BookingPaymentRules")
    private BookingPaymentRules bookingPaymentRules;
}
