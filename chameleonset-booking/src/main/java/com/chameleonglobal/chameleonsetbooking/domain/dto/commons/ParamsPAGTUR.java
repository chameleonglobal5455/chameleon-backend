/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsPAGTUR extends ParamDefault {
    @XmlElement(name = "BookingEmail")
    private ObjectSimpleCode bookingEmail;
    @XmlElement(name = "Company")
    private ObjectSimpleCode company;
    @XmlElement(name = "CompanyName")
    private ObjectSimpleCode companyName;
    @XmlElement(name = "Phone")
    private ObjectSimpleCode phone;
    @XmlElement(name = "User")
    private ObjectSimpleCode user;
}
