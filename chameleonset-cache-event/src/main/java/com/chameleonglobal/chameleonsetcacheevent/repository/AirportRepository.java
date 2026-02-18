package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Airport;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AirportRepository extends RedisDocumentRepository<Airport, String> {

    @Query("(@city:{$city})")
    List<Airport> findByCity(String city);

}
