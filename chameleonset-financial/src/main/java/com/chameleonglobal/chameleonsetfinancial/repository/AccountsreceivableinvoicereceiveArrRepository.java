package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableinvoicereceiveArr;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.UUID;

@Repository
public interface AccountsreceivableinvoicereceiveArrRepository extends JpaRepository<AccountsreceivableinvoicereceiveArr, UUID> {

    @Query(value = "SELECT arr FROM AccountsreceivableinvoicereceiveArr arr WHERE arr.id.arrInvoice = :arrInvoice and arr.id.arrSequence = :arrSequence")
    AccountsreceivableinvoicereceiveArr findByArrInvoiceAndArrSequence(UUID arrInvoiceid, Integer arrSequence);

    @Query(value = "SELECT nvl(max(arr.id.arrSequence), 0) FROM AccountsreceivableinvoicereceiveArr arr WHERE arr.id.arrInvoice = :arrInvoice")
    BigInteger getNextSequence(@Param("arrInvoice") UUID arrInvoice);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM accountsreceivableinvoicereceive_arr arr" +
            "             WHERE arr.arr_invoice = :arr_invoice", nativeQuery = true)
    void deleteAllArrByInvoiceId(@Param("arr_invoice") UUID arr_invoice);

}
