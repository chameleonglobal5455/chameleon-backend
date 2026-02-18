/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierHub implements Serializable {
    @XmlAttribute(name = "SupplierHubId")
    private String supplierHubId;
    @XmlElement(name = "Enabled")
    private String enabled;
    @XmlElement(name = "SupplierName")
    private String supplierName;
    @XmlElement(name = "ChameleonX")
    private String chameleonX;
    @XmlElement(name = "BookingEmail")
    private String bookingEmail;
    @XmlElement(name = "FinancialEmail")
    private String finacialEmail;
    @XmlElement(name = "Phone1")
    private String phone1;
    @XmlElement(name = "Phone2")
    private String phone2;
    @XmlElement(name = "OfficeHour")
    private String officeHour;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "APIProcess")
    private String apiProcess;
    @XmlElement(name = "OTAChannel")
    private String otaChannel;
    @XmlElement(name = "TravelProfessionalAcess")
    private TravelProfessionalAccess travelProfessionalAccess;
    @XmlElement(name = "BookingFeeEnabled")
    private boolean bookingFeeEnabled;
    @XmlElement(name = "BookingFeeStart")
    private Date bookingFeeStart;
    @XmlElement(name = "BookingFeeDTour")
    private MarkupBased bookingFeeDTour;
    @XmlElement(name = "BookingFeeTPackage")
    private MarkupBased bookingFeeTPackage;
    @XmlElement(name = "BookingFeeTransfer")
    private MarkupBased bookingFeeTranfer;
    @XmlElement(name = "BookingFeeHotel")
    private MarkupBased bookingFeeHotel;
    @XmlElement(name = "BookingFeeCar")
    private MarkupBased bookingFeeCar;
    @XmlElement(name = "BookingFeeCancel")
    private MarkupBased bookingFeeCancel;
}
