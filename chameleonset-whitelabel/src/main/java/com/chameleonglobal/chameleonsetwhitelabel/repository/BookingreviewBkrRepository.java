package com.chameleonglobal.chameleonsetwhitelabel.repository;

import com.chameleonglobal.chameleonsetwhitelabel.domain.model.BookingreviewBkr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingreviewBkrRepository extends JpaRepository<BookingreviewBkr, Long> {

    @Query("""
            from BookingreviewBkr bkr where bkr.bkrHomolog = true order by bkr.bkrDate
            """)
    List<BookingreviewBkr> findAllBookingreviewBkrHomologged();

}
