package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CountryCtr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryCtrRepository extends JpaRepository<CountryCtr, Long> {

    CountryCtr findByCtrIso2(String ctrIso2);

}
