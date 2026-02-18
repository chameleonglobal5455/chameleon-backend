package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Sport;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.SportTeam;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SportTeamRepository extends RedisDocumentRepository<SportTeam, String> {

    @Query("(@companyId:{$companyId})")
    SportTeam findByCompanyId(String companyId);
}
