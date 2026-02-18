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
public class AffiliateLink implements Serializable {
    @XmlAttribute(name = "UUID")
    private String UUID;
    @XmlElement(name = "SupplierCode")
    private short supplierCode;
    @XmlElement(name = "AgentID")
    private short agentID;
    @XmlElement(name = "AccountID")
    private short accountID;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "CompanyEmail")
    private String companyEmail;
    @XmlElement(name = "CompanyLogo")
    private String companyLogo;
    @XmlElement(name = "CreateDate")
    private Date createDate;
    @XmlElement(name = "ExpirationDate")
    private Date expirationDate;
    @XmlElement(name = "LinkChmln")
    private String linkChmln;
    @XmlElement(name = "LinkCompress")
    private String linkCompress;
    @XmlElement(name = "ProductType")
    private String productType;
    @XmlElement(name = "XML")
    private String XML;
    @XmlElement(name = "DailytourSheduleDates")
    protected Rates dailytourSheduleDates;
    @XmlElement(name = "User")
    private String user;
    @XmlElement(name = "Pass")
    private String pass;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "ServiceDate")
    private Date serviceDate;
}
