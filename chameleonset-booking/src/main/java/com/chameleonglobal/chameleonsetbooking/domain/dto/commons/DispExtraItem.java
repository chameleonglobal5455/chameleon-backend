package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispExtraItem implements Serializable {

    @XmlAttribute(name = "ExtraId")
    private Long extraId;
    @XmlAttribute(name = "Id")
    private Long id;
    @XmlAttribute(name = "Service")
    private String service;
    @XmlElement(name = "Price")
    private DefaultPrice price;
}
