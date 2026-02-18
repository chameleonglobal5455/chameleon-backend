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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class LocationMeetingPoint implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "LocationCode")
    private Long locationCode;
    @XmlAttribute(name = "Code")
    private Short code;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "UsePointFor")
    private Short usePointFor;
    @XmlElement(name = "Category_PrivateTransfer")
    private String category_PrivateTransfer;
    @XmlElement(name = "Category_ScheduleService")
    private String category_ScheduleService;
    @XmlElement(name = "Category_SharedTransfer")
    private String category_SharedTransfer;
}
