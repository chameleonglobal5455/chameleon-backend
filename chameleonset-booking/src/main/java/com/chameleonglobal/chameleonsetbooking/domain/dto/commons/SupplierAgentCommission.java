package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class SupplierAgentCommission extends BasedMarkups {
    private String enable;
    private String addCommissionOnNetValue;
}
