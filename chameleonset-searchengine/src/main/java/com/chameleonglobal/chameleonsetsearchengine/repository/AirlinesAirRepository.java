package com.chameleonglobal.chameleonsetsearchengine.repository;

import com.chameleonglobal.chameleonsetsearchengine.domain.model.AirlinesAir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AirlinesAirRepository extends JpaRepository<AirlinesAir, Long> {

    @Query("""
            select air from AirlinesAir air where air.airIata = :airIata
            """)
    AirlinesAir findByIata(String airIata);

}
