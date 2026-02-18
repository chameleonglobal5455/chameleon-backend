/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Guarantee implements Serializable {
    @XmlElement(name = "AmountPercent")
    private AmountPercent amountPercent;
    @XmlElement(name = "DeadLine")
    private DeadLine deadLine;
    @XmlElement(name = "Duration")
    protected String duration;
    @XmlElement(name = "End")
    protected XMLGregorianCalendar end;
    @XmlElement(name = "GuaranteeCode")
    protected Long guaranteeCode;
    @XmlElement(name = "GuaranteeDescription")
    protected GuaranteeDescription guaranteeDescription;
    @XmlElement(name = "GuaranteesAcceptedType")
    protected GuaranteesAcceptedType guaranteesAcceptedType;
    @XmlElement(name = "Start")
    protected XMLGregorianCalendar start;
}
