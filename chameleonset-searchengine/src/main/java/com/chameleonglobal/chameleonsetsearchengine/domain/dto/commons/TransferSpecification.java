/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferSpecification implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "ServiceType")
    private ObjectSimpleCode serviceType;
    @XmlElement(name = "ProductType")
    private ObjectSimpleCode productType;
    @XmlElement(name = "VehicleType")
    private ObjectSimpleCode vehicleType;
    @XmlElement(name = "QtdeVehicle")
    private ObjectSimpleCode qtdeVehicle;
}
