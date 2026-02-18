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
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferDateFrom implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "DateFrom")
    private XMLGregorianCalendar dateFrom;
    @XmlAttribute(name = "TimeFrom")
    private String timeFrom;
}
