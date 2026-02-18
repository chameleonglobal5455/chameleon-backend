package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.VwTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface VwTeamRepository extends JpaRepository<VwTeam, UUID> {
    @Query("SELECT DISTINCT v FROM VwTeam v WHERE v.id.eveSport = :eveSport AND LOWER(v.teaName) LIKE LOWER(CONCAT('%', :teaName, '%'))")
    List<VwTeam> findDistinctByEveSportAndTeaNameContainingIgnoreCase(@Param("eveSport") UUID eveSport, @Param("teaName") String teaName);
}
