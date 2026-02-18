package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.SupplierdeliverySud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SupplierdeliverySudRepository extends JpaRepository<SupplierdeliverySud, Long> {

    @Query("""
           select sud from SupplierdeliverySud sud where sud.id.sudId = :sudId
           """)
    SupplierdeliverySud findById(UUID sudId);

    @Query("""
           select sud from SupplierdeliverySud sud where sud.id.sudCompanyIntegrator = :sudCompanyIntegrator and sud.id.sudId = :sudId
           """)
    SupplierdeliverySud findById(UUID sudCompanyIntegrator, UUID sudId);

}
