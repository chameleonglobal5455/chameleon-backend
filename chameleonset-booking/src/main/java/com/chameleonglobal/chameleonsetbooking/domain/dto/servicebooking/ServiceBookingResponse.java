package com.chameleonglobal.chameleonsetbooking.domain.dto.servicebooking;

import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.BookingRS;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class ServiceBookingResponse implements Serializable {
    @XmlElement(name = "BookingRS")
    private BookingRS bookingRS;
}
