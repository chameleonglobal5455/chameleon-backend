package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispThirdPartyItem {
    @XmlAttribute(name = "ThirdPartyID")
    private Long thirdPartyID;
    @XmlAttribute(name = "Id")
    private Long id;
    @XmlElement(name = "ProductType")
    private CMSEnums.DispProductType productType;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Price")
    private DefaultPrice price;
    @XmlElement(name = "MinPassenger")
    private Short minPassenger;
    @XmlElement(name = "MaxPassenger")
    private Short maxPassenger;
    @XmlElement(name = "Luggage")
    private Short luggage;
    @XmlElement(name = "DriveIncluded")
    private boolean driveIncluded;
    @XmlElement(name = "MaxWaitingTime")
    private Short maxWaitingTime;
}
