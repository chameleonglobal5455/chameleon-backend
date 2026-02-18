package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Login")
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

    // Construtores
    public Login() {
    }

    public Login(String user, String password, boolean passwordEncrypted, boolean cmsUser) {
        this.user = user;
        this.password = password;
        this.passwordEncrypted = passwordEncrypted;
        this.cmsUser = cmsUser;
    }

    // Getters e Setters
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isPasswordEncrypted() {
        return passwordEncrypted;
    }

    public void setPasswordEncrypted(boolean passwordEncrypted) {
        this.passwordEncrypted = passwordEncrypted;
    }

    public boolean isCmsUser() {
        return cmsUser;
    }

    public void setCmsUser(boolean cmsUser) {
        this.cmsUser = cmsUser;
    }
}