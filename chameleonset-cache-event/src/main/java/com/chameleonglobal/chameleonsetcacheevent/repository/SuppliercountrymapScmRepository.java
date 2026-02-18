package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliercountrymapScm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SuppliercountrymapScmRepository extends JpaRepository<SuppliercountrymapScm, String> {

    @Query("""
           select scm from SuppliercountrymapScm scm
            where scm.id.scmCompanyIntegrator = :scmCompanyIntegrator
              and scm.id.scmSuppliercountry = :scmSuppliercountry
           """)
    SuppliercountrymapScm findSuppliercountrymapScm(UUID scmCompanyIntegrator, String scmSuppliercountry);

}
