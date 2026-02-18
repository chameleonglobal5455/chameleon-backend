package com.chameleonglobal.chameleonsetcontroller.repository;

import com.chameleonglobal.chameleonsetcontroller.domain.model.BookingBok;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookingBokRepository extends JpaRepository<BookingBok, Long> {

    @Query("""
            from BookingBok bok where bok.companyuserCou.id.couCompany = :couCompany and bok.companyuserCou.id.couCompanySeq = :couCompanySeq
            """)
    List<BookingBok> findAllBookingBok(UUID couCompany, Integer couCompanySeq);

    @Query("""
            from BookingBok bok where bok.companyuserCou.id.couCompany = :couCompany and bok.companyuserCou.id.couCompanySeq = :couCompanySeq
             and bok.companyuserCou.id.couId = :couId
            """)
    List<BookingBok> findAllBookingBokUser(UUID couCompany, Integer couCompanySeq, UUID couId);

}
