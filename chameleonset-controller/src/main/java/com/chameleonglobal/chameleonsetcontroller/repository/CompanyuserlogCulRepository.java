package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyuserlogCul;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyuserlogCulRepository extends JpaRepository<CompanyuserlogCul, Long> {

}
