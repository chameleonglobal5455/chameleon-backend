package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class CarOption implements Serializable {
   private static final long serialVersionUID = 1L;

   @XmlAttribute
   private String type;
   @XmlAttribute
   private String id;
   @XmlAttribute
   private String name;
   @XmlElement(name = "Address")
   private String address;
   @XmlElement(name = "Phone")
   private String phone;
   @XmlElement(name = "OperationHoursPickUp")
   private String operationHoursPickUp;
   @XmlElement(name = "OperationHoursDropOff")
   private String operationHoursDropOff;
   @XmlElement(name = "ProgramIncludes")
   private Components programIncludes;
   @XmlElement(name = "MandatoryFeesDueAtPickup")
   private MandatoryFeesDueAtPickup mandatoryFeesDueAtPickup;
}
