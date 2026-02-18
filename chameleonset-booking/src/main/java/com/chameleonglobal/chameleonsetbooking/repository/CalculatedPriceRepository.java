package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.redis.om.spring.repository.RedisDocumentRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CalculatedPriceRepository extends RedisDocumentRepository<CalculatedPrice, String> {

    @Query("(@id:{$id})")
    Optional<CalculatedPrice> findById(String id);

}
