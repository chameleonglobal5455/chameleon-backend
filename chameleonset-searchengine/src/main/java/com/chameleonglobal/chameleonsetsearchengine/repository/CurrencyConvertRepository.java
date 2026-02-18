package com.chameleonglobal.chameleonsetsearchengine.repository;

import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CurrencyConvert;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurrencyConvertRepository extends RedisDocumentRepository<CurrencyConvert, String> {

    Optional<CurrencyConvert> findById(String id);

}
