package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class CarProgram implements Serializable {
   private static final long serialVersionUID = 1L;

   @XmlElement(name = "CarOptions")
   private CarOptions carOptions;
   @XmlElement(name = "Name")
   private String name;
   @XmlElement(name = "ID")
   private String id;
   @XmlElement(name = "ProgramIncludes")
   private List<Component> programIncludes;
}
