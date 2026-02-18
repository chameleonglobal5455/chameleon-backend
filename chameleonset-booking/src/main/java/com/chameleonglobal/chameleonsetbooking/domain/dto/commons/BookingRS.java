package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingRS extends BasicRS {
  @XmlElement(name = "Bookings")
  private Bookings bookings;
  @XmlElement(name = "BookingsSumaries")
  private BookingSumaries bookingSumaries;
  @XmlElement(name = "BookingsDispatchControl")
  private BookingsDispatchControl bookingsDispatchControl;
}
