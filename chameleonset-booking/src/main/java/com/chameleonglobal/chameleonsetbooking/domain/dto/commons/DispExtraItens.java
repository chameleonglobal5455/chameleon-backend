package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispExtraItens {

    @XmlElement(name = "DispExtraItem")
    private ArrayList<DispExtraItem> dispExtraItem = new ArrayList<>();

}
