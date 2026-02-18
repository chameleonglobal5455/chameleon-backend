/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class PastDueReceivable implements Serializable {
    @XmlElement(name = "Total")
    private BigDecimal total;
    @XmlElement(name = "Line0_30")
    private BigDecimal line0_30;
    @XmlElement(name = "Line31_60")
    private BigDecimal Line31_60;
    @XmlElement(name = "Line61_90")
    private BigDecimal Line61_90;
    @XmlElement(name = "Line91_119")
    private BigDecimal Line91_119;
    @XmlElement(name = "Line120_150")
    private BigDecimal Line120_150;
    @XmlElement(name = "Line151Plus")
    private BigDecimal Line151Plus;
}
