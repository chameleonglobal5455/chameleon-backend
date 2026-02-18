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

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferItem extends BasicService implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "TransferId")
    private Integer transferId;
    @XmlAttribute(name = "RoundTrip")
    private String roundTrip;
    @XmlAttribute(name = "TransferType")
    private String transferType;
    @XmlAttribute(name = "AvailToken")
    private String availToken;
    @XmlElement(name = "Contract")
    private ObjectSimpleCode contract;
    @XmlElement(name = "NumberOfVehicle")
    private Short numberOfVehicle;
    @XmlElement(name = "TransferDateFrom")
    private TransferDateFrom transferDateFrom;
    @XmlElement(name = "Price")
    private Price price;
    @XmlElement(name = "TransferInfo")
    private TransferInfo transferInfo;
    @XmlElement(name = "TransferComments")
    private Comments transferComments;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "CancellationPolicies")
    private CancellationPolicies cancellationPolicies;
    @XmlElement(name = "TransferExtras")
    private TransferExtras transferExtras;
    @XmlElement(name = "DepositRules")
    private String depositRules;
    @XmlElement(name = "DepositValue")
    private BigDecimal depositValue;
    @XmlElement(name = "NeedFullPaxList")
    private boolean needFullPaxList;
    @XmlElement(name = "Hotels")
    private List<ObjectSimpleCode> hotels;
}
