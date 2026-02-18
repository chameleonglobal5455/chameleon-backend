/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class MealsIncluded implements Serializable {
    @XmlElement(name = "Breakfast")
    protected Boolean breakfast;
    @XmlElement(name = "Dinner")
    protected Boolean dinner;
    @XmlElement(name = "ID")
    protected Long id;
    @XmlElement(name = "Lunch")
    protected Boolean lunch;
    @XmlElement(name = "MealPlanCode")
    protected String mealPlanCode;
    @XmlElement(name = "MealPlanIndicator")
    protected Boolean mealPlanIndicator;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Name")
    protected String name;
}
