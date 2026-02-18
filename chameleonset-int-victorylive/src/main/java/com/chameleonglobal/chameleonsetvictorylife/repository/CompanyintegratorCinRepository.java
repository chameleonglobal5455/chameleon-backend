package com.chameleonglobal.chameleonsetvictorylife.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Repository
@Transactional(readOnly = true)
public interface CompanyintegratorCinRepository extends JpaRepository<com.chameleonglobal.chameleonsetvictorylife.domain.model.CompanyintegratorCin, Long> {
    @Query("""
           select cin
             from CompanyintegratorCin cin
            where cin.cinEnabled = true
              and cin.companyCom.id.comId = :companyComId
              and cin.cinSupplierhubid = :cinSupplierhubid
           """)
    com.chameleonglobal.chameleonsetvictorylife.domain.model.CompanyintegratorCin findById(UUID companyComId, String cinSupplierhubid);
}