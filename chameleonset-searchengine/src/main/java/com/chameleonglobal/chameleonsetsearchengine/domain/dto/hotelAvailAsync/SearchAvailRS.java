/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.BasicRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Hotels;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.SearchToken;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class SearchAvailRS extends BasicRS implements Serializable {
    @XmlElement(name = "Hotels")
    private Hotels hotels;

    @XmlElement(name = "SearchToken")
    private SearchToken searchToken;
}
