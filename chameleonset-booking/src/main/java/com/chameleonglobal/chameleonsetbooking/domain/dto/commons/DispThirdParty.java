package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispThirdParty {
    @XmlAttribute(name = "Id")
    private Long id;
    @XmlAttribute(name = "Enabled")
    private String enabled;
    @XmlElement(name = "Supplier")
    private Supplier supplier;
    @XmlElement(name = "Contact")
    private DispContact contact;
    @XmlElement(name = "TaxId_Vat_CNPJ")
    private ObjectSimpleCode taxId_Vat_CNPJ;
    @XmlElement(name = "ProductItems")
    private DispThirdPartyItems dispThirdPartyItems;
    @XmlElement(name = "IntegrationAccountId")
    private String integrationAccountId;
}
