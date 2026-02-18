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
public class City implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Code")
    private Integer code;
    @XmlAttribute(name = "CodeMap")
    private String codeMap;
    @XmlElement(name = "Country")
    private Country country;
    @XmlElement(name = "Region")
    private Region region;
    @XmlElement(name = "Zones")
    private ZoneList zones;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Latitude")
    private String latitude;
    @XmlElement(name = "Longitude")
    private String longitude;
    @XmlElement(name = "CompleteName")
    private String completeName;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "MoreInfoSource")
    private String moreInfoSource;
    @XmlElement(name = "MoreInfoPathURL")
    private String moreInfoPathURL;
    @XmlElement(name = "Thumbimageurl")
    private String thumbImageURL;
    @XmlElement(name = "CityImages")
    private CityImages cityImages;
}
