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
public class TourPackageRoom implements Serializable {
    @XmlElement(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "RoomId")
    private Short roomId;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "RoomType")
    private Short roomType;
    @XmlElement(name = "KidsAllowed")
    private String kidsAllowed;
    @XmlElement(name = "Extra_INF_IncPrice")
    private Short extra_INF_IncPrice;
    @XmlElement(name = "Extra_CHD_IncPrice")
    private Short extra_CHD_IncPrice;
    @XmlElement(name = "Extra_INFCHD_NonIncPrice")
    private Short extra_INFCHD_NonIncPrice;
    @XmlElement(name = "Title_PT")
    private String title_PT;
    @XmlElement(name = "Description_PT")
    private String description_PT;
    @XmlElement(name = "Title_EN")
    private String title_EN;
    @XmlElement(name = "Description_EN")
    private String description_EN;
    @XmlElement(name = "Title_ES")
    private String title_ES;
    @XmlElement(name = "Description_ES")
    private String description_ES;
    @XmlElement(name = "Title_IT")
    private String title_IT;
    @XmlElement(name = "Description_IT")
    private String description_IT;
    @XmlElement(name = "Title_FR")
    private String title_FR;
    @XmlElement(name = "Description_FR")
    private String description_FR;
}
