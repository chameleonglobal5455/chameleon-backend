package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAvailAsync;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class SoapBody implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DailyTourAvailAsyncResponse", namespace = "http://webservice.chameleonws.com/")
    private DailyTourAvailAsyncResponse searchDestinationResponse;
}