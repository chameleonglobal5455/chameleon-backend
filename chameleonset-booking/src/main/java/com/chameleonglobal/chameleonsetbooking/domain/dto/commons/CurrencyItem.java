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

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class CurrencyItem {
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlElement(name = "AccountsReceivable")
    private List<AccountsReceivable> accountsReceivable = new ArrayList<>();
    @XmlElement(name = "AccountsReceivableResumes")
    private AccountsReceivableResumes accountsReceivableResumes;
    @XmlElement(name = "AccountsPayable")
    private List<AccountsPayable> accountsPayables = new ArrayList<>();
    @XmlElement(name = "TravelAccountReceivablesPast")
    private TravelAccountReceivables travelAccountReceivablesPast;
    @XmlElement(name = "TravelAccountReceivablesFuture")
    private TravelAccountReceivables travelAccountReceivablesFuture;
    @XmlElement(name = "CommissionsReceivable")
    private List<CommissionsReceivable> commissionsReceivables = new ArrayList<>();
    @XmlElement(name = "CommissionsPayable")
    private List<CommissionsPayable> commissionsPayables = new ArrayList<>();
}
