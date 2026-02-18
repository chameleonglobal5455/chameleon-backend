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
public class GeoLocationFilter implements Serializable {

    @XmlElement(name = "Latitude")
    private Double latitude ;
    @XmlElement(name = "Longitude")
    private Double longitude;
    @XmlElement(name = "Radius")
    private Integer radius;
}
