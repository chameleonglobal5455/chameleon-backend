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
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TravelProfessionalQuote implements Serializable {
    @XmlElement(name = "CurrencyFrom")
    private Currency currencyFrom;
    @XmlElement(name = "CurrencyTo")
    private Currency currencyTo;
    @XmlElement(name = "QuoteDate")
    private Date quoteDate;
    @XmlElement(name = "QuoteValue")
    private BigDecimal quoteValue;
}
