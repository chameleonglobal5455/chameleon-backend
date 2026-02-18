package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableinvoiceAri;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountsreceivableinvoiceAriRepository extends JpaRepository<AccountsreceivableinvoiceAri, UUID> {

    @Transactional
    @Modifying
    @Query(value = "UPDATE accountsreceivableinvoice_ari SET ari_status = :ari_status " +
            "WHERE ari_id = :ari_id", nativeQuery = true)
    void updateAccountsreceivableinvAriStatus(@Param("ari_status") String ari_status, @Param("ari_id") UUID ari_id);

}
