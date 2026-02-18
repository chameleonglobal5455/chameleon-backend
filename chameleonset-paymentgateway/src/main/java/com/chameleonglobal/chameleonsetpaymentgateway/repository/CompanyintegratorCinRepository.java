package com.chameleonglobal.chameleonsetpaymentgateway.repository;

import com.chameleonglobal.chameleonsetpaymentgateway.domain.model.CompanyintegratorCin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CompanyintegratorCinRepository extends JpaRepository<CompanyintegratorCin, Long> {

    @Query("""
            select cin
              from CompanyintegratorCin cin
             where cin.companyCom.id.comId = :comId
               and cin.companyCom.id.comSequence = 0
               and cin.cinSupplierhubid = :cinSupplierhubid
               and cin.companyCom.comEnabled = true
          """)
    CompanyintegratorCin findByComId(UUID comId, String cinSupplierhubid);

}
