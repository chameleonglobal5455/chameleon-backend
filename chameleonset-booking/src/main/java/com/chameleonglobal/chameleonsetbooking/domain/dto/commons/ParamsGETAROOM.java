package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsGETAROOM extends ParamDefault {
    @XmlElement(name = "apikey")
    private ObjectSimpleCode apikey;
    @XmlElement(name = "authtoken")
    private ObjectSimpleCode authtoken;
    @XmlElement(name = "token")
    private ObjectSimpleCode token;
}
