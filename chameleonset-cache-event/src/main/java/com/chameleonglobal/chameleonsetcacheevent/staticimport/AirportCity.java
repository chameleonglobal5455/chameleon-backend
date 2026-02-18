package com.chameleonglobal.chameleonsetcacheevent.staticimport;

import java.util.Objects;

public class AirportCity {
    private String uuid;
    private String isoCountry;
    private String municipality;
    private double latitudeDeg;
    private double longitudeDeg;

    public AirportCity(String uuid,String isoCountry, String municipality, double latitudeDeg, double longitudeDeg) {
        this.uuid = uuid;
        this.isoCountry = isoCountry;
        this.municipality = municipality;
        this.latitudeDeg = latitudeDeg;
        this.longitudeDeg = longitudeDeg;
    }

    public AirportCity() {
    }

    public String getIsoCountry() {
        return isoCountry;
    }

    public void setIsoCountry(String isoCountry) {
        this.isoCountry = isoCountry;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public double getLatitudeDeg() {
        return latitudeDeg;
    }

    public void setLatitudeDeg(double latitudeDeg) {
        this.latitudeDeg = latitudeDeg;
    }

    public double getLongitudeDeg() {
        return longitudeDeg;
    }

    public void setLongitudeDeg(double longitudeDeg) {
        this.longitudeDeg = longitudeDeg;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AirportCity that = (AirportCity) o;
        return Objects.equals(municipality, that.municipality);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(municipality);
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
