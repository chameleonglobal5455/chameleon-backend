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
public class CommissionsReceivableItems implements Serializable {
    @XmlAttribute(name = "ProcessTime")
    private String processTime;
    @XmlAttribute(name = "ProcessType")
    private String processType;
    @XmlElement(name = "CommissionsReceivableItem")
    private List<CommissionsReceivableItem> commissionsReceivableItems = new ArrayList<>();
}
