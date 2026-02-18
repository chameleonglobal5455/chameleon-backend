/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class RateDate implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "RateDate")
    private XMLGregorianCalendar rateDate;

    @XmlElement(name = "Rate")
    private List<Rate> rate = new ArrayList<>();
}
