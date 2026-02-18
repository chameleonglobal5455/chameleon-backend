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
public class SupplierAgentQuestionnarie implements Serializable {
    @XmlAttribute(name = "SupplierCode")
    private short supplierCode;
    @XmlAttribute(name = "AgentId")
    private int agentId;
    @XmlAttribute(name = "QuestionnaireCode")
    private Long code;
    @XmlAttribute(name = "Item")
    private Long item;
    @XmlElement(name = "value")
    private String value;
}
