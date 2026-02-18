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
public class TourPackageRoomDesc implements Serializable {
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
    @XmlElement(name = "Title")
    private String title;
    @XmlElement(name = "Description")
    private String description;
}
