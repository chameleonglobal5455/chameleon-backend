package com.chameleonglobal.chameleonsetcacheevent.repository;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.SuppliervenuemapSvm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SuppliervenuemapSvmRepository extends JpaRepository<SuppliervenuemapSvm, String> {

    @Query("""
           select svm
             from SuppliervenuemapSvm svm
            where svm.id.svmCompanyIntegrator = :svmCompanyIntegrator
              and svm.id.svmSuppliervenue = :svmSuppliervenue
           """)
    SuppliervenuemapSvm findBySuppliervenuemapId(UUID svmCompanyIntegrator, String svmSuppliervenue);

    @Query("""
           select svm
             from SuppliervenuemapSvm svm
            where svm.id.svmCompanyIntegrator = :svmCompanyIntegrator
            order by svm.id.svmSuppliervenue
           """)
    List<SuppliervenuemapSvm> findBySvmCompanyIntegrator(UUID svmCompanyIntegrator);

}
