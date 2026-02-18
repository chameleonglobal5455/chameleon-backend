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
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DepartureTimes implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DepartureTime")
    private List<DepartureTime> departureTimes = new ArrayList<>();

    @XmlElement(name = "DepartureTimeSelected")
    private String departureTimeSelected;
}
