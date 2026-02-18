package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsREZDY extends ParamDefault {
    @XmlElement(name = "Api_Key")
    private ObjectSimpleCode api_Key;
    @XmlElement(name = "Endpoint_Bookings")
    private ObjectSimpleCode endpoint_Bookings;
    @XmlElement(name = "ENDPOINT_PRODUCTS")
    private ObjectSimpleCode endpoint_Products;
}
