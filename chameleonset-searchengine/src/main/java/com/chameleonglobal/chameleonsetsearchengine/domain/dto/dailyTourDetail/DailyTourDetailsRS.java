/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail;


import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.BasicRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.DailyTours;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Alexandre
 */
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
@XmlRootElement(name = "DailyTourDetailsRS")
public class DailyTourDetailsRS extends BasicRS {
  @XmlElement(name = "DailyTours")
  private DailyTours dailyTours;
}
