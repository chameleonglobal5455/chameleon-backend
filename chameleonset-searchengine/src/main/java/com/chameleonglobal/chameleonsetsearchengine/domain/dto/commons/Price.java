/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class Price implements Serializable {
    private static final long serialVersionUID = 1L;
    @XmlAttribute(name = "PriceType")
    private String priceType;
    @XmlAttribute(name = "Currency")
    private String currency;
    @XmlAttribute(name = "Binding")
    private String binding;
    @XmlAttribute(name = "Commission")
    private BigDecimal commission;
    @XmlAttribute(name = "ExtraHourInclused")
    private String extraHourInclused;
    @XmlAttribute(name = "PricePerADT")
    private BigDecimal pricePerADT;
    @XmlAttribute(name = "PricePerADTOriginal")
    private BigDecimal pricePerADTOriginal;
    @XmlAttribute(name = "PricePerCHD")
    private BigDecimal pricePerCHD;
    @XmlAttribute(name = "PricePerCHDOriginal")
    private BigDecimal pricePerCHDOriginal;
    @XmlAttribute(name = "PricePerINF")
    private BigDecimal pricePerINF;
    @XmlAttribute(name = "PricePerINFOriginal")
    private BigDecimal pricePerINFOriginal;
    @XmlAttribute(name = "TotalADT")
    private Integer totalADT;
    @XmlAttribute(name = "totalCHD")
    private Integer totalCHD;
    @XmlAttribute(name = "totalINF")
    private Integer totalINF;
    @XmlAttribute(name = "chdConvertToADT")
    private String chdConvertToADT;
    @XmlAttribute(name = "Nett")
    private BigDecimal nett;
    @XmlAttribute(name = "CurrencyNett")
    private String currencyNett;
    @XmlAttribute(name = "RatePrice")
    private BigDecimal ratePrice;
    @XmlAttribute(name = "DailyRate")
    private BigDecimal dailyRate;
    @XmlAttribute(name = "Taxes")
    private BigDecimal taxes;
    @XmlAttribute(name = "TaxADT")
    private BigDecimal taxADT;
    @XmlAttribute(name = "TaxCHD")
    private BigDecimal taxCHD;
    @XmlAttribute(name = "TaxINF")
    private BigDecimal taxINF;
    @XmlAttribute(name = "CreditConvert")
    private BigDecimal creditConvert;
    @XmlAttribute(name = "CurrencyNettOriginal")
    private String currencyNettOriginal;
    @XmlAttribute(name = "PriceValueOriginal")
    private BigDecimal priceValueOriginal;
    @XmlAttribute(name = "RatePriceOriginal")
    private BigDecimal ratePriceOriginal;
    @XmlAttribute(name = "DailyRateOriginal")
    private BigDecimal dailyRateOriginal;
    @XmlAttribute(name = "BoosterOrSeatType")
    private String boosterOrSeatType;
    @XmlAttribute(name = "TransferType")
    private String transferType;
    @XmlElement(name = "Extras")
    private Extras extras;
    @XmlElement(name = "AditionalCost")
    protected AditionalCost aditionalCost;
    @XmlElement(name = "amount")
    private BigDecimal amount;
    @XmlElement(name = "freeNight")
    private boolean freeNight;
    @XmlElement(name = "discount")
    private BigDecimal discount;
    @XmlAttribute(name = "ExtraNightPrice")
    private BigDecimal extraNightPrice;
}
