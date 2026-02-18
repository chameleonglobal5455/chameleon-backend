package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DateRestriction {
    @XmlElement(name = "Duration")
    protected String duration;
    @XmlElement(name = "End")
    protected Date end;
    @XmlElement(name = "Start")
    protected Date start;
}
