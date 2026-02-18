package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RatePlanInclusionDesciption {
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Language")
    protected String language;
    @XmlElement(name = "Name")
    protected String name;
}
