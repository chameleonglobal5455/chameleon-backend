package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableAcr;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountsreceivableAcrRepository extends JpaRepository<AccountsreceivableAcr, UUID>, JpaSpecificationExecutor<AccountsreceivableAcr> {

    @Transactional
    @Modifying
    @Query(value = "UPDATE accountsreceivable_acr SET acr_status = :acr_status WHERE acr_id = :acr_id", nativeQuery = true)
    void updateAccountsPayableAcpToStatus(@Param("acr_status") String acr_status, @Param("acr_id") UUID acr_id);

}
