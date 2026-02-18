/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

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
public class OptionExtra implements Serializable {
    @XmlAttribute(name = "SequenceNumber")
    private int sequenceNumber;
    @XmlAttribute(name = "Type")
    private String type;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "IsCompulsory")
    private String isCompulsory;
    @XmlElement(name = "IsPricePerPerson")
    private String isPricePerPerson;
    @XmlElement(name = "ChargeBasis")
    private String chargeBasis;
    @XmlElement(name = "Rates")
    private Rates rates;
}
