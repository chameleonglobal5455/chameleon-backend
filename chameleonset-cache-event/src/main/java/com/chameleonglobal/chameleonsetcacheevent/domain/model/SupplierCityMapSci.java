package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "suppliercitymap_scm")
public class SupplierCityMapSci {

    @Id
    @Column(name = "scm_company_integrator", nullable = false)
    private UUID id;

    @Column(name = "scm_supplier_city", length = 255)
    private String supplierCity;

    @Column(name = "scm_city")
    private UUID cityId;

    public SupplierCityMapSci() {
    }

    public SupplierCityMapSci(UUID id, String supplierCity, UUID cityId) {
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