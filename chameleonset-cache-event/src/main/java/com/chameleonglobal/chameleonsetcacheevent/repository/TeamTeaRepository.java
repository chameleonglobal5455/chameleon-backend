package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.TeamTea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamTeaRepository extends JpaRepository<TeamTea, String> {

    @Query("select tea from TeamTea tea where upper(tea.teaName) = :teaName")
    List<TeamTea> findTeamTea(String teaName);

}
