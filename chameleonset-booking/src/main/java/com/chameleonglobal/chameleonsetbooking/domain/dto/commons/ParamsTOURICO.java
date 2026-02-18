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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsTOURICO extends ParamDefault {
    @XmlElement(name = "Culture")
    private ObjectSimpleCode culture;
    @XmlElement(name = "Passworddestinations_endpoint_url")
    private ObjectSimpleCode passworddestinations_endpoint_url;
    @XmlElement(name = "Urlendpoint_car")
    private ObjectSimpleCode urlendpoint_car;
    @XmlElement(name = "Urlendpoint_daily_tours")
    private ObjectSimpleCode urlendpoint_daily_tours;
    @XmlElement(name = "Urlendpoint_hotel")
    private ObjectSimpleCode urlendpoint_hotel;
    @XmlElement(name = "Urlendpoint_destinations")
    private ObjectSimpleCode urlendpoint_destinations;
    @XmlElement(name = "Urlendpoint_reservation")
    private ObjectSimpleCode urlendpoint_reservation;
    @XmlElement(name = "User")
    private ObjectSimpleCode user;
    @XmlElement(name = "Usernamedestinations_endpoint_url")
    private ObjectSimpleCode usernamedestinations_endpoint_url;
    @XmlElement(name = "Version")
    private ObjectSimpleCode version;
}
