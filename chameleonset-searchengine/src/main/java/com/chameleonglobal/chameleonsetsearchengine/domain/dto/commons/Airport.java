/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Airport implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Code")
    private Integer code;
    @XmlElement(name = "CountryName")
    private String countryName;
    @XmlElement(name = "CityName")
    private String cityName;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "IATACode")
    private String iataCode;
    @XmlElement(name = "DestinationComplete")
    private String destinationComplete;
}
