package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsBLING extends ParamDefault {
    @XmlElement(name = "Api_key")
    protected ObjectSimpleCode api_key;
    @XmlElement(name = "UrlEndpointContaPagar")
    private ObjectSimpleCode URLENDPOINTCONTAPAGAR;
    @XmlElement(name = "UrlEndpointContaReceber")
    private ObjectSimpleCode URLENDPOINTCONTARECEBER;
}
