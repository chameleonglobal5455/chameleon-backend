package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class CreditCard {
    @XmlElement(name = "CardNumber")
    private String cardNumber;
    @XmlElement(name = "HolderName")
    private String holderName;
    @XmlElement(name = "CVV")
    private String cvv;
    @XmlElement(name = "ExpirationDate")
    private String expirationDate;
    @XmlElement(name = "ExpirationMonth")
    private String expirationMonth;
    @XmlElement(name = "ExpirationYear")
    private String expirationYear;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "ExtraInfo")
    private String extraInfo;
    @XmlElement(name = "TokenInfo")
    private String tokenInfo;
    @XmlElement(name = "Installments")
    private Short installments;
    @XmlElement(name = "InstallmentsInterestFree")
    private Short installmentsInterestFree;
    @XmlElement(name = "InstallmentInterestType")
    private String installmentInterestType;
    @XmlElement(name = "InstallmentInterestValue")
    private BigDecimal installmentInterestValue;
    @XmlElement(name = "CreditCardFlag")
    private String creditCardFlag;
    @XmlElement(name = "Address")
    private Address address;
}
