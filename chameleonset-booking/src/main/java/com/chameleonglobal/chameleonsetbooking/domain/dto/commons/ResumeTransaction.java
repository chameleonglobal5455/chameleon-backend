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
public class ResumeTransaction implements Serializable {
    @XmlAttribute(name = "SupplierId")
    private String supplierId;
    @XmlAttribute(name = "OwnerContract")
    private boolean ownerContract;
    @XmlAttribute(name = "DisplayOnFilter")
    private boolean displayOnFilter;
    @XmlAttribute(name = "TotalItens")
    private Integer totalItens;
    @XmlAttribute(name = "StartTime")
    private Date startTime;
    @XmlAttribute(name = "FinishTime")
    private Date finishTime;
}
