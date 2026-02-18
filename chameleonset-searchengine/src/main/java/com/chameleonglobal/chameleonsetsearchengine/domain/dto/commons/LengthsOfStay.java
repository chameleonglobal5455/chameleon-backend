package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class LengthsOfStay implements Serializable {
    @XmlElement(name = "MinMaxMessageType")
    protected String minMaxMessageType;
    @XmlElement(name = "Time")
    protected Integer time;
    @XmlElement(name = "TimeUnit")
    protected String timeUnit;
}
