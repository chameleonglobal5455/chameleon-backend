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
public class RateItem implements Serializable {
    @XmlElement(name = "Duration")
    protected Integer duration;
    @XmlElement(name = "EffectiveDate")
    protected XMLGregorianCalendar effectiveDate;
    @XmlElement(name = "MaxAge")
    protected Integer maxAge;
    @XmlElement(name = "MaxGuestApplicable")
    protected Integer maxGuestApplicable;
    @XmlElement(name = "MaxLOS")
    protected Integer maxLOS;
    @XmlElement(name = "MinAdvancedBookingOffset")
    protected Integer minAdvancedBookingOffset;
    @XmlElement(name = "MinAge")
    protected Integer minAge;
    @XmlElement(name = "MinGuestApplicable")
    protected Integer minGuestApplicable;
    @XmlElement(name = "MinLOS")
    protected Integer minLOS;
    @XmlElement(name = "NumberOfUnits")
    protected Integer numberOfUnits;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "StayThrough")
    protected Integer stayThrough;
    @XmlElement(name = "Total")
    protected Total total;
}
