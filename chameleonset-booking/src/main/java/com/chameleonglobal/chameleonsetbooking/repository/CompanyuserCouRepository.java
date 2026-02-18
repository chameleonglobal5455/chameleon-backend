package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.CompanyuserCou;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CompanyuserCouRepository extends JpaRepository<CompanyuserCou, Long> {

    @Query("""
            select cou from CompanyuserCou cou 
             where cou.id.couCompany = :couCompany 
               and cou.id.couId = :couId 
               and cou.couEnabled = true
            """)
    CompanyuserCou findByCompanyuserCou(UUID couCompany, UUID couId);

    @Query("""
            select cou from CompanyuserCou cou where cou.id.couId = :couId and cou.couEnabled = true
            """)
    CompanyuserCou findByCouId(UUID couId);

}
