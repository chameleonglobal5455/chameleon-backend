package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class BasedMarkups implements Serializable {
    @XmlElement(name = "MarkupHtl")
    private BigDecimal markupHtl;
    @XmlElement(name = "MarkupDTour")
    private BigDecimal markupDTour;
    @XmlElement(name = "MarkupTransfer")
    private BigDecimal markupTransfer;
    @XmlElement(name = "MarkupTPackage")
    private BigDecimal markupTPackage;
    @XmlElement(name = "MarkupCar")
    private BigDecimal markupCar;
    @XmlElement(name = "MarkupCruise")
    private BigDecimal markupCruise;
    @XmlElement(name = "MarkupFlight")
    private BigDecimal markupFlight;
    @XmlElement(name = "MarkupTicket")
    private BigDecimal markupTicket;
    @XmlElement(name = "Markuphtltype")
    private String markuphtltype;
    @XmlElement(name = "Markupdtourtype")
    private String markupdtourtype;
    @XmlElement(name = "Markuptransfertype")
    private String markuptransfertype;
    @XmlElement(name = "Markuptpackagetype")
    private String markuptpackagetype;
    @XmlElement(name = "Markupcartype")
    private String markupcartype;
    @XmlElement(name = "Markupcruisetype")
    private String markupcruisetype;
    @XmlElement(name = "Markupflighttype")
    private String markupflighttype;
    @XmlElement(name = "Markuptickettype")
    private String markuptickettype;
}
