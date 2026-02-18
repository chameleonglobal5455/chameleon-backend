/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TravelProfessionalQuote implements Serializable {
  private static final long serialVersionUID = 1L;

  @XmlElement(name = "CurrencyFrom")  
  private Currency currencyFrom;
  @XmlElement(name = "CurrencyTo")  
  private Currency currencyTo;
  @XmlElement(name = "QuoteDate")  
  private Date quoteDate;
  @XmlElement(name = "QuoteValue")  
  private BigDecimal quoteValue;
}
