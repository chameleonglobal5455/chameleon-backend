/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
public class TransferCondition implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "TransferId")
    private Long transferId;
    @XmlAttribute(name = "ConditionId")
    private Long conditionId;
    @XmlElement(name = "Apply")
    private String apply;
    @XmlElement(name = "StartDate")
    private Date startDate;
    @XmlElement(name = "EndDate")
    private Date endDate;
    @XmlElement(name = "ShowVoucher")
    private String showVoucher;
    @XmlElement(name = "Title")
    private String title;
    @XmlElement(name = "TermOfCondition")
    private String termOfCondition;
}
