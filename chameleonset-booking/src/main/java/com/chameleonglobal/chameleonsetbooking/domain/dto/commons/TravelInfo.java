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
public class TravelInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "TerminalType")
    private String terminalType;
    @XmlElement(name = "CityCode")
    private String cityCode;
    @XmlElement(name = "DateTime")
    private Date dateTime;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "TravelNumber")
    private String travelNumber;
    @XmlElement(name = "ShipName")
    private String shipName;
    @XmlElement(name = "Comment")
    private String comment;
}
