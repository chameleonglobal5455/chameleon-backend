package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAvailAsync;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class DailyTourAvailAsyncResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DailyToursAvailRS")
    private DailyToursAvailRS dailyToursAvailRS;
}
