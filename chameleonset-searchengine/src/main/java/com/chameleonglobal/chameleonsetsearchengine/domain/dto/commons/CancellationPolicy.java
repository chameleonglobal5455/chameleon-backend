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
public class CancellationPolicy implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "CancellationId")
    private Short cancellationId;
    @XmlElement(name = "WhenApplyDays")
    private Short whenApplyDays;
    @XmlElement(name = "WhenApplyType")
    private Short whenApplyType;
    @XmlElement(name = "PenaltyType")
    private Short penaltyType;
    @XmlElement(name = "PenaltyValue")
    private BigDecimal penaltyValue;
    @XmlElement(name = "Currency")
    private Currency currency;
    @XmlElement(name = "PenaltyValueNett")
    private BigDecimal penaltyValueNett;
    @XmlElement(name = "CurrencyNett")
    private Currency currencyNett;
    @XmlElement(name = "RatePenaltyValue")
    private BigDecimal ratePenaltyValue;
    @XmlElement(name = "FromDay")
    private Short fromDay;
    @XmlElement(name = "ToDay")
    private Short toDay;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "NonRefundable")
    private boolean nonRefundable;
    @XmlElement(name = "OnNoShow")
    private boolean onNoShow;
    @XmlElement(name = "RoomReferenceId")
    private String roomReferenceId;
}
