package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsPAYPAL extends ParamDefault {
    @XmlElement(name = "ClientID")
    private ObjectSimpleCode clientId;
    @XmlElement(name = "Secret")
    private ObjectSimpleCode secret;
    @XmlElement(name = "URLSuccess")
    private ObjectSimpleCode urlSuccess;
    @XmlElement(name = "URLError")
    private ObjectSimpleCode urlError;
}
