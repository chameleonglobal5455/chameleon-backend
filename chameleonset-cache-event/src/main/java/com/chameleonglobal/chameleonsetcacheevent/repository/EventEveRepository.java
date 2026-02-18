package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.EventEve;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.VenueVen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
@Transactional(readOnly = true)
public interface EventEveRepository extends JpaRepository<EventEve, Long> {

    @Query("""
           select eve
              from EventEve eve
             where eve.companyCom.id.comId = :companyComId
               and eve.eveTeam1.id = :eveTeam1
               and eve.eveTeam2.id = :eveTeam2
               and eve.eveCompetition.id = :eveCompetitionId
               and eve.eveVenue.id = :eveVenueId
               and eve.eveDate = :eveDate
           """)
    EventEve findEventEve(UUID companyComId, UUID eveTeam1, UUID eveTeam2, UUID eveCompetitionId, UUID eveVenueId,
                          LocalDateTime eveDate);

    @Query("""
           select eve
              from EventEve eve
             where eve.companyCom.id.comId = :companyComId
               and eve.eveTeam1.id = :eveTeam1
               and eve.eveTeam2.id = :eveTeam2
               and eve.eveVenue.id = :eveVenueId
               and eve.eveDate = :eveDate
           """)
    EventEve findEventEve(UUID companyComId, UUID eveTeam1, UUID eveTeam2, UUID eveVenueId,
                          LocalDateTime eveDate);

    @Query("""
           select eve
              from EventEve eve
             where eve.companyCom.id.comId = :companyComId
               and eve.eveVenue.id = :eveVenueId
               and eve.eveDate = :eveDate
           """)
    EventEve findEventEve(UUID companyComId, UUID eveVenueId, LocalDateTime eveDate);

    @Query("""
           select eve
              from EventEve eve
             where eve.companyCom.id.comId = :companyComId
               and eve.eveCompanyIntegrator.id = :eveCompanyIntegratorId
               and eve.eveEnabled = true
               and eve.eveDate >= :eveDate
           """)
    List<EventEve> findEvents(UUID companyComId, UUID eveCompanyIntegratorId, LocalDateTime eveDate);

    @Query("select eve.eveCompanyIntegratorProdid from EventEve eve where eve.eveCompanyIntegrator.id = :eveCompanyIntegrator")
    List<String> findIntegratorId(UUID eveCompanyIntegrator);

    @Query("select eve from EventEve eve where eve.id = :id")
    EventEve findEventEveById(UUID id);

    @jakarta.transaction.Transactional
    @Modifying
    @Query("UPDATE EventEve eve SET eve.eveEnabled = false where eve.eveCompanyIntegrator.id = :eveCompanyIntegrator " +
            "and eve.eveCompanyIntegratorProdid = :eveCompanyIntegratorProdid")
    void disableEventByIntegrator(UUID eveCompanyIntegrator, String eveCompanyIntegratorProdid);

    @Query("""
            SELECT distinct ee
              FROM EventEve ee
             WHERE ee.eveDate > current_timestamp
               AND ee.eveEnabled = true
               AND ee.eveSport.id = :eveSport
               AND LOWER(ee.eveNameEn) LIKE LOWER(CONCAT('%', :eveNameEn, '%'))
             ORDER BY ee.eveNameEn
           """)
    List<EventEve> findEventEvenAutoComplete(UUID eveSport, String eveNameEn);
}
