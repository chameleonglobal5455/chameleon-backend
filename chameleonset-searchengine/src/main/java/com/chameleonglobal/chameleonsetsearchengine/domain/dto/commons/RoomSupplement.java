/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RoomSupplement implements Serializable {
    @XmlElement(name = "Type")
    private String type;
    @XmlElement(name = "SuppId")
    private String suppId;
    @XmlElement(name = "SuppName")
    private String suppName;
    @XmlElement(name = "SupptType")
    private String supptType;
    @XmlElement(name = "SuppIsMandatory")
    private boolean suppIsMandatory;
    @XmlElement(name = "SuppChargeType")
    private String suppChargeType;
    @XmlElement(name = "price")
    private BigDecimal price;
    @XmlElement(name = "publishPrice")
    private BigDecimal publishPrice;
    @XmlElement(name = "ReportBookingItem")
    private List<RoomSupplementAge> roomSupplementAges;
}
