package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountspayableAcp;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface AccountspayableAcpRepository extends JpaRepository<AccountspayableAcp, UUID>, JpaSpecificationExecutor<AccountspayableAcp> {

    @Transactional
    @Modifying
    @Query(value = "UPDATE accountspayable_acp SET acp_duedate = :acp_duedate " +
            "WHERE acp_id = :acp_id", nativeQuery = true)
    void updateAccountsPayableAcpToDueDate(@Param("acp_id") UUID acpId,
                                           @Param("acp_duedate") LocalDate acpDueDate);

    @Transactional
    @Modifying
    @Query(value = "UPDATE accountspayable_acp SET acp_status = :acp_status " +
            "WHERE acp_id = :acp_id", nativeQuery = true)
    void updateAccountsPayableAcpToStatus(@Param("acp_status") String acpStatus,
                                          @Param("acp_id") UUID acp_id);

}
