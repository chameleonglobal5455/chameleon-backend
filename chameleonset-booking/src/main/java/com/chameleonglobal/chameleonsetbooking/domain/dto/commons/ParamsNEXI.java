package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsNEXI extends ParamDefault {
    @XmlElement(name = "alias")
    private ObjectSimpleCode alias;
    @XmlElement(name = "mac")
    private ObjectSimpleCode mac;
    @XmlElement(name = "gruppo")
    private ObjectSimpleCode gruppo;
    @XmlElement(name = "host")
    private ObjectSimpleCode host;
}
