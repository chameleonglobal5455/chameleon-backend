package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsVIATOR extends ParamDefault {
    @XmlElement(name = "username")
    private ObjectSimpleCode username;
    @XmlElement(name = "apiKey")
    private ObjectSimpleCode apiKey;
    @XmlElement(name = "resellerId")
    private ObjectSimpleCode resellerId;
    @XmlElement(name = "supplierId")
    private ObjectSimpleCode supplierId;
}
