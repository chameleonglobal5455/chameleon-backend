package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsMISTERROOM extends ParamDefault {
    @XmlElement(name = "networkId")
    private ObjectSimpleCode networkId;
    @XmlElement(name = "agencyId")
    private ObjectSimpleCode agencyId;
    @XmlElement(name = "channelId")
    private ObjectSimpleCode channelId;
    @XmlElement(name = "customeragentId")
    private ObjectSimpleCode customeragentId;
}
