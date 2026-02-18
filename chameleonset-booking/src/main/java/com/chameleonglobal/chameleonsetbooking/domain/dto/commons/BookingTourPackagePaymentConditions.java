package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingTourPackagePaymentConditions implements Serializable {
    @XmlElement(name = "BookingTourPackagePaymentCondition")
    private List<BookingTourPackagePaymentCondition> bookingTourPackagePaymentConditions = new ArrayList<>();
}
