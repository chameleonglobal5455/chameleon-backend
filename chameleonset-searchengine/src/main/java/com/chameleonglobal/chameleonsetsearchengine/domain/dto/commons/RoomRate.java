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

import javax.xml.datatype.XMLGregorianCalendar;
import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RoomRate implements Serializable {
    @XmlElement(name = "Availability")
    protected Availability availability;
    @XmlElement(name = "EffectiveDate")
    protected XMLGregorianCalendar effectiveDate;
    @XmlElement(name = "ExpireDate")
    protected XMLGregorianCalendar expireDate;
    @XmlElement(name = "GroupCode")
    protected String groupCode;
    @XmlElement(name = "PromotionCode")
    protected String promotionCode;
    @XmlElement(name = "RatePlanID")
    protected Long ratePlanID;
    @XmlElement(name = "RatesType")
    protected RatesType ratesType;
    @XmlElement(name = "RoomID")
    protected Long roomID;
    @XmlElement(name = "RoomStayCandidateRPH")
    protected Integer roomStayCandidateRPH;
    @XmlElement(name = "ServiceRPHs")
    protected ServiceRPHs serviceRPHs;
    @XmlElement(name = "Total")
    protected Total total;
    @XmlElement(name = "TPA_Extensions")
    protected TPAExtensions tpaExtensions;
}
