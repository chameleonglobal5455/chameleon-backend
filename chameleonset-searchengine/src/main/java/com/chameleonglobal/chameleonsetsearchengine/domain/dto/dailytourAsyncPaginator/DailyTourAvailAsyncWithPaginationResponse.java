package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@XmlAccessorType(XmlAccessType.FIELD)
public class DailyTourAvailAsyncWithPaginationResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "DailyToursAvailRS")
    private DailyToursAvailRS dailyToursAvailRS;
}
