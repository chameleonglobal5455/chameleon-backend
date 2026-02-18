package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliercompetitionmapScm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SuppliercompetitionmapScmRepository extends JpaRepository<SuppliercompetitionmapScm, String> {

    @Query("""
          select sco
            from SuppliercompetitionSco sco
           where sco.id.scoCompanyIntegrator = :scoCompanyIntegrator
             and sco.id.scoSuppliercompetition = :scoSuppliercompetition
          """)
    SuppliercompetitionmapScm findSuppliercompetitionmapScm(UUID scoCompanyIntegrator, String scoSuppliercompetition);

    @Query("""
      select scm
        from SuppliercompetitionmapScm scm
       where scm.id.scmCompanyIntegrator = :scoCompanyIntegrator
      """)
    List<SuppliercompetitionmapScm> findSuppliercompetitionsmapScm(UUID scoCompanyIntegrator);
}
