package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.SearchToken;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DailyToursAvailRS implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "ResumeTransactions")
    private List<ResumeTransactions> resumeTransactions;

    @XmlElement(name = "DailyTour")
    private List<DailyTour> dailyTour;

    @XmlElement(name = "SearchToken")
    private SearchToken searchToken;
}
