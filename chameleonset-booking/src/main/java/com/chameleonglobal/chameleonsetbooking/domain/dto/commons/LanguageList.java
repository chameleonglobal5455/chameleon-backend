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
public class LanguageList implements Serializable {
    @XmlElement(name = "Portuguese")
    private String portuguese;
    @XmlElement(name = "English")
    private String english;
    @XmlElement(name = "Spanish")
    private String spanish;
    @XmlElement(name = "Italian")
    private String italian;
    @XmlElement(name = "French")
    private String french;
}
