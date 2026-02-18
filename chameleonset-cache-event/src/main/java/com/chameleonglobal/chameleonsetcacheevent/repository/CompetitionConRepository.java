package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompetitionCon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetitionConRepository extends JpaRepository<CompetitionCon, Long> {

    @Query("select con from CompetitionCon con where upper(con.conNameEn) = :conName")
    CompetitionCon findByCompetitionCon(String conName);

}
