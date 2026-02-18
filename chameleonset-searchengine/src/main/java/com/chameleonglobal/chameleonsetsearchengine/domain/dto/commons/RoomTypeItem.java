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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RoomTypeItem implements Serializable {
    @XmlElement(name = "MaxOccupancy")
    protected Integer maxOccupancy;
    @XmlElement(name = "NumberOfUnits")
    protected Integer numberOfUnits;
    @XmlElement(name = "Occupancies")
    protected Occupancies occupancies;
    @XmlElement(name = "RoomDescription")
    protected RoomDescription roomDescription;
    @XmlElement(name = "RoomID")
    protected Long roomID;
    @XmlElement(name = "RoomName")
    protected String roomName;
}
