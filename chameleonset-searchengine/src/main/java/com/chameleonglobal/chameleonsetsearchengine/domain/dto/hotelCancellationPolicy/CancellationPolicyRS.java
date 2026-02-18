package com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.AvailableRoom;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.CancellationPolicies;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Comments;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigInteger;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class CancellationPolicyRS implements Serializable {
    @XmlElement(name = "Provider")
    private String provider;

    @XmlElement(name = "ResponseId")
    private BigInteger responseId;

    @XmlElement(name = "TrackingId")
    private String trackingId;

    @XmlElement(name = "AgencyReferenceNumber")
    private String agencyReferenceNumber;

    @XmlElement(name = "CancellationPolicies")
    private CancellationPolicies cancellationPolicies;

    @XmlElement(name = "Comments")
    private Comments comments;

    @XmlElement(name = "PriceChanged")
    private boolean priceChanged;

    @XmlElement(name = "AvailableRoomChanged")
    private AvailableRoom availableRoomChanged;
}
