/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.BasicRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.TransferItemAvail;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferAvailRS extends BasicRS implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "Transfer")
    private List<Transfer> transfer = new ArrayList<>();
    @XmlElement(name = "TransferItemAvail")
    private List<TransferItemAvail> transferItemAvail = new ArrayList<>();
}
