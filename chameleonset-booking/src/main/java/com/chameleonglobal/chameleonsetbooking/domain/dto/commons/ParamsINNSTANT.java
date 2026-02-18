package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsINNSTANT extends ParamDefault {
    @XmlElement(name = "Endpoint_Search")
    private ObjectSimpleCode endpoint_Search;
    @XmlElement(name = "Endpoint_Booking")
    private ObjectSimpleCode endpoint_Booking;
    @XmlElement(name = "Static_Data_Key")
    private ObjectSimpleCode static_Data_Key;
    @XmlElement(name = "Aether_Application_Key")
    private ObjectSimpleCode aether_Application_Key;
    @XmlElement(name = "Aether_Access_Token")
    private ObjectSimpleCode aether_Access_Token;
    @XmlElement(name = "Endpoint_Staticdata")
    private ObjectSimpleCode endpoint_Staticdata;
    @XmlElement(name = "Endpoint_Prebook")
    private ObjectSimpleCode endpoint_Prebook;
    @XmlElement(name = "Endpoint_Cancel")
    private ObjectSimpleCode endpoint_Cancel;
    @XmlElement(name = "Endpoint_Results")
    private ObjectSimpleCode endpoint_Results;
}
