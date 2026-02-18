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

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsHOTELDO implements Serializable {

    @XmlElement(name = "afilliateId")
    private ObjectSimpleCode afilliateId;
    @XmlElement(name = "timeOut")
    private ObjectSimpleCode timeOut;
    @XmlElement(name = "urlEndpoint")
    private ObjectSimpleCode urlEndpoint;
    @XmlElement(name = "currency")
    private ObjectSimpleCode currency;
    @XmlElement(name = "Agencycreditpayment_Type")
    private ObjectSimpleCode agencycreditpaymentType;
}
