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
public class TourPackageDaybyDay implements Serializable {
    @XmlAttribute(name = "TourpackageID")
    private Long tourpackageID;
    @XmlAttribute(name = "Day")
    private Long day;
    @XmlElement(name = "Title")
    private String title;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "ImageFileType")
    private String imageFileType;
    @XmlElement(name = "PicturePath")
    private String picturePath;
}
