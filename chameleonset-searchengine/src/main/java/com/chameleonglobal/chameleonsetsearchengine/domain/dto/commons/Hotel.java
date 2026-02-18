/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.hc.core5.annotation.Obsolete;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Alexandre
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class Hotel extends BasicService implements Serializable {
    @XmlAttribute(name = "Token")
    private String token;
    @XmlAttribute(name = "HotelId")
    private Integer hotelId;
    @XmlAttribute(name = "GiataId")
    private Integer giataId;
    @XmlElement(name = "ProcessId")
    private String processId;
    @XmlElement(name = "AgencyReferenceNumber")
    private String agencyReferenceNumber;
    @XmlElement(name = "DestinationID")
    private String destinationID;
    @XmlElement(name = "Destination")
    private String destination;
    @Obsolete
    @XmlElement(name = "Rating")
    private String rating;
    @XmlElement(name = "HotelCategory")
    private HotelCategory hotelCategory;
    @XmlElement(name = "AccommodationType")
    private ObjectSimpleCodeWithSupplier accommodationType;
    @XmlElement(name = "Area")
    private String area;
    @XmlElement(name = "Chain")
    private String chain;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "DateFrom")
    private Date dateFrom;
    @XmlElement(name = "DateTo")
    private Date dateTo;
    @XmlElement(name = "MaxAgeINF")
    private int maxAgeINF;
    @XmlElement(name = "MaxAgeCHD")
    private int maxAgeCHD;
    @XmlElement(name = "Descriptions")
    private Descriptions descriptions;
    @XmlElement(name = "AvailableRooms")
    private AvailableRooms availableRooms;
    @XmlElement(name = "HotelImages")
    private HotelImages hotelImages;
    @XmlElement(name = "HotelFacilities")
    private HotelFacilities hotelFacilities;
    @XmlElement(name = "Amenities")
    private Amenities amenities;
    @XmlElement(name = "HotelTermAndConditions")
    private HotelTermAndConditions hotelTermAndConditions;
    @XmlElement(name = "ZoneSupplier")
    private ZoneSuppliers zoneSuppliers;
    @XmlElement(name = "EnabledOn")
    private String enableOn;
    @XmlElement(name = "DepositRules")
    private String depositRules;
    @XmlElement(name = "DepositValue")
    private BigDecimal depositValue;
    @XmlElement(name = "Landmarks")
    private Landmarks landmarks;
}
