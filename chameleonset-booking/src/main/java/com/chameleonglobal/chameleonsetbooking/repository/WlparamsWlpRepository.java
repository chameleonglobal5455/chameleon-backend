package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.WlparamsWlp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;
import java.util.UUID;

@Repository
public interface WlparamsWlpRepository extends JpaRepository<WlparamsWlp, String> {

    @Query("""
           select wlp
             from WlparamsWlp wlp
            where wlp.id.wlpCompany = :wlpCompany
              and wlp.id.wlpCompanySequence = :wlpCompanySequence
           """)
    Set<WlparamsWlp> findByWlparamsWlp(UUID wlpCompany, int wlpCompanySequence);

}
