package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.BookingflightBfl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingflightBflRepository extends JpaRepository<BookingflightBfl, Long> {
}
