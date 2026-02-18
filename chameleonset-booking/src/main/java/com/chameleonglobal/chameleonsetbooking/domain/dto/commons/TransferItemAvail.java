/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
@XmlRootElement(name = "TransferItemAvail")
public class TransferItemAvail extends BasicService implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "TransferSpecification")
    private TransferSpecification transferSpecification;
    @XmlElement(name = "TransferImages")
    private TransferImages transferImages;
    @XmlElement(name = "TransferGeneralInfos")
    private TransferGeneralInfos transferGeneralInfos;
    @XmlElement(name = "TransferSpecificContents")
    private TransferSpecificContents transferSpecificContents;
    @XmlElement(name = "EstimatedTransferDuration")
    private ObjectSimpleCode estimatedTransferDuration;
    @XmlElement(name = "TransferPickupInformations")
    private TransferPickupInformations transferPickupInformations;
    @XmlElement(name = "TransferItens")
    private TransferItens transferItens;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "TransferConditions")
    private TransferConditions transferConditions;
    @XmlElement(name = "DepositRules")
    protected String depositRules;
    @XmlElement(name = "DepositValue")
    protected BigDecimal depositValue;
    @XmlElement(name = "NeedFullPaxList")
    protected boolean needFullPaxList;
    @XmlElement(name = "ChmlnType")
    protected int chlnType;
}
