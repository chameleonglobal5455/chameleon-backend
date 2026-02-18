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
public class OfferRule implements Serializable {
    @XmlElement(name = "DateRestriction")
    private DateRestrictions dateRestriction;
    @XmlElement(name = "LengthsOfStay")
    private LengthsOfStays lengthsOfStay;
    @XmlElement(name = "MaxAdvancedBookingOffset")
    protected Integer maxAdvancedBookingOffset;
    @XmlElement(name = "MinAdvancedBookingOffset")
    protected Integer minAdvancedBookingOffset;
}
