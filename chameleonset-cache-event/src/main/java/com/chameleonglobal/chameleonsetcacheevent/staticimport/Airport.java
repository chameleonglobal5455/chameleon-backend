package com.chameleonglobal.chameleonsetcacheevent.staticimport;

public class Airport {
    private int id;
    private String ident;
    private String type;
    private String name;
    private double latitudeDeg;
    private double longitudeDeg;
    private Integer elevationFt;  // Usando Integer para permitir null
    private String continent;
    private String isoCountry;
    private String isoRegion;
    private String municipality;
    private String scheduledService;
    private String icaoCode;
    private String iataCode;
    private String gpsCode;
    private String localCode;
    private String homeLink;
    private String wikipediaLink;
    private String keywords;

    // Construtor
    public Airport(int id, String ident, String type, String name, double latitudeDeg,
                  double longitudeDeg, Integer elevationFt, String continent,
                  String isoCountry, String isoRegion, String municipality,
                  String scheduledService, String icaoCode, String iataCode,
                  String gpsCode, String localCode, String homeLink,
                  String wikipediaLink, String keywords) {
        this.id = id;
        this.ident = ident;
        this.type = type;
        this.name = name;
        this.latitudeDeg = latitudeDeg;
        this.longitudeDeg = longitudeDeg;
        this.elevationFt = elevationFt;
        this.continent = continent;
        this.isoCountry = isoCountry;
        this.isoRegion = isoRegion;
        this.municipality = municipality;
        this.scheduledService = scheduledService;
        this.icaoCode = icaoCode;
        this.iataCode = iataCode;
        this.gpsCode = gpsCode;
        this.localCode = localCode;
        this.homeLink = homeLink;
        this.wikipediaLink = wikipediaLink;
        this.keywords = keywords;
    }

    // Getters e Setters
    // Adicione conforme necessário, aqui está um exemplo para 'id'
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // toString para visualização fácil
    @Override
    public String toString() {
        return "Airport{" +
                "id=" + id +
                ", ident='" + ident + '\'' +
                ", type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", latitudeDeg=" + latitudeDeg +
                ", longitudeDeg=" + longitudeDeg +
                ", elevationFt=" + elevationFt +
                ", continent='" + continent + '\'' +
                ", isoCountry='" + isoCountry + '\'' +
                ", isoRegion='" + isoRegion + '\'' +
                ", municipality='" + municipality + '\'' +
                ", scheduledService='" + scheduledService + '\'' +
                ", icaoCode='" + icaoCode + '\'' +
                ", iataCode='" + iataCode + '\'' +
                ", gpsCode='" + gpsCode + '\'' +
                ", localCode='" + localCode + '\'' +
                ", homeLink='" + homeLink + '\'' +
                ", wikipediaLink='" + wikipediaLink + '\'' +
                ", keywords='" + keywords + '\'' +
                '}';
    }

    public String getIdent() {
        return ident;
    }

    public void setIdent(String ident) {
        this.ident = ident;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Integer getElevationFt() {
        return elevationFt;
    }

    public void setElevationFt(Integer elevationFt) {
        this.elevationFt = elevationFt;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    public String getIsoCountry() {
        return isoCountry;
    }

    public void setIsoCountry(String isoCountry) {
        this.isoCountry = isoCountry;
    }

    public String getIsoRegion() {
        return isoRegion;
    }

    public void setIsoRegion(String isoRegion) {
        this.isoRegion = isoRegion;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public String getScheduledService() {
        return scheduledService;
    }

    public void setScheduledService(String scheduledService) {
        this.scheduledService = scheduledService;
    }

    public String getIcaoCode() {
        return icaoCode;
    }

    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public String getIataCode() {
        return iataCode;
    }

    public void setIataCode(String iataCode) {
        this.iataCode = iataCode;
    }

    public String getGpsCode() {
        return gpsCode;
    }

    public void setGpsCode(String gpsCode) {
        this.gpsCode = gpsCode;
    }

    public String getLocalCode() {
        return localCode;
    }

    public void setLocalCode(String localCode) {
        this.localCode = localCode;
    }

    public String getHomeLink() {
        return homeLink;
    }

    public void setHomeLink(String homeLink) {
        this.homeLink = homeLink;
    }

    public String getWikipediaLink() {
        return wikipediaLink;
    }

    public void setWikipediaLink(String wikipediaLink) {
        this.wikipediaLink = wikipediaLink;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
}