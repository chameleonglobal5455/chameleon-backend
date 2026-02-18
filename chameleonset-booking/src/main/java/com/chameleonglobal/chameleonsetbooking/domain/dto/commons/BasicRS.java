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
public class BasicRS implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Token")
    private String token;
    @XmlElement(name = "NotificationError")
    private NotificationError notificationError;
    @XmlElement(name = "ResumeTransactions")
    private ResumeTransactions resumeTransactions;
    @XmlElement(name = "TravelProfessionalQuotes")
    private TravelProfessionalQuotes travelProfessionalQuotes;
    private String supplierCallable;
}
