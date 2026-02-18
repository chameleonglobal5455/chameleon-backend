package com.chameleonglobal.chameleonsetcacheevent.domain.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "suppliercity_sci")
public class SupplierCitySci {

    @Id
    @Column(name = "sci_company_integrator", nullable = false)
    private UUID id;

    @Column(name = "sci_city")
    private UUID cityId;

    @Column(name = "sci_suppliercity", length = 100)
    private String supplierCity;


    public SupplierCitySci() {
    }

    public SupplierCitySci(UUID id, String supplierCity, UUID cityId) {
        this.id = id;
        this.supplierCity = supplierCity;
        this.cityId = cityId;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getSupplierCity() {
        return supplierCity;
    }

    public void setSupplierCity(String supplierCity) {
        this.supplierCity = supplierCity;
    }

    public UUID getCityId() {
        return cityId;
    }

    public void setCityId(UUID cityId) {
        this.cityId = cityId;
    }
}