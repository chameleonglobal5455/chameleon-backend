package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SupplierteamSte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SupplierteamSteRepository extends JpaRepository<SupplierteamSte, String> {

    @Query("""
           select ste
             from SupplierteamSte ste
            where ste.id.steCompanyIntegrator = :steCompanyIntegrator
              and ste.id.steSupplierteam = :steSupplierteam
           """)
    SupplierteamSte findSupplierteamSte(UUID steCompanyIntegrator, String steSupplierteam);

    @Query("""
           select ste
             from SupplierteamSte ste
            where ste.id.steCompanyIntegrator = :steCompanyIntegrator
           """)
    List<SupplierteamSte> findByIntegrator(UUID steCompanyIntegrator);
}
