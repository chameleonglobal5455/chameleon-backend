package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TourPackageVideo implements Serializable {
    @XmlElement(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "VideoId")
    private Short videoId;
    @XmlElement(name = "VideoPath")
    private String videoPath;
}
