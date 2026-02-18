package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends RedisDocumentRepository<Event, String> {

    @Query("(@company_companyId:{$companyId} @id:{$id})")
    Event findByCompanyCompanyIdAndId(String companyId, String id);

}
