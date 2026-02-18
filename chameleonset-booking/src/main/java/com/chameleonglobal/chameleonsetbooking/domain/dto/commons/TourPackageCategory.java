package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TourPackageCategory implements Serializable {
    @XmlAttribute(name = "TourPackageId")
    private Long tourPackageId;
    @XmlAttribute(name = "CategoryId")
    private Long categoryId;
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "Type")
    private short type;
    @XmlElement(name = "AccommodationCategory")
    private AccommodationCategory accommodationCategory;
    @XmlElement(name = "MealPlan")
    private MealPlan mealPlan;
    @XmlElement(name = "DurationDay")
    private short durationDay;
    @XmlElement(name = "DurationNight")
    private short durationNight;
    @XmlElement(name = "Program_Add_Replace")
    private String program_Add_Replace;
    @XmlElement(name = "PricesIncludes_Add_Replace")
    private String pricesIncludes_Add_Replace;
    @XmlElement(name = "PricesNoIncludes_Add_Replace")
    private String pricesNoIncludes_Add_Replace;
    @XmlElement(name = "Description_EN")
    private String description_EN;
    @XmlElement(name = "Program_EN")
    private String program_EN;
    @XmlElement(name = "PricesIncludes_EN")
    private String pricesIncludes_EN;
    @XmlElement(name = "PricesNonIncludes_EN")
    private String pricesNonIncludes_EN;
    @XmlElement(name = "Description_PT")
    private String description_PT;
    @XmlElement(name = "Program_PT")
    private String program_PT;
    @XmlElement(name = "PricesIncludes_PT")
    private String pricesIncludes_PT;
    @XmlElement(name = "PricesNonIncludes_PT")
    private String pricesNonIncludes_PT;
    @XmlElement(name = "Description_ES")
    private String description_ES;
    @XmlElement(name = "Program_ES")
    private String program_ES;
    @XmlElement(name = "PricesIncludes_ES")
    private String pricesIncludes_ES;
    @XmlElement(name = "PricesNonIncludes_ES")
    private String pricesNonIncludes_ES;
    @XmlElement(name = "Languages")
    private Languages languages;
}
