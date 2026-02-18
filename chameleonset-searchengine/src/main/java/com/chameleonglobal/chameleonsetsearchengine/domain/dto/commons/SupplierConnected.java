/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class SupplierConnected implements Serializable {
    @XmlAttribute(name = "Id")
    private String id;
    @XmlAttribute(name = "ConnectedOnMarketplace")
    private String connectedOnMarketplace;
    @XmlAttribute(name = "RequestedOnMarketplace")
    private String requestedOnMarketplace;
    @XmlAttribute(name = "LogoSupplier")
    private String logoSupplier;
}
