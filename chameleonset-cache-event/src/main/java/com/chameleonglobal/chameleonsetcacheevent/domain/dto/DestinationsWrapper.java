package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
public class DestinationsWrapper implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "Destinations")
    private Destinations destinations;

    public Destinations getDestinations() {
        return destinations;
    }

    public void setDestinations(Destinations destinations) {
        this.destinations = destinations;
    }
}