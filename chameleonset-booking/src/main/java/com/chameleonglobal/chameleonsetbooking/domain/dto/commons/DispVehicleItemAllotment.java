package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DispVehicleItemAllotment {

    @XmlAttribute(name = "SupplierVehicleId")
    private Long supplierVehicleId;
    @XmlAttribute(name = "VehicleId")
    private Long vehicleId;
    @XmlAttribute(name = "AllotmentId")
    private Long allotmentId;
    @XmlAttribute(name = "Date")
    private Date date;
    @XmlElement(name = "Category")
    private String category;
    @XmlElement(name = "Hour")
    private Date hour;
    @XmlElement(name = "WatingTime")
    private Date watingTime;
    @XmlElement(name = "EndOfService")
    private Date endOfService;
    @XmlElement(name = "Quantity")
    private Short quantity;
}
