package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelBookingRS extends BasicRS {

   @XmlElement(name = "BookingID")
   private Long bookingId;

   @XmlElement(name = "CancellationStatus")
   private String cancellationStatus;

   @XmlElement(name = "CancellationNote")
   private String cancellationNote;

   @XmlElement(name = "RequestXMLToCancel")
   private String requestXMLToCancel;

   @XmlElement(name = "ResponseXMLToCancel")
   private String responseXMLToCancel;

}
