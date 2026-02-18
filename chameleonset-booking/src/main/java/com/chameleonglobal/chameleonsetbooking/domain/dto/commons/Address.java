/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Address implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "City")
    private City city;
    @XmlElement(name = "Address")
    private String address;
    @XmlElement(name = "PostalCode")
    private String postalCode;
    @XmlElement(name = "Latitude")
    private String latitude;
    @XmlElement(name = "Longitude")
    private String longitude;
    @XmlElement(name = "Phone")
    private String phone;
    @XmlElement(name = "Fax")
    private String fax;
}
