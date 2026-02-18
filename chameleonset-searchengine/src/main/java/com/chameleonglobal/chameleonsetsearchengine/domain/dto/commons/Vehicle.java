/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Vehicle implements Serializable {
  private static final long serialVersionUID = 1L;

  @XmlAttribute(name = "vehicleID")
  private Short vehicleID;
  @XmlAttribute(name = "vehicleType")
  private String vehicleType;
  @XmlAttribute(name = "category")
  private String category;
  @XmlElement(name = "name")
  private String name;
  @XmlElement(name = "capacity")
  private Short capacity;
  @XmlElement(name = "supplierId")
  private Short supplierId;
}
