package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Route implements Serializable {
   private static final long serialVersionUID = 1L;

   @XmlElement(name = "PickUpStation")
   private Station pickUpStation;

   @XmlElement(name = "DropOffStation")
   private Station dropOffStation;
}
