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
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class ModalityMeetingPoints implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "ModalityMeetingPoint")
    private List<ModalityMeetingPoint> meetingPoint = new ArrayList<>();

    @XmlElement(name = "MeetingPointSelected")
    private String MeetingPointSelected;
}
