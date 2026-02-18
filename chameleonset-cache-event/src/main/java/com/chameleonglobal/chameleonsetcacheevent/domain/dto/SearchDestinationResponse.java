package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
public class SearchDestinationResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "return")
    private DestinationsWrapper returnValue;

    public DestinationsWrapper getReturnValue() {
        return returnValue;
    }

    public void setReturnValue(DestinationsWrapper returnValue) {
        this.returnValue = returnValue;
    }
}