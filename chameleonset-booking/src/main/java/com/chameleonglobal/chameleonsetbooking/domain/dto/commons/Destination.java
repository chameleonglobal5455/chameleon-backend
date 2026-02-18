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
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Destination implements Serializable {
    @XmlAttribute(name = "ArrivalCity")
    private String arrivalCity;
    @XmlElement(name = "CheckIn")
    private Date checkIn;
    @XmlElement(name = "CheckOut")
    private Date checkOut;
    @XmlElement(name = "CountryCode")
    private String countryCode;
    @XmlElement(name = "CountryName")
    private String countryName;
    @XmlElement(name = "RegionCode")
    private String regionCode;
    @XmlElement(name = "RegionName")
    private String regionName;
    @XmlElement(name = "CityCode")
    private String cityCode;
    @XmlElement(name = "CityName")
    private String cityName;
    @XmlElement(name = "DestinationComplete")
    private String destinationComplete;
    @XmlElement(name = "Latitude")
    private String latitude;
    @XmlElement(name = "Longitude")
    private String longitude;
    @XmlElement(name = "ThumbImageURL")
    private String thumbImageURL;
}
