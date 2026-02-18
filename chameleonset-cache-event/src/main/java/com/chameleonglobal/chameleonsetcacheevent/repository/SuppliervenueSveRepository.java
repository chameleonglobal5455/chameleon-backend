package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliervenueSve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SuppliervenueSveRepository extends JpaRepository<SuppliervenueSve, Long> {

    @Query("""
           select sve
             from SuppliervenueSve sve
            where sve.id.sveCompanyIntegrator = :sveCompanyIntegrator
              and sve.id.sveSuppliervenue = :sveSuppliervenue
           """)
    SuppliervenueSve findBySveVenue(UUID sveCompanyIntegrator, String sveSuppliervenue);


    @Query("""
           select sve
             from SuppliervenueSve sve
            where sve.id.sveCompanyIntegrator = :sveCompanyIntegrator
              and sve.sveVenue.id = :sveUUID
           """)
    SuppliervenueSve findBySveVenueByUUID(UUID sveCompanyIntegrator, UUID sveUUID);

    @Query("""
           select sve
             from SuppliervenueSve sve
            where sve.id.sveCompanyIntegrator = :sveCompanyIntegrator
              and sve.sveVenue.id = :sveUUID
           """)
    List<SuppliervenueSve> findBySveVenueByUUIDs(UUID sveCompanyIntegrator, UUID sveUUID);


}
