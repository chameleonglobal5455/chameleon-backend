package com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class HotelCancellationPolicyResponse implements Serializable {
    @XmlElement(name = "CancellationPolicyRS")
    private CancellationPolicyRS cancellationPolicyRS;
}
