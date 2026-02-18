package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TourPackageModalityDepartureTime implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private long tourPackageId;
    @XmlAttribute(name = "ModalityId")
    private short modalityId;
    @XmlAttribute(name = "TimeId")
    private short timeId;
    @XmlAttribute(name = "Hour")
    private short hour;
    @XmlAttribute(name = "Minute")
    private short minute;
}
