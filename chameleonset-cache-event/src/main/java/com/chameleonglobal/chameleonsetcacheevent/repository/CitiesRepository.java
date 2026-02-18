package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Cities;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitiesRepository extends RedisDocumentRepository<Cities, String> {

    Cities findByCompanyId(String companyId);

}
