package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.CompetitionTeam;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.CompetitionsTeam;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetitionsTeamRepository extends RedisDocumentRepository<CompetitionsTeam, String> {

    @Query("(@companyId:{$companyId})")
    CompetitionsTeam findByCompanyId(String companyId);
}
