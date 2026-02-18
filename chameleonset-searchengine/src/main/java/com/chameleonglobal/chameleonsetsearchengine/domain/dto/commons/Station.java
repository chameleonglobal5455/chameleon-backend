package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Station implements Serializable {
   private static final long serialVersionUID = 1L;

   @XmlAttribute(name = "id")
   private int id;
   @XmlElement(name = "Name")
   private String name;
   @XmlElement(name = "Address")
   private String address;
   @XmlElement(name = "Phone")
   private String phone;
   @XmlElement(name = "OperationHoursPickUp")
   private String operationHoursPickUp;
   @XmlElement(name = "OperationHoursDropoff")
   private String operationHoursDropoff;
}
