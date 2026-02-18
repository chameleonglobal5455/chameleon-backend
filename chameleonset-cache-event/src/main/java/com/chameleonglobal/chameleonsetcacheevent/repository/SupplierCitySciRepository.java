package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SupplierCityMapSci;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.SupplierCitySci;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierCitySciRepository extends JpaRepository<SupplierCitySci, String> {
}
