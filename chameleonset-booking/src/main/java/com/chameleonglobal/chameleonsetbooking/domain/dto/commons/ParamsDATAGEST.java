package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsDATAGEST extends ParamDefault {
    @XmlElement(name = "User")
    private ObjectSimpleCode user;
    @XmlElement(name = "ChainCodes")
    private ObjectSimpleCode chainCodes;
    @XmlElement(name = "Target")
    private ObjectSimpleCode target;
}
