package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TravelDetails implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DepartureInfo")
    private TravelInfo departureInfo;
    @XmlElement(name = "ArrivalInfo")
    private TravelInfo arrivalInfo;
}
