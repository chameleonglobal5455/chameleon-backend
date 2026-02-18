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
public class ParamsGRAYLINE extends ParamDefault {
    @XmlElement(name = "EndpointTest")
    private ObjectSimpleCode endpointTest;
    @XmlElement(name = "ResourceAirport")
    private ObjectSimpleCode resourceAirport;
    @XmlElement(name = "ResourceCartCheckout")
    private ObjectSimpleCode resourceCartCheckout;
    @XmlElement(name = "ResourceHotelsZone")
    private ObjectSimpleCode resourceHotelsZone;
    @XmlElement(name = "ResourceInsertCart")
    private ObjectSimpleCode resourceInsertCart;
    @XmlElement(name = "Resource")
    private ObjectSimpleCode resource;
    @XmlElement(name = "ResourceRetrieve")
    private ObjectSimpleCode resourceRetrieve;
    @XmlElement(name = "ResourceCancelBooking")
    private ObjectSimpleCode resourceCancelBooking;
    @XmlElement(name = "ResourceSearchPackage")
    private ObjectSimpleCode resourceSearchPackage;
    @XmlElement(name = "User")
    private ObjectSimpleCode user;
}
