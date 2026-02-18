package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CityCit;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CountryCtr;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CityCitRepository extends JpaRepository<CityCit, Long> {

    @Query("""
           select cit
             from CityCit cit
            where cit.citCountry.ctrIso2 = :ctrIso2
              and upper(cit.citNameEn) = upper(:citNameEn)
           """)
    CityCit findByCityCit(String ctrIso2, String citNameEn);

}
