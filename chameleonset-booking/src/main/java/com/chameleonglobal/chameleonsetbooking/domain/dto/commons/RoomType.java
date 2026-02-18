package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RoomType extends ObjectSimpleCode implements Serializable {
    @XmlAttribute(name = "Characteristic")
    private String characteristic;

    public RoomType(String code, String description) {
        super(code, description);
    }
}
