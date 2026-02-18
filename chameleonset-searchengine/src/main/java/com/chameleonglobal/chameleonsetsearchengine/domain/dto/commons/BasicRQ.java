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
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


/**
 * @author Alexandre
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BasicRQ {

    @XmlElement(name = "RequestIP")
    private String requestIP;

    @XmlElement(name = "searchToken")
    private SearchToken searchToken;

    @XmlElement(name = "SupplierID")
    private String supplierID;

    @XmlElement(name = "SupplierIntegrationID")
    private String supplierIntegrationID;

    @XmlElement(name = "SupplierCodes")
    private SupplierCodes supplierCodes;

    @XmlElement(name = "Login")
    private Login login;

    @XmlElement(name = "Destinations")
    private Destinations destinations;

    @XmlElement(name = "Currency")
    private String currency;

    @XmlElement(name = "Language")
    private Language language;

    @XmlElement(name = "FilterOption")
    private FilterOption filterOption;

    @XmlElement(name = "StartDateFilter")
    private Date startDateFilter;

    @XmlElement(name = "EndDateFilter")
    private Date endDateFilter;

    @XmlElement(name = "TravelProfessionalB2C")
    private TravelProfessionalB2C travelProfessionalB2C;

    @XmlElement(name = "IsRecursiveProcess")
    private boolean isRecursiveProcess;

    @XmlElement(name = "System")
    private String system;

    @XmlElement(name = "Enable")
    private boolean enable;

    @XmlElement(name = "QuotationSearch")
    private String quotationSearch;

    @XmlElement(name = "LinkToSend")
    private String linkToSend;

    @XmlElement(name = "DontSendEmail")
    private boolean dontSendEmail;

    @XmlAttribute(name = "emailToSend")
    private String emailToSend;
}
