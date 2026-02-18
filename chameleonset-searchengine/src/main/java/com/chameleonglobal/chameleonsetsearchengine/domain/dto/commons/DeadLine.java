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
public class DeadLine implements Serializable {
    @XmlElement(name = "AbsoluteDeadline")
    protected XMLGregorianCalendar absoluteDeadline;
    @XmlElement(name = "OffsetDropTime")
    protected String offsetDropTime;
    @XmlElement(name = "OffsetUnitMultiplier")
    protected Integer offsetUnitMultiplier;
    @XmlElement(name = "TimeUnitType")
    protected String timeUnitType;
}
