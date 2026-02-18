package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.ContactusCus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactusCusRepository extends JpaRepository<ContactusCus, Long> {



}
