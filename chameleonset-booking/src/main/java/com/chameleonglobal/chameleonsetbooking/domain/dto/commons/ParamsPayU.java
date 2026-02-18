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
public class ParamsPayU extends ParamDefault {
    @XmlElement(name = "MerchantId")
    private ObjectSimpleCode merchantId;
    @XmlElement(name = "AccountIds")
    private ObjectSimpleCode accountIds;
    @XmlElement(name = "ApiKey")
    private ObjectSimpleCode apiKey;
    @XmlElement(name = "ApiLogin")
    private ObjectSimpleCode apiLogin;
    @XmlElement(name = "Language")
    private ObjectSimpleCode language;
    @XmlElement(name = "IsTest")
    private ObjectSimpleCode isTest;
    @XmlElement(name = "EndpointPayment")
    private ObjectSimpleCode endpointPayment;
    @XmlElement(name = "EndpointReport")
    private ObjectSimpleCode endpointReport;
    @XmlElement(name = "Currency")
    private ObjectSimpleCode currency;
}
