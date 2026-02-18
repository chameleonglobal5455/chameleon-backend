package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingHotelRoomTaxAndFees implements Serializable {
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "Total")
    private BigDecimal total;
    @XmlAttribute(name = "TotalPaidAtProperty")
    private BigDecimal totalPaidAtProperty;
    @XmlElement(name = "BookingHotelRoomTaxAndFee")
    private List<BookingHotelRoomTaxAndFee> bookingHotelRoomTaxAndFees = new ArrayList<>();
}
