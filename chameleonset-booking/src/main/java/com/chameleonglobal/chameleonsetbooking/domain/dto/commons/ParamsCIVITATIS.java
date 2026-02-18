package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsCIVITATIS extends ParamDefault {
    @XmlElement(name = "UserName")
    private ObjectSimpleCode username;
    @XmlElement(name = "Wallet")
    private ObjectSimpleCode wallet;
}
