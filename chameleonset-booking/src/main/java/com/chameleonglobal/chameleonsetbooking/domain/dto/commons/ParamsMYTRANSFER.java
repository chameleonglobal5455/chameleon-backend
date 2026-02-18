package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsMYTRANSFER extends ParamDefault {
    @XmlElement(name = "Api_Key_MyTransfer")
    private ObjectSimpleCode api_Key_MyTransfer;
    @XmlElement(name = "Endpoint_Mytransfer")
    private ObjectSimpleCode endpoint_Mytransfer;
}
