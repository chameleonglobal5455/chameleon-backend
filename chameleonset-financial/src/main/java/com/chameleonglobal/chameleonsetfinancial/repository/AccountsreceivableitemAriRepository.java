package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountsreceivableitemAri;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface AccountsreceivableitemAriRepository extends JpaRepository<AccountsreceivableitemAri, Long> {

    @Query(value = "SELECT ari " +
            "       FROM AccountsreceivableitemAri ari " +
            "       WHERE ari.ariBooking = :ariBooking ")
    List<AccountsreceivableitemAri> searchByBookingId(@Param("ariBooking") Integer ariBooking);

    @Query(value = "SELECT ari " +
            "       FROM AccountsreceivableitemAri ari " +
            "       WHERE ari.ariBooking = :ariBooking " +
            "       AND ari.ariProductid = :ariProductid" +
            "       AND ari.ariProdtype = :ariProdtype")
    List<AccountsreceivableitemAri> searchByBookingIdSequenceType(@Param("ariBooking") Integer ariBooking,
                                                                  @Param("ariProductid") Integer ariProductid,
                                                                  @Param("ariProdtype") String ariProdtype);

}
