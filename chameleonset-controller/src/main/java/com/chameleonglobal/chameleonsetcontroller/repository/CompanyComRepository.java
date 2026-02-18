package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyCom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Repository
public interface CompanyComRepository  extends JpaRepository<CompanyCom, Long> {

    @Query("""
           select com from CompanyCom com where com.id.comId = :comId and com.id.comSequence = :comSequence
           """)
    CompanyCom findCompanyCom(UUID comId, Integer comSequence);

    @Query("""
           select com from CompanyCom com where com.id.comId = :comId and com.id.comSequence > 0
           """)
    List<CompanyCom> findCompanyComB2B(UUID comId);

    @Query("""
           select com from CompanyCom com where com.id.comId != :comId and com.id.comSequence = 0
           """)
    List<CompanyCom> findCompanyComB2BWL(UUID comId);

    @Query(value = "SELECT COALESCE(max(com.id.comSequence), 0) FROM CompanyCom com " +
            "where com.id.comId = :comId")
    BigInteger getNextSequence(UUID comId);
}
