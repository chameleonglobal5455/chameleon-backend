package com.chameleonglobal.chameleonsetwhitelabel.repository;

import com.chameleonglobal.chameleonsetwhitelabel.domain.model.CompanyCom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Repository
@Transactional(readOnly = true)
public interface CompanyComRepository extends JpaRepository<CompanyCom, Long> {

    @Query(value = """
            SELECT com
              FROM CompanyCom com
             WHERE com.comDomainname = :comDomainName
               AND com.comEnabled = true"""
        )
    CompanyCom findByDomainName(@Param("comDomainName") String comDomainName);

    @Query(value = """
            SELECT com
              FROM CompanyCom com
             WHERE com.id.comId = :comId
               AND com.id.comSequence = 0
               AND com.comEnabled = true"""
        )
    CompanyCom findByHash(@Param("comId") UUID comId);

}
