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
public class ParamsRESTEL extends ParamDefault {
    @XmlElement(name = "CODIGOUSU")
    private ObjectSimpleCode CODIGOUSU;
    @XmlElement(name = "CLAUSU")
    private ObjectSimpleCode CLAUSU;
    @XmlElement(name = "AFILIACIO")
    private ObjectSimpleCode AFILIACIO;
    @XmlElement(name = "CODUSU")
    private ObjectSimpleCode CODUSU;
    @XmlElement(name = "RESOURCE")
    private ObjectSimpleCode RESOURCE;
    @XmlElement(name = "SECACC")
    private ObjectSimpleCode SECACC;
    @XmlElement(name = "FORMAPAGO")
    private ObjectSimpleCode FORMAPAGO;
}
