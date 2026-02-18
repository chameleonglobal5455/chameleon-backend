package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsZOOP extends ParamDefault {
    @XmlElement(name = "MarketplaceId")
    protected ObjectSimpleCode marketplaceId;
    @XmlElement(name = "Api_key")
    protected ObjectSimpleCode api_key;
    @XmlElement(name = "Behalf_Of")
    protected ObjectSimpleCode behalf_of;
    @XmlElement(name = "RecipientIds")
    protected ObjectSimpleCode recipientIds;
    @XmlElement(name = "RecipientPercentages")
    protected ObjectSimpleCode recipientPercentages;
    @XmlElement(name = "RecipientIdsCC")
    protected ObjectSimpleCode recipientIdsCC;
    @XmlElement(name = "RecipientPercentagesCC")
    protected ObjectSimpleCode recipientPercentagesCC;
    @XmlElement(name = "RecipientIdsPix")
    protected ObjectSimpleCode recipientIdsPix;
    @XmlElement(name = "RecipientPercentagesPix")
    protected ObjectSimpleCode recipientPercentagesPix;
    @XmlElement(name = "RecipientIdsBoleto")
    protected ObjectSimpleCode recipientIdsBoleto;
    @XmlElement(name = "RecipientPercentagesBoleto")
    protected ObjectSimpleCode recipientPercentagesBoleto;
}
