package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsCARNECT extends ParamDefault {
    @XmlElement(name = "ISOCountry")
    private ObjectSimpleCode isoCountry;
    @XmlElement(name = "Username")
    private ObjectSimpleCode userName;
}
