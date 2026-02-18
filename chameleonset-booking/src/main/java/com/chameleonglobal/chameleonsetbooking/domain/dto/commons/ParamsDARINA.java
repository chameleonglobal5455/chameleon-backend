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
public class ParamsDARINA extends ParamDefault {
    @XmlElement(name = "SecStr")
    private ObjectSimpleCode SECSTR;
    @XmlElement(name = "AccountName")
    private ObjectSimpleCode ACCOUNTNAME;
    @XmlElement(name = "Username")
    private ObjectSimpleCode USERNAME;
    @XmlElement(name = "AgentId")
    private ObjectSimpleCode AGENTID;
}
