package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliercountrySct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SuppliercountrySctRepository extends JpaRepository<SuppliercountrySct, String> {

    @Query("""
           select sct from SuppliercountrySct sct
            where sct.id.sctCompanyIntegrator = :sctCompanyIntegrator
              and sct.id.sctSuppliercountry = :sctSuppliercountry
           """)
    SuppliercountrySct findBySctCountry(UUID sctCompanyIntegrator, String sctSuppliercountry);

    @Query("""
           select sct from SuppliercountrySct sct
            where sct.id.sctCompanyIntegrator = :sctCompanyIntegrator
              and sct.sctSuppliercountryid2 = :sctSuppliercountryid2
           """)
    SuppliercountrySct findBySctCountryByID2(UUID sctCompanyIntegrator, String sctSuppliercountryid2);
}
