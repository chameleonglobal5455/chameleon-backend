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
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Feature implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "type")
    private String type;
    @XmlAttribute(name = "code")
    private Short code;
    @XmlAttribute(name = "enabled")
    private String enabled;
    @XmlElement(name = "name")
    private String name;
}
