package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsGOGLOBAL extends ParamDefault {
    @XmlElement(name = "agencyId")
    private ObjectSimpleCode agencyId;
    @XmlElement(name = "username")
    private ObjectSimpleCode username;
    @XmlElement(name = "showNonRefundable")
    private ObjectSimpleCode showNonRefundable;
}
