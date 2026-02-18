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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RatePlanType implements Serializable {
    @XmlElement(name = "CurrencyCode")
    private String currencyCode;
    @XmlElement(name = "RatePlanID")
    private Long ratePlanID;
    @XmlElement(name = "RatePlanName")
    private String ratePlanName;
    @XmlElement(name = "RatePlanTypeCode")
    private Integer ratePlanTypeCode;
    @XmlElement(name = "SortOrder")
    private Integer sortOrder;
    @XmlElement(name = "AdditionalDetailsType")
    private AdditionalDetailsType additionalDetailsType;
    @XmlElement(name = "CancelPenalties")
    private CancelPenalties cancelPenalties;
    @XmlElement(name = "Commission")
    private Commission commission;
    @XmlElement(name = "Guarantees")
    private Guarantees guarantees;
    @XmlElement(name = "MealsIncluded")
    private MealsIncluded mealsIncluded;
    @XmlElement(name = "OffersRate")
    private OffersRate offersRate;
    @XmlElement(name = "PaymentPolicies")
    private PaymentPolicies paymentPolicies;
    @XmlElement(name = "RatePlanDescription")
    private RatePlanDescription ratePlanDescription;
    @XmlElement(name = "TaxPolicies")
    private TaxPolicies taxPolicies;
    @XmlElement(name = "RatePlanInclusions")
    private RatePlanInclusions ratePlanInclusions;
}
