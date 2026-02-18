package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsBRASPAG extends ParamDefault {
    @XmlElement(name = "MerchantId")
    protected ObjectSimpleCode merchantId;
    @XmlElement(name = "MerchantKey")
    protected ObjectSimpleCode merchantKey;
    @XmlElement(name = "CheckoutPost")
    protected ObjectSimpleCode checkoutPost;
    @XmlElement(name = "ChargePut")
    protected ObjectSimpleCode chargePut;
    @XmlElement(name = "RefundPut")
    protected ObjectSimpleCode refundPut;
}
