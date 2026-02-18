package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.CancelBookingRS;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class CancelBookingResponse implements Serializable {
    @XmlElement(name = "CancelBookingRS")
    private CancelBookingRS cancelBookingRS;
}