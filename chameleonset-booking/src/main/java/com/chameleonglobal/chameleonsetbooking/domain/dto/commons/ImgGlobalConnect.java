package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ImgGlobalConnect implements Serializable {
    @XmlElement(name = "Main_Index")
    private ObjectSimpleCode main_Index;
    @XmlElement(name = "Main_Contactus")
    private ObjectSimpleCode main_Contactus;
    @XmlElement(name = "Registerbg")
    private ObjectSimpleCode registerbg;
    @XmlElement(name = "General")
    private ObjectSimpleCode general;
    @XmlElement(name = "Aboutus")
    private ObjectSimpleCode aboutus;
    @XmlElement(name = "Contactus")
    private ObjectSimpleCode contactus;
    @XmlElement(name = "Termsandconditions")
    private ObjectSimpleCode termsandconditions;
    @XmlElement(name = "Privacity")
    private ObjectSimpleCode privacity;
    @XmlElement(name = "Bookingview")
    private ObjectSimpleCode bookingview;
    @XmlElement(name = "Myreservation")
    private ObjectSimpleCode myreservation;
    @XmlElement(name = "Tours")
    private ObjectSimpleCode tours;
    @XmlElement(name = "Hotels")
    private ObjectSimpleCode hotels;
    @XmlElement(name = "Transfers")
    private ObjectSimpleCode transfers;
    @XmlElement(name = "Packages")
    private ObjectSimpleCode packages;
    @XmlElement(name = "Packagecalendar")
    private ObjectSimpleCode packagecalendar;
}
