/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TPAExtensions implements Serializable {
    @XmlElement(name = "ApprovalInvoiced")
    protected Integer approvalInvoiced;
    @XmlElement(name = "IsPreferredHotel")
    protected Boolean isPreferredHotel;
    @XmlElement(name = "TotalDiscountValue")
    protected BigDecimal totalDiscountValue;
}
