package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableinvoicereceiveattachAra;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;

@Repository
public interface AccountsreceivableinvoicereceiveattachAraRepository extends JpaRepository<AccountsreceivableinvoicereceiveattachAra, Long> {

    @Query("SELECT ara " +
            " FROM AccountsreceivableinvoicereceiveattachAra ara " +
            "WHERE ara.id.araInvoice = :araInvoiceid")
    List<AccountsreceivableinvoicereceiveattachAra> findAllAttachByInvoiceId(UUID araInvoiceid);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM accountsreceivableinvoicereceiveattach_ara ara" +
            "             WHERE ara.ara_invoice = :ara_invoice", nativeQuery = true)
    void deleteAllAttachsByInvoiceId(@Param("ARA_INVOICEID") UUID ara_invoice);

    @Query("SELECT ara " +
            " FROM AccountsreceivableinvoicereceiveattachAra ara " +
            "WHERE ara.id.araInvoice = :araInvoice " +
            "  AND ara.id.araReceive = :araReceive")
    List<AccountsreceivableinvoicereceiveattachAra> findAllAttachByInvoiceReceiveId(UUID araInvoice, Integer araReceive);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM accountsreceivableinvoicereceiveattach_ara ara" +
            "             WHERE ara.ara_invoice = :ara_invoice" +
            "               AND ara.ara_receive = :ara_receive", nativeQuery = true)
    void deleteAllAttachsByInvoiceReceiveId(@Param("ara_invoice") UUID ara_invoice,
                                            @Param("ara_receive") Integer ara_receive);

    @Query(value = "SELECT nvl(max(ara.id.araSequence), 0) " +
            "         FROM AccountsreceivableinvoicereceiveattachAra ara " +
            "        WHERE ara.id.araReceive = :araReceive " +
            "          AND ara.id.araInvoice = :araInvoice")
    BigInteger getNextSequence(@Param("araReceive") Integer araReceive,
                               @Param("araInvoice") UUID araInvoice);

    @Query(value = "SELECT apa " +
            "       FROM AccountsreceivableinvoicereceiveattachAra apa " +
            "       WHERE apa.id.araInvoice = :araInvoice " +
            "       AND apa.id.araReceive = :araReceive" +
            "       AND apa.id.araSequence = :araSequence")
    AccountsreceivableinvoicereceiveattachAra searchAra(@Param("araInvoice") UUID araInvoice,
                                                        @Param("araReceive") Integer araReceive,
                                                        @Param("araSequence") Integer araSequence);
}
