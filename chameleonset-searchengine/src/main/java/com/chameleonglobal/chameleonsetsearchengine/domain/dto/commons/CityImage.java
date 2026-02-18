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

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class CityImage implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "Id")
    private int id;
    @XmlAttribute(name = "ImageURL")
    private String imageURL;
    @XmlElement(name = "Order")
    private int order;
}
