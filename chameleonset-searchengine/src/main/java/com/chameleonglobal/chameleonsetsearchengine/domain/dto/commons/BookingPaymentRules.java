package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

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
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingPaymentRules implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "BookingPaymentRule")
    private List<BookingPaymentRule> bookingPaymentRules = new ArrayList<>();
}
