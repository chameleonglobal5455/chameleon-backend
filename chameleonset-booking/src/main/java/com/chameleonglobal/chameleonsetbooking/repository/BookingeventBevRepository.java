package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.BookingeventBev;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingeventBevRepository extends JpaRepository<BookingeventBev, Long> {
}
