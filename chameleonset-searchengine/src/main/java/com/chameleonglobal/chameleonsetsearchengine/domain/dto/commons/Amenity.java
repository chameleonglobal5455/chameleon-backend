/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Amenity implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "AmenityLevel")
    private String amenityLevel;
    @XmlElement(name = "AmenityCode")
    private String amenityCode;
    @XmlElement(name = "AmenityCategory")
    private String amenityCategory;
    @XmlElement(name = "AmenityDescription")
    private String amenityDescription;
    @XmlElement(name = "AmenityType")
    private String amenityType;
    @XmlElement(name = "AmenityOptions")
    private AmenityOptions amenityOptions;
    @XmlElement(name = "AmenityContext")
    private Constants.QUESTIONTYPE amenityContext;
    @XmlElement(name = "AmenityDate")
    protected Date amenityDate;
}