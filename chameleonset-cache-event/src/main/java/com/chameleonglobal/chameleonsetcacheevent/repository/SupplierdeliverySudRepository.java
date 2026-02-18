package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SupplierdeliverySud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SupplierdeliverySudRepository extends JpaRepository<SupplierdeliverySud, Long> {

    @Query("""
           select sud from SupplierdeliverySud sud
            where sud.id.sudCompanyIntegrator = :sudCompanyIntegrator
           """)
    List<SupplierdeliverySud> findBySupplierdeliverySud(UUID sudCompanyIntegrator);

    @Query("""
           select sud from SupplierdeliverySud sud
            where sud.id.sudCompanyIntegrator = :sudCompanyIntegrator
              and sud.sudSupplierid = :sudSupplierid
           """)
    SupplierdeliverySud findBySupplierdeliverySud(UUID sudCompanyIntegrator, String sudSupplierid);

}
