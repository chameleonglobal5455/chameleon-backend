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
public class TaxPolicy implements Serializable {
    @XmlElement(name = "CurrencyCode")
    protected String currencyCode;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ID")
    protected Integer id;
    @XmlElement(name = "IsPerNight")
    protected Boolean isPerNight;
    @XmlElement(name = "IsPerPerson")
    protected Boolean isPerPerson;
    @XmlElement(name = "IsPerRoom")
    protected Boolean isPerRoom;
    @XmlElement(name = "IsPerStay")
    protected Boolean isPerStay;
    @XmlElement(name = "IsValuePercentage")
    protected Boolean isValuePercentage;
    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "Value")
    protected BigDecimal value;
}
