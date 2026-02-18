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
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Boardbase implements Serializable {
    @XmlElement(name = "Id")
    private String Id;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Price")
    private BigDecimal price;
    @XmlElement(name = "Publishedprice")
    private BigDecimal publishedPrice;
}
