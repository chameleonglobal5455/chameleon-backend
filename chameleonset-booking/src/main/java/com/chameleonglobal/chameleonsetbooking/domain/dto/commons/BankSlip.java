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
public class BankSlip implements Serializable {
    @XmlElement(name = "Address")
    private Address address;
    @XmlElement(name = "FirstName")
    private String firstName;
    @XmlElement(name = "LastName")
    private String lastName;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "Cpf")
    private String cpf;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "Currency")
    private String currency;
    @XmlElement(name = "Reference")
    private String reference;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "URL")
    private String url;
    @XmlElement(name = "BarCode")
    private String barCode;
}
