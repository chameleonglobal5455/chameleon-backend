package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyCom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CompanyComRepository extends JpaRepository<CompanyCom, Long> {

    @Query("""
            select com
              from CompanyCom com
             where com.comEnabled = true
               and com.id.comSequence = 0
            """)
    List<CompanyCom> findAllMasterCompanyAndEnabled();

    @Query("""
           select com
             from CompanyCom com
            where com.id.comId = :comId
              and com.id.comSequence = :comSequence
           """)
    CompanyCom findByCompanyCom(UUID comId, Long comSequence);

}
