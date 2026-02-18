package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAvailAsync;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.SearchToken;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class DailyToursAvailRS implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "ResumeTransactions")
    private String resumeTransactions;

    @XmlElement(name = "SearchToken")
    private SearchToken searchToken;
}
