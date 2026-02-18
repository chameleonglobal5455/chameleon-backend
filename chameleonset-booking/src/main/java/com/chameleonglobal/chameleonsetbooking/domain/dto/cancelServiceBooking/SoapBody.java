package com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking;

import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.CancelBookingResponse;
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
    @XmlElement(name = "CancelBookingResponse", namespace = "http://webservice.chameleonws.com/")
    private CancelBookingResponse cancelBookingResponse;
}