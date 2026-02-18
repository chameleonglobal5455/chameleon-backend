package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class MarkupPrice implements Serializable {
    @XmlAttribute(name = "Type")
    private String type;
    @XmlValue
    private BigDecimal value;
    @XmlAttribute(name = "Enable")
    private boolean enable;
}
