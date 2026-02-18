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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class AccommodationCategory implements Serializable {
    @XmlAttribute(name = "Code")
    private Short code;
    @XmlElement(name = "AccomodationType")
    private AccommodationType accomodationType;
    @XmlElement(name = "ServiceQuality")
    private int serviceQuality;
    @XmlElement(name = "UseTourCategories")
    private String useTourCategories;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "EnableEdit")
    private String enableEdit;
    @XmlElement(name = "ImagePath")
    private String imagePath;
}
