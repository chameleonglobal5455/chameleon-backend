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
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Total implements Serializable {
    @XmlElement(name = "AmountAfterTax")
    protected BigDecimal amountAfterTax;
    @XmlElement(name = "AmountBeforeTax")
    protected BigDecimal amountBeforeTax;
    @XmlElement(name = "AmountIncludingMarkup")
    protected Boolean amountIncludingMarkup;
    @XmlElement(name = "AmountIsPackage")
    protected Boolean amountIsPackage;
    @XmlElement(name = "ChargeType")
    protected String chargeType;
    @XmlElement(name = "CurrencyCode")
    protected String currencyCode;
    @XmlElement(name = "TPA_Extensions")
    protected TPAExtensions tpaExtensions;
}
