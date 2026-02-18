package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsTRAVELEXCHANGE extends ParamDefault {
    @XmlElement(name = "AUTH_URL")
    private ObjectSimpleCode authURL;
    @XmlElement(name = "CALLBACK_URL")
    private ObjectSimpleCode CALLBACK_URL;
    @XmlElement(name = "ACCESS_TOKEN_URL")
    private ObjectSimpleCode accessTokenURL;
    @XmlElement(name = "CLIENT_ID")
    private ObjectSimpleCode clienteID;
    @XmlElement(name = "CLIENT_SECRET")
    private ObjectSimpleCode clienteSecret;
    @XmlElement(name = "ENDPOINT_AVAILTPACKAGE")
    private ObjectSimpleCode endpointAvailTPackage;
    @XmlElement(name = "ENDPOINT_BOOKING")
    private ObjectSimpleCode endpointBooking;
    @XmlElement(name = "ENDPOINT_CANCEL")
    private ObjectSimpleCode endpointCancel;
}
