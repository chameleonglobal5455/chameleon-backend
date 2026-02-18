package com.chameleonglobal.chameleonsetfinancial.repository;

import com.chameleonglobal.chameleonsetfinancial.domain.model.AccountspayablepaymentApp;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Repository
public interface AccountspayablepaymentAppRepository extends JpaRepository<AccountspayablepaymentApp, Long> {

    @Query(value = "SELECT nvl(max(app.id.appSequence), 0) FROM AccountspayablepaymentApp app WHERE app.id.appAccountspayable = :appAccountspayable")
    BigInteger getNextSequence(@Param("appAccountspayable") UUID appAccountspayable);

    @Query(value = "SELECT app " +
            "       FROM AccountspayablepaymentApp app " +
            "       WHERE app.id.appAccountspayable = :appAccountspayable " +
            "       AND app.id.appSequence = :appSequence")
    AccountspayablepaymentApp searchApp(@Param("appAccountspayable") UUID appAccountspayable,
                                        @Param("appSequence") Integer appSequence);

    @Modifying
    @Transactional
    @Query("UPDATE AccountspayablepaymentApp app " +
            "  SET app.appCreate = :appCreate" +
            "    , app.appDuedate = :appDuedate" +
            "    , app.appStatus = :appStatus" +
            "    , app.appType = :appType" +
            "    , app.appCurrency = :appCurrency" +
            "    , app.appAmount = :appAmount" +
            "    , app.appInvoice = :appInvoice" +
            "    , app.appDescription = :appDescription " +
            "WHERE app.id.appAccountspayable = :appAccountspayabl " +
            "  AND app.id.appSequence = :appSequence")
    void updateAccountspayablepaymentApp(@Param("appAccountspayabl") UUID appAccountspayabl,
                                         @Param("appSequence") Integer appSequence,
                                         @Param("appCreate") LocalDate appCreate,
                                         @Param("appDuedate") LocalDate appDuedate,
                                         @Param("appStatus") String appStatus,
                                         @Param("appType") String appType,
                                         @Param("appCurrency") String appCurrency,
                                         @Param("appAmount") Double appAmount,
                                         @Param("appInvoice") String appInvoice,
                                         @Param("appDescription") String appDescription);
}
