package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class FilterOption implements Serializable {
    @XmlElement(name = "Name")
    private String name;
    @XmlElement(name = "ProductCode")
    private String productCode;
    @XmlElement(name = "Rating")
    private String rating;
    @XmlElement(name = "Language")
    private Language language;
    @XmlElement(name = "PriceRange")
    private PriceRange priceRange;
    @XmlElement(name = "ReturnOnlyFirstRoom")
    private boolean returnOnlyFirstRoom;
    @XmlElement(name = "ReturnOnlyFirstPicture")
    private boolean returnOnlyFirstPicture;
    @XmlElement(name = "MergeHotel")
    private boolean mergeHotel;
    @XmlElement(name = "Continent")
    private Continent continent;
    @XmlElement(name = "Country")
    private Country country;
    @XmlElement(name = "TourPackageType")
    private String tourPackageType;
    @XmlElement(name = "MinSeason")
    private String minSeason;
    @XmlElement(name = "MaxSeason")
    private String maxSeason;
    @XmlElement(name = "TokenCache")
    private String tokenCache;
    @XmlElement(name = "TokenHotel")
    private String tokenHotel;
    @XmlElement(name = "HotelCodes")
    private HotelCodes hotelCodes;
    @XmlElement(name = "MaxDescriptionChar")
    private Integer maxDescriptionChar;
    @XmlElement(name = "DisneyCalendar")
    private boolean disneyCalendar;
    @XmlElement(name = "Period")
    private String period;
    @XmlElement(name = "NewPackageSummary")
    private boolean newPackageSummary;
    @XmlElement(name = "SearchWithoutIntegrations")
    private boolean searchWithoutIntegrations;
    @XmlElement(name = "ReturnOnlyClientsToApprove")
    private boolean returnOnlyClientsToApprove;
    @XmlElement(name = "ReturnClientSimpleList")
    private boolean returnClientSimpleList;
    @XmlElement(name = "ReturnProductDetails")
    private boolean returnProductDetails;
    @XmlElement(name = "ProductId")
    private String productId;
    @XmlElement(name = "PaymentGatewayFromIP")
    private String paymentGatewayFromIP;
    @XmlElement(name = "DurationRange")
    private DurationRange durationRange;
    @XmlElement(name = "CacheProcess")
    private boolean cacheProcess;
    @XmlElement(name = "GeoLocationFilter")
    private GeoLocationFilter geolocationFilter;
}

