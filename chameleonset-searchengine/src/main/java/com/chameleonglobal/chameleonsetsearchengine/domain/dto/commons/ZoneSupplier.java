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
public class ZoneSupplier implements Serializable {
  private static final long serialVersionUID = 1L;

  @XmlAttribute(name = "SupplierId")
  private String supplierId;
  @XmlAttribute(name = "ZoneCode")
  private String zoneCode;
  @XmlAttribute(name = "ZoneType")
  private String zoneType;
}
