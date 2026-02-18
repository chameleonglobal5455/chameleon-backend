package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispExtra {
    @XmlAttribute(name = "Id")
    private Long id;
    @XmlElement(name = "Supplier")
    private Supplier supplier;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Contact")
    private DispContact contact;
    @XmlElement(name = "Enabled")
    private String enabled;
    @XmlElement(name = "TaxId_Vat_CNPJ")
    private ObjectSimpleCode taxId_Vat_CNPJ;
    @XmlElement(name = "IntegrationAccountId")
    private String integrationAccountId;
    @XmlElement(name = "Avatar")
    private String avatar;
    @XmlElement(name = "DispExtraItens")
    private DispExtraItens dispExtraItens;
}
