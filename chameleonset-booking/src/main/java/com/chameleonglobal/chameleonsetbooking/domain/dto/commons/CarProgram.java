package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class CarProgram implements Serializable {
    @XmlElement(name = "CarOptions")
    private CarOptions carOptions;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "ID")
    private String id;
    @XmlElement(name = "ProgramIncludes")
    private List<Component> programIncludes;
}
