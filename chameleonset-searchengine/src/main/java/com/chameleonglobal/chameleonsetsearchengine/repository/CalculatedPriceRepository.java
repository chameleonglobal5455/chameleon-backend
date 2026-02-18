package com.chameleonglobal.chameleonsetsearchengine.repository;

import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CalculatedPrice;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalculatedPriceRepository extends RedisDocumentRepository<CalculatedPrice, String> {
}
