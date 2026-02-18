package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Objects;
@Getter
@Setter
@EqualsAndHashCode
@ToString
@XmlAccessorType(XmlAccessType.FIELD)
public class HotelCategory implements Serializable {
    @XmlAttribute(name = "Code")
    private String code;

    @XmlAttribute(name = "Star")
    private short star;

    @XmlAttribute(name = "Description")
    private String description;

    @XmlElement(name = "Supplier")
    private ObjectSimpleCode supplier;
}
