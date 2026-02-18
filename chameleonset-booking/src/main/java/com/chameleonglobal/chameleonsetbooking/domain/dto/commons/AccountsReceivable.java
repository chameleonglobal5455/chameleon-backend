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
public class AccountsReceivable implements Serializable {
    @XmlAttribute(name = "TravelProCode")
    private Long travelProCode;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "AccountsReceivableItems")
    private List<AccountsReceivableItems> accountsReceivableItems = new ArrayList<>();
    @XmlElement(name = "AccountsReceivableResumes")
    private AccountsReceivableResumes accountsReceivableResumes;
}
