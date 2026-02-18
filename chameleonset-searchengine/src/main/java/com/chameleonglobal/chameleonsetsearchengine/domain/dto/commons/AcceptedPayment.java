/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class AcceptedPayment implements Serializable {
    @XmlElement(name = "GuaranteeID")
    protected String guaranteeID;
    @XmlElement(name = "GuaranteeTypeCode")
    protected String guaranteeTypeCode;
    @XmlElement(name = "PaymentCard")
    protected String paymentCard;
    @XmlElement(name = "RPH")
    protected Integer rph;
}
