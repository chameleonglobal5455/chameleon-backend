package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.CurrencyConvert;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurrencyConvertRepository extends RedisDocumentRepository<CurrencyConvert, String> {

    Optional<CurrencyConvert> findById(String id);

}
