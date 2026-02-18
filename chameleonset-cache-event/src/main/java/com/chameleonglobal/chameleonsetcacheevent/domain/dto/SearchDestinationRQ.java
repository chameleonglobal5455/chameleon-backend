package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "destinationRQ")
@XmlAccessorType(XmlAccessType.FIELD)
public class
SearchDestinationRQ {

    @XmlElement(name = "Login")
    private Login login;

    @XmlElement(name = "IsRecursiveProcess")
    private boolean isRecursiveProcess;

    @XmlElement(name = "Enable")
    private boolean enable;

    @XmlElement(name = "Destination")
    private String destination;

    // Construtores
    public SearchDestinationRQ() {
    }

    public SearchDestinationRQ(Login login, boolean isRecursiveProcess, boolean enable, String destination) {
        this.login = login;
        this.isRecursiveProcess = isRecursiveProcess;
        this.enable = enable;
        this.destination = destination;
    }

    // Getters e Setters
    public Login getLogin() {
        return login;
    }

    public void setLogin(Login login) {
        this.login = login;
    }

    public boolean isRecursiveProcess() {
        return isRecursiveProcess;
    }

    public void setRecursiveProcess(boolean recursiveProcess) {
        isRecursiveProcess = recursiveProcess;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

}
