/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Extra implements Serializable {
    @XmlAttribute(name = "Id")
    private Integer id;
    @XmlAttribute(name = "Type")
    private String type;
    @XmlAttribute(name = "DailyTourCode")
    private Integer dailyTourCode;
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "Name")
    private String name;
    @XmlAttribute(name = "Description")
    private String description;
    @XmlElement(name = "PricePer")
    private String pricePer;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "AfterWorkingTime")
    private AfterWorking afterWorkingTime;
}
