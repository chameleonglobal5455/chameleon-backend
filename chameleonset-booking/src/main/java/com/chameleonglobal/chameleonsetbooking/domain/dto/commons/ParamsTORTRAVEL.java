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
public class ParamsTORTRAVEL extends ParamDefault {
    @XmlElement(name = "user")
    private ObjectSimpleCode user;
    @XmlElement(name = "market")
    private ObjectSimpleCode market;
    @XmlElement(name = "currency")
    private ObjectSimpleCode currency;
}
