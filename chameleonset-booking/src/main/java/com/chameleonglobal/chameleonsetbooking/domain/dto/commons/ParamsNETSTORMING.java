package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsNETSTORMING extends ParamDefault {
    @XmlElement(name = "UserId")
    private ObjectSimpleCode userId;
    @XmlElement(name = "Company")
    private ObjectSimpleCode company;
    @XmlElement(name = "Version")
    private ObjectSimpleCode version;
}
