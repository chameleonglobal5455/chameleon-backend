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
public class Discount implements Serializable {
    @XmlElement(name = "AmountBeforeTax")
    protected BigDecimal amountBeforeTax;
    @XmlElement(name = "ChargeUnitCode")
    protected String chargeUnitCode;
    @XmlElement(name = "DiscountCode")
    protected String discountCode;
    @XmlElement(name = "DiscountPattern")
    protected String discountPattern;
    @XmlElement(name = "NightsDiscounted")
    protected Integer nightsDiscounted;
    @XmlElement(name = "NightsRequired")
    protected Integer nightsRequired;
    @XmlElement(name = "Percent")
    protected BigDecimal percent;
}
