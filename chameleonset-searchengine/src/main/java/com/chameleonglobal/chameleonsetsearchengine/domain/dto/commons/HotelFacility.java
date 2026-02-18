/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class HotelFacility implements Serializable {
    @XmlAttribute(name = "SupplierID")
    private String supplierID;
    @XmlAttribute(name = "HotelCode")
    private String hotelCode;
    @XmlAttribute(name = "Language")
    private String language;
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "GroupCode")
    private String groupCode;
    @XmlAttribute(name = "Group")
    private String group;
    @XmlAttribute(name = "Order")
    private String order;
    @XmlAttribute(name = "Name")
    private String name;
    @XmlAttribute(name = "Fee")
    private String fee;
    @XmlAttribute(name = "ShowOnMustUsed")
    private boolean showOnMustUsed;
}
