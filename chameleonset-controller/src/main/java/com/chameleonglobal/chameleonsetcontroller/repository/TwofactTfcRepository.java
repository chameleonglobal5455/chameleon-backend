package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.TwofactTfc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TwofactTfcRepository extends JpaRepository<TwofactTfc, Long> {

    @Query("""
           select tfc from TwofactTfc tfc
            where tfc.tfcValidated = false
              and tfc.id.tfcCompany = :companyId
              and tfc.id.tfcCompanySequence = :companySequence
              and tfc.tfcPhone = :tfcPhone
           """)
    TwofactTfc findByPhone(UUID companyId, int companySequence, String tfcPhone);

    @Query("""
            select tfc from TwofactTfc tfc
              where tfc.tfcValidated = false
                and tfc.id.tfcCompany = :companyId
                and tfc.id.tfcCompanySequence = :tfcCompanySequence
                and tfc.tfcPhone = :tfcPhone
                and tfc.tfcRegistercode = :tfcRegistercode
            """)
    TwofactTfc findByTfcCellphoneAndTfcValidatedUnEnabledaAndTfcRegisterCode(
            UUID companyId, int tfcCompanySequence, String tfcPhone, String tfcRegistercode
    );
}
