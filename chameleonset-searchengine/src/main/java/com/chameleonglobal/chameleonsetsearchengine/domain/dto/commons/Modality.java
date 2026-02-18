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
public class Modality implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Name")
    private String name;
    @XmlAttribute(name = "Code")
    private String code;
    @XmlAttribute(name = "SubCode")
    private String subCode;
    @XmlElement(name = "Price")
    private List<Price> prices;
    @XmlElement(name = "ChildFrom")
    private Integer childFrom;
    @XmlElement(name = "ChildTo")
    private Integer childTo;
    @XmlElement(name = "Languages")
    private Languages languages;
    @XmlElement(name = "DepartureTimes")
    private DepartureTimes times;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Category")
    private String category;
    @XmlElement(name = "ModalityMeetingPoints")
    private ModalityMeetingPoints modalityMeetingPoints;
}
