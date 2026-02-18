/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.*;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Transfer extends BasicService implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "TransferId")
    private Integer transferId;
    @XmlAttribute(name = "TransferType")
    private String transferType;
    @XmlElement(name = "LocationDeparture")
    private Location locationDeparture;
    @XmlElement(name = "LocationDestination")
    private Location locationDestination;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Working_Start_Hour")
    private short workingStartHour;
    @XmlElement(name = "Working_Start_Minute")
    private short workingStartMinute;
    @XmlElement(name = "Working_End_Hour")
    private short workingEndHour;
    @XmlElement(name = "Working_End_Minute")
    private short workingEndMinute;
    @XmlElement(name = "Category")
    private short category;
    @XmlElement(name = "CategoryDetail")
    private String categoryDetail;
    @XmlElement(name = "Duration")
    private short duration;
    @XmlElement(name = "TravelDetails")
    private TravelDetails travelDetails;
    @XmlElement(name = "JourneyType")
    private String journeyType;
    @XmlElement(name = "TransferSpecificContent")
    private String transferSpecificContent;
    @XmlElement(name = "TransferTermAndConditions")
    private TransferTermAndConditions transferTermAndConditions;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "Car")
    private Vehicle car;
    @XmlElement(name = "ClientID")
    private String clientID;
    @XmlElement(name = "TransferName")
    private String transferName;
    @XmlElement(name = "TransferDate")
    private Date transferDate;
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "StatusResponseProvider")
    private String statusResponseProvider;
    @XmlElement(name = "ReservestattusProvider")
    private String reservestattusProvider;
    @XmlElement(name = "ConfirmationNumber")
    private String confirmationNumber;
    @XmlElement(name = "PickUpHour")
    private String pickUpHour;
    @XmlElement(name = "PickUpMinute")
    private String pickUpMinute;
    @XmlElement(name = "OriginAirport")
    private String originairPort;
    @XmlElement(name = "FlightArrivalHour")
    private String flightArrivalHour;
    @XmlElement(name = "FlightArrivalMinute")
    private String flightArrivalMinute;
    @XmlElement(name = "FlightNumber")
    private String flightNumber;
    @XmlElement(name = "AirLine")
    private String airLine;
    @XmlElement(name = "DropOffDetails")
    private String dropOffDetails;
    @XmlAttribute(name = "ContractName")
    private String contractName;
    @XmlAttribute(name = "IncomingOffice")
    private String incomingOffice;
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
    @XmlElement(name = "EnabledOn")
    private String enableOn;
    @XmlElement(name = "DepositRules")
    private String depositRules;
    @XmlElement(name = "DepositValue")
    private BigDecimal depositValue;
}
