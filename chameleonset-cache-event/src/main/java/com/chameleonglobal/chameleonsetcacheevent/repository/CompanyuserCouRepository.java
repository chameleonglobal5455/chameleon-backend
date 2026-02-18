package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyuserCou;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CompanyuserCouRepository extends JpaRepository<CompanyuserCou, Long> {

    @Query("""
           select cou from CompanyuserCou cou where cou.id.couId = :couId and cou.couEnabled = true
           """)
    CompanyuserCou findByCouId(UUID couId);

}
