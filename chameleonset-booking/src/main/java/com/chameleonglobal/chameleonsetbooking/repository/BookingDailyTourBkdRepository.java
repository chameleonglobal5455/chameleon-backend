package com.chameleonglobal.chameleonsetbooking.repository;


import com.chameleonglobal.chameleonsetbooking.domain.model.BookingdailytourBkd;
import com.chameleonglobal.chameleonsetbooking.domain.model.BookinghotelBkh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingDailyTourBkdRepository extends JpaRepository<BookingdailytourBkd, Long> {
}
