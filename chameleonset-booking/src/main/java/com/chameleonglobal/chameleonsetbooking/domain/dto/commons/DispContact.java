package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DispContact")
public class DispContact {
    @XmlAttribute(name = "Company")
    private String company;
    @XmlAttribute(name = "Contact")
    private String contact;
    @XmlAttribute(name = "Email")
    private String email;
    @XmlAttribute(name = "Phone")
    private String phone;
}
