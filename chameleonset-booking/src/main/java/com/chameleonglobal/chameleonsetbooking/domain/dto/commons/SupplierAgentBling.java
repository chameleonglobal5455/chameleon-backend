package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentBling implements Serializable {
    @XmlElement(name = "SupplierAgent_Owner")
    private SupplierAgent supplierAgent_Owner;
    @XmlElement(name = "SupplierAgent_Registered")
    private SupplierAgent supplierAgent_Registered;
    @XmlElement(name = "BlingId")
    private String blingId;
    @XmlElement(name = "CreateDate")
    private Date createDate;
}
