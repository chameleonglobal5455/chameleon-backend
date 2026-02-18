package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsBRAINTREE extends ParamDefault {
    @XmlElement(name = "Environment")
    protected ObjectSimpleCode environment;
    @XmlElement(name = "MerchantId")
    protected ObjectSimpleCode merchant_id;
    @XmlElement(name = "PublicKey")
    protected ObjectSimpleCode public_key;
    @XmlElement(name = "PrivateKey")
    protected ObjectSimpleCode private_key;
}
