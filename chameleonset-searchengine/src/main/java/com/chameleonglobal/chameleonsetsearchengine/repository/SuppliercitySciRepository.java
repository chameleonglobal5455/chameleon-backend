package com.chameleonglobal.chameleonsetsearchengine.repository;

import com.chameleonglobal.chameleonsetsearchengine.domain.model.SuppliercitySci;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SuppliercitySciRepository extends JpaRepository<SuppliercitySci, Long> {

    @Query("""
           select sci from SuppliercitySci sci
            where sci.id.sciCompanyIntegrator = :sciCompanyIntegrator
              and sci.sciCity.id = :sciCityId 
           """)
    SuppliercitySci findSuppliercitySci(UUID sciCompanyIntegrator, UUID sciCityId);

}
