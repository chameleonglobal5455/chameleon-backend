/*
 * Copyright (c) 2020. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class InvoiceItem {

    @XmlAttribute(name = "Sufix")
    private String sufix;
    @XmlAttribute(name = "InvoiceCode")
    private long code;
    @XmlAttribute(name = "Item")
    private long item;
    @XmlElement(name = "BookingId")
    private long bookingid;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Amount")
    private BigDecimal amount;
    @XmlElement(name = "Notes")
    private String notes;
    @XmlElement(name = "BookingType")
    private String bookingType;
    @XmlElement(name = "BookingItem")
    private long bookingItem;
    @XmlElement(name = "BookingFeeReportID")
    private Long bookingFeeReportID;
}
