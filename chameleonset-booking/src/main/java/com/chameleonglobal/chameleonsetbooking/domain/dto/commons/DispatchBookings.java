/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Gabriel F. Florindo
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispatchBookings {
    @XmlElement(name = "DispatchBooking")
    private List<DispatchBooking> dispatchBooking = new ArrayList<>();
}
