package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountspayableattachApa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.UUID;

@Repository
public interface AccountspayableattachApaRepository extends JpaRepository<AccountspayableattachApa, Long> {

    @Query(value = "SELECT nvl(max(apa.id.apaSequence), 0) FROM AccountspayableattachApa apa " +
            "WHERE apa.id.apaAccountspayable = :apaAccountspayable and apa.id.apaPaymentid = :apaPaymentid")
    BigInteger getNextSequence(@Param("apaAccountspayable") UUID apaAccountspayable,
                               @Param("apaPaymentid") Integer apaPaymentid);

    @Transactional
    @Modifying
    @Query("DELETE FROM AccountspayableattachApa apa " +
            "     WHERE apa.id.apaAccountspayable = :apaAccountspayable " +
            "       AND apa.id.apaPaymentid = :apaPaymentid")
    void deleteAllAccountspayableattachApa(@Param("apaAccountspayable") UUID apaAccountspayable,
                                           @Param("apaPaymentid") Integer apaPaymentid);

    @Query(value = "SELECT apa " +
            "       FROM AccountspayableattachApa apa " +
            "       WHERE apa.id.apaAccountspayable = :apaAccountspayable " +
            "       AND apa.id.apaPaymentid = :apaPaymentid" +
            "       AND apa.id.apaSequence = :apaSequence")
    AccountspayableattachApa searchApa(@Param("apaAccountspayable") UUID apaAccountspayable,
                                       @Param("apaPaymentid") Integer apaPaymentid,
                                       @Param("apaSequence") Integer apaSequence);

}
