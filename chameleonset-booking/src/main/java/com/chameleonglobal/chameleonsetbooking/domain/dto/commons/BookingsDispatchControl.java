package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author Gabriel F. FLorindo
 */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingsDispatchControl {

    @XmlElement(name = "BookingDispatchControl")
    private List<BookingDispatchControl> BookingDispatchControl;
}
