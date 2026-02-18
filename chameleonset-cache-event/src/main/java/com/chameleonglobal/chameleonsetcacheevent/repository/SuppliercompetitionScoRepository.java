package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliercompetitionSco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SuppliercompetitionScoRepository extends JpaRepository<SuppliercompetitionSco, Long> {

    @Query("""
           select sco
             from SuppliercompetitionSco sco
            where sco.id.scoCompanyIntegrator = :scoCompanyIntegrator
              and sco.id.scoSuppliercompetition = :scoSuppliercompetition""")
    SuppliercompetitionSco findBySuppliercompetitionSco(UUID scoCompanyIntegrator, String scoSuppliercompetition);

    @Query("""
           select sco
             from SuppliercompetitionSco sco
            where sco.id.scoCompanyIntegrator = :scoCompanyIntegrator""")
    List<SuppliercompetitionSco> findByIntegrator(UUID scoCompanyIntegrator);

}
