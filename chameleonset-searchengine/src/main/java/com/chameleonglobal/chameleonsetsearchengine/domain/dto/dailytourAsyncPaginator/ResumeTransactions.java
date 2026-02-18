package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class ResumeTransactions implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "SupplierId")
    private String supplierId;
    @XmlAttribute(name = "OwnerContract")
    private String ownerContract;
    @XmlAttribute(name = "DisplayOnFilter")
    private String displayOnFilter;
    @XmlAttribute(name = "TotalItens")
    private String totalItens;
    @XmlAttribute(name = "StartTime")
    private String startTime;
    @XmlAttribute(name = "FinishTime")
    private String finishTime;
}
