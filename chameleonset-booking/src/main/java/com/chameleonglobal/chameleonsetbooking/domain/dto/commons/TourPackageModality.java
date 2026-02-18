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
public class TourPackageModality implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "ModalityId")
    private Short modalityId;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Name_FR")
    private String nameFr;
    @XmlElement(name = "Name_IT")
    private String nameIt;
    @XmlElement(name = "Name_PT")
    private String namePt;
    @XmlElement(name = "NameEs")
    private String nameEs;
    @XmlElement(name = "TourPackageModalityLangs")
    private TourPackageModalityLangs tourPackageModalityLangs;
    @XmlElement(name = "TourPackageModalityDepartureTimes")
    private TourPackageModalityDepartureTimes tourPackageModalityDepartureTimes;
    @XmlElement(name = "Category")
    private String category;
}
