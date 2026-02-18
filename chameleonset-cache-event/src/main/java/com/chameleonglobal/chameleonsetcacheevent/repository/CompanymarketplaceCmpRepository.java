package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanymarketplaceCmp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface CompanymarketplaceCmpRepository extends JpaRepository<CompanymarketplaceCmp, Long> {

    @Query("""
        select cmp
          from CompanymarketplaceCmp cmp
         where cmp.companyCom.id.comId = :comId
           and cmp.companyCom.id.comSequence = :comSequence
    """)
    List<CompanymarketplaceCmp> findByCompanymarketplaceCmpOrigin(UUID comId, Integer comSequence);

    @Query("""
           select cmp
              from CompanymarketplaceCmp cmp
            where cmp.companyCom.id.comId = :comId
              and cmp.companyCom.id.comSequence = :comSequence
              and cmp.companyCom1.id.comId = :comId1
              and cmp.companyCom1.id.comSequence = :comSequence1
           """)
    CompanymarketplaceCmp findCompanymarketplaceCmp(UUID comId, Integer comSequence, UUID comId1, Integer comSequence1);

}
