package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentDestiny implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "Index")
    private int index;
    @XmlAttribute(name = "FilterType")
    private String filterType;
    @XmlElement(name = "Country")
    private Country country;
    @XmlElement(name = "City")
    private City city;
    @XmlElement(name = "Continent")
    private Continent continent;
}
