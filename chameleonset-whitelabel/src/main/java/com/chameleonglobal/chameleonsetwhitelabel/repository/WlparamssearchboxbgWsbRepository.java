package com.chameleonglobal.chameleonsetwhitelabel.repository;

import com.chameleonglobal.chameleonsetwhitelabel.domain.model.WlparamssearchboxbgWsb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Repository
public interface WlparamssearchboxbgWsbRepository extends JpaRepository<WlparamssearchboxbgWsb, Integer> {

    @Query("""
            select wsb from WlparamssearchboxbgWsb wsb where wsb.id.wsbCompany = :wsbCompany and wsb.id.wsbCompanySequence = :wsbCompanySequence
            """)
    List<WlparamssearchboxbgWsb> findAllSlider(UUID wsbCompany, int wsbCompanySequence);

    @Query("""
            select wsb from WlparamssearchboxbgWsb wsb
             where wsb.id.wsbCompany = :wsbCompany 
               and wsb.id.wsbCompanySequence = :wsbCompanySequence
               and wsb.id.wsbSequence = :wsbSequence
            """)
    WlparamssearchboxbgWsb findAllSliderItem(UUID wsbCompany, int wsbCompanySequence, int wsbSequence);

    @Query(value = "SELECT COALESCE(max(wsb.id.wsbSequence), 0) FROM WlparamssearchboxbgWsb wsb " +
            "where wsb.id.wsbCompany = :wsbCompany and wsb.id.wsbCompanySequence = :wsbCompanySequence")
    BigInteger getNextSequence(UUID wsbCompany, int wsbCompanySequence);

}
