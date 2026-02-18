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
import java.util.Date;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Guest implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Id")
    private String id;
    @XmlAttribute(name = "PaxType")
    private String paxType;
    @XmlElement(name = "Age")
    private String age;
    @XmlElement(name = "Title")
    private String title;
    @XmlElement(name = "FirstName")
    private String firstName;
    @XmlElement(name = "LastName")
    private String lastName;
    @XmlElement(name = "Nationality")
    private String nationality;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "Phone")
    private String phone;
    @XmlElement(name = "Gender")
    private String gender;
    @XmlElement(name = "CarBooster")
    private String carBooster;
    @XmlElement(name = "CarBoosterRequired")
    private String carBoosterRequired;
    @XmlElement(name = "BoosterOrSeatRequired")
    private String boosterOrSeatRequired;
    @XmlElement(name = "BoosterOrSeatPrices")
    private BoosterOrSeatPrices boosterOrSeatPrices;
    @XmlElement(name = "BirthDate")
    private String birthDate;
    @XmlElement(name = "BirthDateNew")
    private Date birthDateNew;
    @XmlElement(name = "BirthDateDay")
    private short birthDateDay;
    @XmlElement(name = "BirthDateMonth")
    private short birthDateMonth;
    @XmlElement(name = "BirthDateYear")
    private short birthDateYear;
    @XmlElement(name = "PassportNumber")
    private String passportNumber;
    @XmlElement(name = "TypeDoc")
    private String typeDoc;
    @XmlElement(name = "DocNumber")
    private String docNumber;
    @XmlElement(name = "IdGuestForBooking")
    private String idGuestForBooking;
    @XmlElement(name = "Ddi")
    private String ddi;
}
