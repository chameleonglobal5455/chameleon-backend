package com.chameleonglobal.chameleonsetbooking.domain.dto.servicebookingcancel;

import com.chameleonglobal.chameleonsetbooking.domain.dto.servicebooking.ServiceBookingResponse;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class SoapBody implements Serializable {
    @XmlElement(name = "ServiceBookingResponse", namespace = "http://webservice.chameleonws.com/")
    private ServiceBookingResponse serviceBookingResponse;
}