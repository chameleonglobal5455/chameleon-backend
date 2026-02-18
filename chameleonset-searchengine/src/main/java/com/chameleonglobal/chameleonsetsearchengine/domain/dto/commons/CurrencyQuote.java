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
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class CurrencyQuote implements Serializable {
    @XmlAttribute(name = "From")
    private String from;
    @XmlAttribute(name = "To")
    private String to;
    @XmlAttribute(name = "QuoteDate")
    private Date quoteDate;
    @XmlAttribute(name = "QuoteValue")
    private BigDecimal quoteValue;
}