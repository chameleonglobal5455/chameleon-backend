package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Event;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends RedisDocumentRepository<Event, String> {
    //searchType: Team
    Page<Event> findByCompanyCompanyIdAndHomeIdOrAwayId(String companyId, String homeId, String awayId, Pageable pageable);
    //searchType: principal
    @Query("(@company_companyId:{$companyId} @dateTime:[{$today} +inf] @principalEvent:{$principalEvent})")
    Page<Event> findByCompanyCompanyIdAndDateTimeAfterAndPrincipalEvent(String companyCompanyId, long today, boolean principalEvent, Pageable pageable);
    //searchType: sportTicket
    @Query("(@company_companyId:{$companyId} @dateTime:[{$today} +inf] @sportTicket:{$sportTicket})")
    Page<Event> findByCompanyCompanyIdAndDateTimeAfterAndSportTicket(String companyCompanyId, long today, boolean sportTicket, Pageable pageable);
    //searchType: sport
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$today} +inf])")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeAfter(String companyId, String sportId, long today, Pageable pageable);
    //searchType: competition
    @Query("(@company_companyId:{$companyId} @competition_id:{$competitionId}) @dateTime:[{$today} +inf])")
    Page<Event> findByCompanyCompanyIdAndCompetitionIdAndDateTimeAfter(String companyCompanyId, String competitionId, long today, Pageable pageable);
    //searchType: name_contain
    @Query("(@company_companyId:{$companyId} @nameEn:(%$nameEn%)) @dateTime:[{$today} +inf])")
    Page<Event> findByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndDateTimeAfter(String companyId, String nameEn, long today, Pageable pageable);

    @Query("(@company_companyId:{$companyId} @nameEn:(%:nameEn%)) @dateTime:[{$today} +inf]")
    Page<Event> findByNameEnAndDateTimeAfter(String companyId, String nameEn, long today ,Pageable pageable);

    @Query("(@company_companyId:{$companyId} @id:{$id} ")
    Page<Event> findByCompanyCompanyIdAndId(String companyId, String id, Pageable pageable);

    @Query("(@company_companyId:{$companyId})")
    List<Event> findByCompanyCompanyId(String companyId);

    @Query("(@company_companyId:{$companyId} @integrator_Id:{$integratorId})")
    List<Event> findByCompanyCompanyIdAndIntegratorId(String companyId, String integratorId);

    @Query("(@dateTime:[{$dateAfter} +inf])")
    Page<Event> findAllByDateTimeIsAfter(long dateAfter, Pageable pageable);

    @Query("(@city:{$city} @dateTime:[{$dateTime} +inf])")
    Page<Event> findAllByCityAndDateTimeAfter(String city, long today,Pageable pageable);

    @Query("(@company_companyId:{$companyId} @dateTime:[{$startDate} {$endDate}])")
    Page<Event> findAllByCompanyCompanyIdAndDateTimeBetween(String companyId, long startDate, long endDate, Pageable pageable);

    @Query("(@nameEn:(%$name%) @city:{$city} @dateTime:[{$today} +inf])")
    Page<Event> findAllByNameEnAndCityAndDateTimeAfter(String name, String city, long today,Pageable pageable);

    @Query("(@company_companyId:{$companyId} @city:{$city} @dateTime:[{$startDate} {$endDate}])")
    Page<Event> findAllByCompanyCompanyIdAndCityAndDateTimeBetween(String companyId, String city, long startDate, long endDate, Pageable pageable);

    @Query("(@company_companyId:{$companyId} @nameEn:(%$name%) @dateTime:[{$startDate} {$endDate}])")
    Page<Event> findAllByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndDateTimeBetween(String companyId, String name, long startDate, long endDate, Pageable pageable);

    @Query("(@company_companyId:{$companyId} @nameEn:(%$nameEn%) @city:{$city} @dateTime:[{$startDate} {$endDate}])")
    Page<Event> findAllByCompanyCompanyIdAndNameEnContainingIgnoreCaseAndCityAndDateTimeBetween(String companyId, String nameEn, String city, long startDate, long endDate, Pageable pageable);

    //searchType: Team
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$today} +inf]) (@homeId:{$homeId} | @awayId:{$awayId})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndHomeIdOrAwayId(String companyId, String sportId, long today, String homeId, String awayId, Pageable pageable);
    //searchType: Venue
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$today} +inf]) @venue_venueId:{$venueId}")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndVenueVenueId(String companyId, String sportId, long today, String venueId, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$today} +inf]) @id:{$id}")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndId(String companyId, String sportId, long today, String id, Pageable pageable);
    //searchType:Period
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}])")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetween(String companyId, String sportId, long startDate, long endDate, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$today} +inf]) (@homeId:{$homeId} | @awayId:{$awayId}) @venue_venueId:{$venueId}")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeAfterAndHomeIdOrAwayIdAndVenueVenueId(String companyId, String sportId, long today, String homeId, String awayId, String venueId, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}]) (@homeId:{$homeId} | @awayId:{$awayId})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndHomeIdOrAwayId(String companyId, String sportId, long startDate, long endDate, String homeId, String awayId, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}] @venue_venueId:{$venueId})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueId(String companyId, String sportId, long startDate, long endDate, String venueId, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}] @venue_venueId:{$venueId}) (@homeId:{$homeId} | @awayId:{$awayId})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueIdAndHomeIdOrAwayId(String companyId, String sportId, long startDate, long endDate,
                                                                                                   String venueId, String homeId, String awayId, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @venue_venueId:{$venueId} @id:{$id})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndVenueVenueIdAndId(String companyId, String sportId, String venueId, String id, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}] @venue_venueId:{$venueId}) @id:{$id}")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndVenueVenueIdAndId(String companyId, String sportId, long startDate, long endDate,
                                                                                                   String venueId, String id, Pageable pageable);
    @Query("(@company_companyId:{$companyId} @sport_Id:{$sportId}) @dateTime:[{$startDate} {$endDate}] @id:{$id})")
    Page<Event> findByCompanyCompanyIdAndSportIdAndDateTimeBetweenAndId(String companyId, String sportId, long startDate, long endDate, String id, Pageable pageable);
}
