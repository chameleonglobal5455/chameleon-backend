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
public class TourPackagePicture implements Serializable {
    @XmlElement(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "PictureId")
    private Short pictureId;
    @XmlElement(name = "PicturePath")
    private String picturePath;
}
