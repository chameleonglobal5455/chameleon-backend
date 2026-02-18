package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
public class Destination implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "CountryCode")
    private String countryCode;

    @XmlElement(name = "CountryName")
    private String countryName;

    @XmlElement(name = "RegionCode")
    private String regionCode;

    @XmlElement(name = "RegionName")
    private String regionName;

    @XmlElement(name = "CityCode")
    private String cityCode;

    @XmlElement(name = "CityName")
    private String cityName;

    @XmlElement(name = "DestinationComplete")
    private String destinationComplete;

    @XmlElement(name = "Latitude")
    private Double latitude;

    @XmlElement(name = "Longitude")
    private Double longitude;

    // Getters e Setters
    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getDestinationComplete() {
        return destinationComplete;
    }

    public void setDestinationComplete(String destinationComplete) {
        this.destinationComplete = destinationComplete;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "Destination{" +
                "countryCode='" + countryCode + '\'' +
                ", countryName='" + countryName + '\'' +
                ", regionCode='" + regionCode + '\'' +
                ", regionName='" + regionName + '\'' +
                ", cityCode='" + cityCode + '\'' +
                ", cityName='" + cityName + '\'' +
                ", destinationComplete='" + destinationComplete + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}