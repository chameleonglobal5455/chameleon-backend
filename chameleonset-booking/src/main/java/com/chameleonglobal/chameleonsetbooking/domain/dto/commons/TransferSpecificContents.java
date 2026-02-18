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
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TransferSpecificContents implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "TransferSpecificContent")
    private List<ObjectSimpleCode> transferSpecificContent = new ArrayList<>();
    @XmlElement(name = "MaximumWaitingTime")
    private List<ObjectSimpleCode> maximumWaitingTime = new ArrayList<>();
}
