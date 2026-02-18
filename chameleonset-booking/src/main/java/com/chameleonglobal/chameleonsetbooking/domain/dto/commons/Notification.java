/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class Notification implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sequence;
    private String notificationID;
    private String notificationType;
    private String notificationMessage;
    private String notificationDetailMessage;
    private String notificationTime;
}
