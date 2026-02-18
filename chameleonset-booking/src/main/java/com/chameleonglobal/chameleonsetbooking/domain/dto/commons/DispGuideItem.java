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
public class DispGuideItem {
    @XmlAttribute(name = "GuideId")
    private Long guideId;
    @XmlAttribute(name = "Id")
    private Long id;
    @XmlAttribute(name = "Service")
    private String service;
    @XmlElement(name = "Language")
    private Language language;
    @XmlElement(name = "Price")
    private DefaultPrice price;
}
