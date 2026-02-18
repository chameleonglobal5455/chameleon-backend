package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableinvoiceitemAri;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountsreceivableinvoiceitemAriRepository extends JpaRepository<AccountsreceivableinvoiceitemAri, UUID> {

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM public.accountsreceivableinvoiceitem_ari ari" +
            "             WHERE ari.ari_invoice = :ari_invoice", nativeQuery = true)
    void deleteAllAriByInvoiceId(@Param("ari_invoice") UUID invoiceid);

}
