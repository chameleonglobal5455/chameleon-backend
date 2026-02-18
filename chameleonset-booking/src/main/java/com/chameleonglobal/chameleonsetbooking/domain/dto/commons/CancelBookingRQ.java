package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by user on 09.10.2015.
 */
@Getter
@Setter
public class CancelBookingRQ extends BasicRQ {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;

    @XmlElement(name = "Hotels")
    private Hotels hotels;

    @XmlElement(name = "DailyTours")
    private DailyTours dailyTours;

    @XmlElement(name = "Transfers")
    private Transfers transfers;

    @XmlElement(name = "TourPackages")
    private TourPackages tourPackages;

    @XmlElement(name = "CompanyNameMain")
    private String companyNameMain;

    @XmlElement(name = "CompanyIdMain")
    private String companyIdMain;

}
