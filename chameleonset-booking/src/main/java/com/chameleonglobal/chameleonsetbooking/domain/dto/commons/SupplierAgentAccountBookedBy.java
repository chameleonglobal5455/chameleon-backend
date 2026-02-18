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
public class SupplierAgentAccountBookedBy implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "AccountId")
    private short accountId;
    @XmlElement(name = "FirstName")
    private String firstName;
    @XmlElement(name = "LastName")
    private String lastName;
    @XmlElement(name = "Companyname")
    private String companyName;
}
