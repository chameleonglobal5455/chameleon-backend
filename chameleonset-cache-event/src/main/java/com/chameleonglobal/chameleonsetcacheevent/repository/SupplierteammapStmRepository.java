package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SupplierteammapStm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SupplierteammapStmRepository extends JpaRepository<SupplierteammapStm, Long> {

//    @Query("select stm from SupplierteammapStm stm where stm.id.stmSupplierhubid = :stmSupplierhubid and upper(stm.id.stmSupplierteam) = :stmSupplierteam")
//    SupplierteammapStm findSupplierteammapStm(String stmSupplierhubid, String stmSupplierteam);

    @Query("""
           select stm
             from SupplierteammapStm stm
            where stm.id.stmCompanyIntegrator = :stmCompanyIntegrator
              and stm.id.stmSupplierteam = :stmSupplierteam                     
           """)
    SupplierteammapStm findSupplierteammapStm(UUID stmCompanyIntegrator, String stmSupplierteam);
}
