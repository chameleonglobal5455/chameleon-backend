package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.BookingBok;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookingBokRepository extends JpaRepository<BookingBok, UUID> {

    @Query("""
           select bok from BookingBok bok
            where bok.companyuserCou.id.couCompany = :companyId
              and bok.companyuserCou.id.couId = :userId
              and bok.id = :id
           """)
    BookingBok findBookingBok(UUID companyId, UUID userId, UUID id);

    @Query("""
           select bok from BookingBok bok
            where bok.companyuserCou.id.couCompany = :companyId
              and bok.companyuserCou.id.couId = :userId
            order by bok.bokCreate
           """)
    
    Page<BookingBok> findMyBookings(UUID companyId, UUID userId, Pageable pageable);
}