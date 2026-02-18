package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class LengthsOfStays implements Serializable {
    @XmlElement(name = "ArrivalDateBased")
    protected Boolean arrivalDateBased;
    @XmlElement(name = "LengthsOfStay")
    protected ArrayList<LengthsOfStay> lengthsOfStay = new ArrayList<>();
}
