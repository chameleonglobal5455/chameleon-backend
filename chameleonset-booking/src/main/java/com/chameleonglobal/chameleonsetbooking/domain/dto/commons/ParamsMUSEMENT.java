package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsMUSEMENT extends ParamDefault {
    @XmlElement(name = "ClientId")
    private ObjectSimpleCode clientId;
    @XmlElement(name = "ClientSecret")
    private ObjectSimpleCode clientSecret;
    @XmlElement(name = "Version")
    private ObjectSimpleCode version;
    @XmlElement(name = "Application")
    private ObjectSimpleCode application;
}
