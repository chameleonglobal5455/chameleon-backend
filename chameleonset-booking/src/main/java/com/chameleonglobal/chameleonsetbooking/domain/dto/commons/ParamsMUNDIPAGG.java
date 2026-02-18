package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsMUNDIPAGG extends ParamDefault {
    @XmlElement(name = "SecretKey")
    protected ObjectSimpleCode secretKey;
    @XmlElement(name = "PublicKey")
    protected ObjectSimpleCode publicKey;
}
