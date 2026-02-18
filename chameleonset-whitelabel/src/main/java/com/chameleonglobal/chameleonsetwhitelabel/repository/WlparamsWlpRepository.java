package com.chameleonglobal.chameleonsetwhitelabel.repository;

import com.chameleonglobal.chameleonsetwhitelabel.domain.model.WlparamsWlp;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface WlparamsWlpRepository extends JpaRepository<WlparamsWlp, Integer> {

    @Query(value = """
            SELECT wlp
              FROM WlparamsWlp wlp
             WHERE wlp.id.wlpCompany = :wlpCompany
               AND wlp.id.wlpCompanySequence = :wlpCompanySequence
               AND wlp.id.wlpKey = :wlpKey
               AND wlp.id.wlpTopic = :wlpTopic
               AND wlp.id.wlpCode = :wlpCode
            """
    )
    WlparamsWlp findByKey(UUID wlpCompany, Integer wlpCompanySequence, String wlpKey, String wlpTopic, String wlpCode);

    @Transactional
    @Modifying
    @Query(value = "UPDATE wlparams_wlp SET wlp_value = :wlp_value " +
            "WHERE wlp_company = :wlp_company " +
            "  AND wlp_company_sequence = :wlpCompanySequence" +
            "  AND wlp_key = :wlp_key" +
            "  AND wlp_topic = :wlp_topic" +
            "  AND wlp_code = :wlp_code", nativeQuery = true)
    void updateWlparamsWlp(UUID wlp_company, Integer wlpCompanySequence, String wlp_key, String wlp_topic, String wlp_code, String wlp_value);
}
