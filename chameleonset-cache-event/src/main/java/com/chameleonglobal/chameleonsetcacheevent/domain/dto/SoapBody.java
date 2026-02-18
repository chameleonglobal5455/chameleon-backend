package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
public class SoapBody implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "searchDestinationResponse", namespace = "http://webservice.chameleonws.com/")
    private SearchDestinationResponse searchDestinationResponse;

    public SearchDestinationResponse getSearchDestinationResponse() {
        return searchDestinationResponse;
    }

    public void setSearchDestinationResponse(SearchDestinationResponse searchDestinationResponse) {
        this.searchDestinationResponse = searchDestinationResponse;
    }
}