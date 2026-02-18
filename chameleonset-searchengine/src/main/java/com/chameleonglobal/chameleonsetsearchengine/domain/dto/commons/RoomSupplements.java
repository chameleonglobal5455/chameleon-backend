package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RoomSupplements implements Serializable {
    @XmlElement(name = "RoomSupplement")
    private List<RoomSupplement> roomSupplements = new ArrayList<>();
    @XmlElement(name = "Boardbase")
    private Boardbase boardbase;
}
