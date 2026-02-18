package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAvailAsync.DailyTourAvailAsyncResponse;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class SoapBody implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DailyTourDetailsResponse", namespace = "http://webservice.chameleonws.com/")
    private DailyTourDetailsResponse dailyTourDetailsRS;
}