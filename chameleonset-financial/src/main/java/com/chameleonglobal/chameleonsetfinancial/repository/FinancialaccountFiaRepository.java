package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.FinancialaccountFia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FinancialaccountFiaRepository extends JpaRepository<FinancialaccountFia, Long> {

    @Query("""
           select fia from FinancialaccountFia fia
            where fia.companyCom.id.comId = :comId and fia.companyCom.id.comSequence = :comSequence
           """)
    FinancialaccountFia findByCompany(UUID comId, Integer comSequence);

    @Query("""
           select fia from FinancialaccountFia fia
            where fia.fiaIntegrator.id = :fiaIntegrator
           """)
    FinancialaccountFia findByIntegrator(UUID fiaIntegrator);

    @Query("""
           select fia from FinancialaccountFia fia
            where fia.companyuserCou.id.couCompany = :couCompany
              and fia.companyuserCou.id.couCompanySeq = :couCompanySeq
              and fia.companyuserCou.id.couId = :couId
           """)
    FinancialaccountFia findByCompanyUser(UUID couCompany, Integer couCompanySeq, UUID couId);

}
