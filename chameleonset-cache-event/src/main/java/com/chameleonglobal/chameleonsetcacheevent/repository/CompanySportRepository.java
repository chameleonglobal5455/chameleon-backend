package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.CompanySport;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanySportRepository extends RedisDocumentRepository<CompanySport, String> {

    @Query("(@companyId:{$companyId})")
    CompanySport findByCompanyId(String companyId);

}
