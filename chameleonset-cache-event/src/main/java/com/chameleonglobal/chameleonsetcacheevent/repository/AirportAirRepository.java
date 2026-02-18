package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.AirportAir;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyCom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AirportAirRepository extends JpaRepository<AirportAir, String> {

    @Query(value = """
            SELECT a.*,
                   (
                           6371 * acos(
                               cos(radians(45.4378)) * cos(radians(a.air_latitude)) *\s
                               cos(radians(a.air_longitude) - radians(10.9916)) +\s
                               sin(radians(45.4378)) * sin(radians(a.air_latitude))
                           )
                       ) AS distance_km
               FROM airport_air a
               WHERE
                   (
                       6371 * acos(
                           cos(radians(:airLatitude)) * cos(radians(a.air_latitude)) *
                           cos(radians(a.air_longitude) - radians(:airLongitude)) +
                           sin(radians(:airLatitude)) * sin(radians(a.air_latitude))
                       )
                   ) <= :roundedDistance
               ORDER BY
                   air_order, distance_km
            """, nativeQuery = true)
    List<AirportAir> findAirportRounded(Double airLatitude,  Double airLongitude, int roundedDistance);

}
