package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DispVehicle")
public class DispVehicle {

    @XmlAttribute(name = "Id")
    private Long id;
    @XmlAttribute(name = "Enabled")
    private String enabled;
    @XmlElement(name = "Supplier")
    private Supplier supplier;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Contact")
    private DispContact contact;
    @XmlElement(name = "MinPassenger")
    private Short minPassenger;
    @XmlElement(name = "MaxPassenger")
    private Short maxPassenger;
    @XmlElement(name = "Luggage")
    private Short luggage;
    @XmlElement(name = "Price")
    private DefaultPrice price;
    @XmlElement(name = "Thumb")
    private String thumb;
    @XmlElement(name = "TaxId_Vat_CNPJ")
    private ObjectSimpleCode taxId_Vat_CNPJ;
    @XmlElement(name = "IntegrationAccountId")
    private String integrationAccountId;
    @XmlElement(name = "DispVehicleItens")
    private DispVehicleItens dispVehicleItens;
}
