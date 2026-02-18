package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SearchToken implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "token")
    private String token;

    @XmlElement(name = "searchStatus")
    private String searchStatus;

    @XmlElement(name = "onCache")
    private String onCache;

}
