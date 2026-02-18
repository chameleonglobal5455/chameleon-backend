/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class MonthAndYear implements Serializable {
    @XmlAttribute(name = "Month")
    private short month;
    @XmlAttribute(name = "Year")
    private short year;
    @XmlAttribute(name = "MonthNameAndYear")
    private String monthNameAndYear;
    @XmlAttribute(name = "MonthAndYear")
    private String monthAndYear;
}
