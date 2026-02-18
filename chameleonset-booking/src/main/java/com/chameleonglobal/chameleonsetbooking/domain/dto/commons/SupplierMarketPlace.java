package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierMarketPlace implements Serializable {
    @XmlElement(name = "SupplierAgentRequest")
    private SupplierAgent supplierAgentRequest;
    @XmlElement(name = "SupplierAgentDestiny")
    private SupplierAgent supplierAgentDestiny;
    @XmlAttribute(name = "RequestDate")
    private Date requestDate;
    @XmlAttribute(name = "Certified")
    private boolean certified;
    @XmlAttribute(name = "CertifiedDate")
    private Date certifiedDate;
    @XmlElement(name = "CerfitiedBy")
    private SupplierAgentAccount supplierAgentAccountCertified;
    @XmlAttribute(name = "Enabled")
    private boolean enabled;
    @XmlElement(name = "MarkupDTour")
    private MarkupPrice markupDTour;
    @XmlElement(name = "MarkupTransfer")
    private MarkupPrice markupTransfer;
    @XmlElement(name = "MarkupTPackage")
    private MarkupPrice markupTPackage;
    @XmlElement(name = "MarkupHotel")
    private MarkupPrice markupHotel;
    @XmlElement(name = "MarkupVacationHome")
    private MarkupPrice markupVacationHome;
    @XmlElement(name = "markupRentalCaM")
    private MarkupPrice markupRentalCar;
    @XmlElement(name = "Notes")
    private String notes;
    @XmlElement(name = "PaymentType")
    private String paymentType;
    @XmlElement(name = "OnlyOwnProducts")
    private String onlyOwnProducts;
}
