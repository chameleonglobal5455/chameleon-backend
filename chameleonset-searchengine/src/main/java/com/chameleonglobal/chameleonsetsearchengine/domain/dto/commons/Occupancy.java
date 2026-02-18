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
public class Occupancy implements Serializable {
    @XmlElement(name = "AgeQualifyingCode")
    protected String ageQualifyingCode;
    @XmlElement(name = "MaxAge")
    protected Integer maxAge;
    @XmlElement(name = "MaxOccupancy")
    protected Integer maxOccupancy;
    @XmlElement(name = "MinAge")
    protected Integer minAge;
    @XmlElement(name = "MinOccupancy")
    protected Integer minOccupancy;
}
