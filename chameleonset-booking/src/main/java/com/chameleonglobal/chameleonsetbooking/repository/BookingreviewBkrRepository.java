package com.chameleonglobal.chameleonsetbooking.repository;

import com.chameleonglobal.chameleonsetbooking.domain.model.BookingreviewBkr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingreviewBkrRepository extends JpaRepository<BookingreviewBkr, Long> {

    @Query(value = "SELECT COALESCE(max(bkr.id.bkrSequence), 0) FROM BookingreviewBkr bkr " +
            "where bkr.id.bkrBookingid = :bkrBookingid")
    BigInteger getNextSequence(UUID bkrBookingid);

    @Query("""
           from BookingreviewBkr bkr where bkr.id.bkrBookingid = :bkrBookingid and bkr.id.bkrSequence = :bkrSequence
           """)
    BookingreviewBkr findBookingreviewBkr(UUID bkrBookingid, Integer bkrSequence);

    @Query(value = """
            from BookingreviewBkr bkr where bkr.bkrBookingid.companyuserCou.id.couCompany = :couCompany order by bkr.bkrDate
            """)
    List<BookingreviewBkr> findAllBookingreviewBkr(UUID couCompany);
}
