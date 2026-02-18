package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class DailyTourDetailsResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DailyTourDetailsRS")
    private DailyTourDetailsRS dailyToursAvailRS;
}
