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
public class User implements Serializable {
    @XmlElement(name = "Id")
    private Long id;
    @XmlElement(name = "Username")
    private String username;
    @XmlElement(name = "Password")
    private String password;
    @XmlElement(name = "Enable")
    private Character enable;
    @XmlElement(name = "ContactName")
    private String contactName;
    @XmlElement(name = "Email")
    private String email;
    @XmlElement(name = "Phone")
    private String phone;
}
