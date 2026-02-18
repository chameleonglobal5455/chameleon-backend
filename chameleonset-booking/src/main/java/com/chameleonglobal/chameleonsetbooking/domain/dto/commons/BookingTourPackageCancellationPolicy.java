package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingTourPackageCancellationPolicy extends CancellationPolicy {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "TourPackageId")
    private Integer tourPackageId;
}
