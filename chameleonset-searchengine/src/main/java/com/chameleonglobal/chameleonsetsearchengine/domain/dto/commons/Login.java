/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Alexandre
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Login {

    @XmlAttribute(name = "User")
    private String user;

    @XmlAttribute(name = "Password")
    private String password;

    @XmlAttribute(name = "PasswordEncrypted")
    private boolean passwordEncrypted;

    @XmlAttribute(name = "CmsUser")
    private boolean cmsUser;

    @XmlAttribute(name = "TravelProfessionalOwnewId")
    private Long travelProfessionalOwnewId;

    @XmlAttribute(name = "Channel")
    private String channel;
}
