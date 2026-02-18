package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyuserCou;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.UUID;

@Repository
public interface CompanyuserCouRepository extends JpaRepository<CompanyuserCou, Long> {

    @Query("""
           select cou from CompanyuserCou cou where cou.couUsername = :couUsername
           """)
    CompanyuserCou findByCouUsername(@Param("couUsername") String couUsername);

    @Query("""
           select cou from CompanyuserCou cou where cou.couEmail = :couEmail
           """)
    CompanyuserCou findByCouEmail(@Param("couEmail") String couEmail);

    @Query("""
           select cou
             from CompanyuserCou cou
            where cou.id.couCompany = :couCompany
              and cou.couUsername = :couUsername
              and cou.couEnabled = true
           """)
    CompanyuserCou findLogin(UUID couCompany, String couUsername);

    @Query("""
           select cou
             from CompanyuserCou cou
            where cou.id.couCompany = :couCompany
              and cou.id.couCompanySeq = :couCompanySeq
              and cou.couEmail = :couEmail
              and cou.couEnabled = true
           """)
    CompanyuserCou findLoginByEmail(UUID couCompany, Integer couCompanySeq,  String couEmail);

    @Query("""
           select cou
             from CompanyuserCou cou
            where cou.id.couCompany = :couCompany
              and cou.id.couCompanySeq = :couCompanySeq
              and cou.id.couId = :couId
              and cou.couEnabled = true
           """)
    CompanyuserCou findLoginById(UUID couCompany, Integer couCompanySeq, UUID couId);

}
