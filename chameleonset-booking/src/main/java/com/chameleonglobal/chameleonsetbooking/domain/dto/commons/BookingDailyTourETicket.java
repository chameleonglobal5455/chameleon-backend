package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.HexBinaryAdapter;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BookingDailyTourETicket implements Serializable {
    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "DailyTourId")
    private Integer dailyTourId;
    @XmlAttribute(name = "ETicketId")
    private Integer eTicketId;
    @XmlElement(name = "ETicket", type = String.class)
    @XmlJavaTypeAdapter(HexBinaryAdapter.class)
    @XmlSchemaType(name = "hexBinary")
    protected byte[] eTicket;
    @XmlElement(name = "ETicketFileName")
    private String eTicketFileName;
    @XmlElement(name = "ETicketDescription")
    private String eTicketDescription;
}
