/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alexandre
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Hotels implements Serializable {
  @XmlAttribute(name = "Token")
  private String token;

  @XmlElement(name = "Hotel")
  private List<Hotel> hotel = new ArrayList<>();
  
  @XmlElement(name = "ZoneList")
  private ZoneList zoneList;

  @XmlElement(name = "Ratings")
  private Ratings ratings;
}
