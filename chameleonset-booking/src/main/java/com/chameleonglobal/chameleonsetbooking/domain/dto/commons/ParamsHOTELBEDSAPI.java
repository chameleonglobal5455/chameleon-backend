/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsHOTELBEDSAPI extends ParamDefault {

    @XmlElement(name = "Key")
    private ObjectSimpleCode key;
    @XmlElement(name = "Secret")
    private ObjectSimpleCode secret;
    @XmlElement(name = "URLENDPOINTBOOKINGS")
    private ObjectSimpleCode urlendpointBookings;
    @XmlElement(name = "URLENDPOINTCHECKRATES")
    private ObjectSimpleCode urlendpointCheckRates;
    @XmlElement(name = "URLENDPOINTHOTELS")
    private ObjectSimpleCode urlendpointHotels;
    @XmlElement(name = "URLENDPOINTSTATUS")
    private ObjectSimpleCode urlendpointStatus;
    @XmlElement(name = "URLENDPOINTCANCEL")
    private ObjectSimpleCode urlendpointCancel;
    @XmlElement(name = "KEYACTIVITIES")
    private ObjectSimpleCode keyActivities;
    @XmlElement(name = "SECRETACTIVITIES")
    private ObjectSimpleCode secretActivities;
    @XmlElement(name = "URLENDPOINTACTAVAIL")
    private ObjectSimpleCode urlEndpointactavail;
    @XmlElement(name = "URLENDPOINTACTDETAILS")
    private ObjectSimpleCode urlEndpointactdetails;
    @XmlElement(name = "URLENDPOINTACTBOOKINGS")
    private ObjectSimpleCode urlEndpointactbookings;
    @XmlElement(name = "PLATFORM")
    private ObjectSimpleCode platform;
    @XmlElement(name = "URLENDPOINTRETRIEVE")
    private ObjectSimpleCode urlEndpointretrieve;
    @XmlElement(name = "RETURNPACKAGING")
    private ObjectSimpleCode returnPackaging;
    @XmlElement(name = "KEYTRANSFER")
    private ObjectSimpleCode keyTransfer;
    @XmlElement(name = "SECRETTRANSFER")
    private ObjectSimpleCode secretTransfer;
    @XmlElement(name = "URLENDPOINTTRANSFERAVAIL")
    private ObjectSimpleCode urlendpointTransferAvail;
    @XmlElement(name = "URLENDPOINTTRANSFERBOOKING")
    private ObjectSimpleCode urlendpointTransferBooking;
    @XmlElement(name = "URLENDPOINTTRANSFERCANCEL")
    private ObjectSimpleCode urlendpointTransferCancel;
}
