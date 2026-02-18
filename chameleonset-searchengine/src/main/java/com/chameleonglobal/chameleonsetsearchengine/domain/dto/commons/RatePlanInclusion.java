package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RatePlanInclusion {
    @XmlElement(name = "Duration")
    protected String duration;
    @XmlElement(name = "End")
    protected XMLGregorianCalendar end;
    @XmlElement(name = "ID")
    protected Long id;
    @XmlElement(name = "RatePlanInclusionDesciption")
    protected RatePlanInclusionDesciption ratePlanInclusionDesciption;
    @XmlElement(name = "Start")
    protected XMLGregorianCalendar start;
}
