/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "Vehicle")
    private VehicleInfo vehicleInfo;
    @XmlElement(name = "TransferSpecification")
    private TransferSpecification transferSpecification;
    @XmlElement(name = "TransferImages")
    private TransferImages transferImages;
    @XmlElement(name = "Type")
    private ObjectSimpleCode type;
    @XmlElement(name = "VehicleType")
    private ObjectSimpleCode vehicleType;
    @XmlElement(name = "TransferSpecificContent")
    private ObjectSimpleCode transferSpecificContent;
    @XmlElement(name = "LocationPickup")
    private Location locationPickup;
    @XmlElement(name = "LocationDestination")
    private Location locationDestination;
    @XmlElement(name = "ArrivalInfo")
    private Location arrivalInfo;
    @XmlElement(name = "DepartureTravelInfo")
    private Location departureTravelInfo;
    @XmlElement(name = "EstimatedTransferDuration")
    private Integer estimatedTransferDuration;
    @XmlElement(name = "TransferConditions")
    protected TransferConditions transferConditions;
    @XmlElement(name = "TransferGeneralInfos")
    private TransferGeneralInfos transferGeneralInfos;
}
 