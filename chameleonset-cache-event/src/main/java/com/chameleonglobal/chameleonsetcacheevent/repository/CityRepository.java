package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.City;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Competition;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityRepository extends RedisDocumentRepository<City, String> {

    Page<City> findByCompanyId(String companyId, Pageable pageable);
}
