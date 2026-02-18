package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class MarketPlaceProduct implements Serializable {
    @XmlElement(name = "SupplierCode")
    private String supplierCode;
    @XmlElement(name = "SupplierName")
    private String supplierName;
    @XmlElement(name = "SupplierCode_Owner")
    private String supplierCode_Owner;
    @XmlElement(name = "SupplierName_Owner")
    private String supplierName_Owner;
    @XmlElement(name = "ProductType")
    private String productType;
    @XmlElement(name = "ProductId")
    private String productId;
    @XmlElement(name = "ProductName")
    private String productName;
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "ProductCategory")
    private String productCategory;
    @XmlElement(name = "City")
    private City city;
    @XmlElement(name = "LocationDeparture")
    private Location locationDeparture;
    @XmlElement(name = "LocationArrival")
    private Location locationArrival;
    @XmlElement(name = "TourPackageDepartures")
    private TourPackageDepartures tourPackageDepartures;
    @XmlElement(name = "TourPackageDestinations")
    private TourPackageDestinations tourPackageDestinations;
    @XmlElement(name = "TypeConnection")
    private String typeConnection;
    @XmlElement(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "NotConnect")
    private boolean notConnect;
    @XmlElement(name = "NotConnectWithCGO")
    private boolean notConnectWithCGO;
    @XmlElement(name = "CreateDate_DateFrom")
    private Date createDate_DateFrom;
    @XmlElement(name = "CreateDate_DateTo")
    private Date createDate_DateTo;
    @XmlElement(name = "SupplierHubId")
    private String supplierHubId;
}
