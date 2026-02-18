package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Competition;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Competitions;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetitionsRepository extends RedisDocumentRepository<Competitions, String> {

    Competitions findByCompanyId(String companyId);
}
