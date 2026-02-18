package com.chameleonglobal.chameleonsetsearchengine.repository;

import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyCom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CompanyComRepository extends JpaRepository<CompanyCom, Long> {

    @Query("""
           select com
             from CompanyCom com
            where com.id.comId = :comId
              and com.id.comSequence = :comSequence
              and com.comEnabled = true
           """)
    CompanyCom findByCompanyCom(UUID comId, Long comSequence);

}
