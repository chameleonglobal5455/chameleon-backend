/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.NONE)
public class ObjectSimpleCode implements Serializable {
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "ExtraCode")
    private String extraCode;
    @XmlAttribute(name = "ShortDescription")
    private String shortDescription;
    @XmlAttribute(name = "Quantity")
    private Integer quantity;
    @XmlValue
    private String description;

    public ObjectSimpleCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public ObjectSimpleCode(String code, String shortDescription, String description) {
        this.code = code;
        this.shortDescription = shortDescription;
        this.description = description;
    }

    public ObjectSimpleCode(String code, String extraCode, String shortDescription, String description) {
        this.code = code;
        this.extraCode = extraCode;
        this.shortDescription = shortDescription;
        this.description = description;
    }


}
