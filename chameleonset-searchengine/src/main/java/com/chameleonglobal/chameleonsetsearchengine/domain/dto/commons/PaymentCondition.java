/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class PaymentCondition implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "PaymentConditionId")
    private short paymentConditionId;
    @XmlElement(name = "WhenApplyDays")
    private Short whenApplyDays;
    @XmlElement(name = "WhenApplyType")
    private Short whenApplyType;
    @XmlElement(name = "WhenPenaltyType")
    private Short whenPenaltyType;
    @XmlElement(name = "WhenPenaltyValue")
    private BigDecimal whenPenaltyValue;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "Description")
    private String description;
}
