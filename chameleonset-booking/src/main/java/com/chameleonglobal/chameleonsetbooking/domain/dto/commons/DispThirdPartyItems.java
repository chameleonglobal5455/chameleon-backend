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
public class DispThirdPartyItems {

    @XmlElement(name = "ProductItem")
    private ArrayList<DispThirdPartyItem> dispThirdPartyItem = new ArrayList<>();
}
