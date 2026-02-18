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
public class TravelProfessionalB2C implements Serializable {
    @XmlAttribute(name = "TravelProfesionalOwner")
    private Long travelProfessionalOwner;
    @XmlAttribute(name = "Email")
    private String email;
    @XmlAttribute(name = "Password")
    private String password;
    @XmlElement(name = "GivenName")
    private String givenName;
    @XmlElement(name = "SurName")
    private String surName;
    @XmlElement(name = "Nacionality")
    private String nacionality;
    @XmlElement(name = "DocType")
    private String docType;
    @XmlElement(name = "DocNumber")
    private String docNumber;
    @XmlElement(name = "Gender")
    private String gender;
    @XmlElement(name = "BirthDay")
    private Date birthday;
    @XmlAttribute(name = "ContactPhone")
    private String contactPhone;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "Address")
    private Address address;
    @XmlElement(name = "Email2")
    private String email2;
    @XmlElement(name = "Email3")
    private String email3;
    @XmlElement(name = "ContactPhone2")
    private String contactPhone2;
    @XmlElement(name = "ContactPhone3")
    private String contactPhone3;
    @XmlElement(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "LastLogin")
    private Date lastLogin;
}
