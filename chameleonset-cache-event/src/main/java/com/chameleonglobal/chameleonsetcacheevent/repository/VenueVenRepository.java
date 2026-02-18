package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.VenueVen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VenueVenRepository extends JpaRepository<VenueVen, Long> {

    @Query("select ven from VenueVen ven where upper(ven.venNameEn) = :venNameEn")
    List<VenueVen> findVenueVen(String venNameEn);

    @Query("""
            SELECT distinct vv
              FROM EventEve ee
                 , VenueVen vv
             WHERE vv.id = ee.eveVenue.id
               AND ee.eveDate > current_timestamp
               AND ee.eveEnabled = true
               AND ee.eveSport.id = :eveSport
               AND LOWER(vv.venNameEn) LIKE LOWER(CONCAT('%', :venNameEn, '%'))
             ORDER BY vv.venNameEn
           """)
    List<VenueVen> findVenueVenAutoComplete(UUID eveSport, String venNameEn);
}
