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

import java.util.Date;
import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class BookingLog {

    @XmlAttribute(name = "BookingId")
    private Long bookingId;
    @XmlAttribute(name = "Item")
    private Long item;
    @XmlAttribute(name = "Time")
    private Date time;
    @XmlElement(name = "CompanyName")
    private String companyName;
    @XmlElement(name = "UserName")
    private String username;
    @XmlElement(name = "LogType")
    private ConstantTypes.BookingLogType logType;
    @XmlElement(name = "Action")
    private String action;
    @XmlElement(name = "Subject")
    private String subject;
    @XmlElement(name = "Message")
    private String message;
    @XmlElement(name = "InternalMessage")
    private String internalMessage;

}