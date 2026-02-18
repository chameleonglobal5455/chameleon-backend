package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.CalculatedPrice;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CalculatedPriceRepository extends RedisDocumentRepository<CalculatedPrice, String> {
}
