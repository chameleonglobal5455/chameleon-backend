package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "supplierticketcategory_stc")
public class SupplierticketcategoryStc {
    @EmbeddedId
    private SupplierticketcategoryStcId id;

    @MapsId("stcCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stc_company_integrator", nullable = false)
    private CompanyintegratorCin stcCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "stc_supplierid", nullable = false, length = 100)
    private String stcSupplierid;

    @Size(max = 100)
    @NotNull
    @Column(name = "stc_product_type", nullable = false, length = 100)
    private String stcProductType;

    @Size(max = 300)
    @NotNull
    @Column(name = "stc_name_en", nullable = false, length = 300)
    private String stcNameEn;

    @Size(max = 300)
    @Column(name = "stc_name_es", length = 300)
    private String stcNameEs;

    @Size(max = 300)
    @Column(name = "stc_name_fr", length = 300)
    private String stcNameFr;

    @Size(max = 300)
    @Column(name = "stc_name_it", length = 300)
    private String stcNameIt;

    @Size(max = 300)
    @Column(name = "stc_name_pt", length = 300)
    private String stcNamePt;

    @Column(name = "stc_description_en", length = Integer.MAX_VALUE)
    private String stcDescriptionEn;

    @Column(name = "stc_description_es", length = Integer.MAX_VALUE)
    private String stcDescriptionEs;

    @Column(name = "stc_description_fr", length = Integer.MAX_VALUE)
    private String stcDescriptionFr;

    @Column(name = "stc_description_it", length = Integer.MAX_VALUE)
    private String stcDescriptionIt;

    @Column(name = "stc_description_pt", length = Integer.MAX_VALUE)
    private String stcDescriptionPt;

    @OneToMany(mappedBy = "supplierticketcategoryStc")
    private Set<SupplierticketcategoryDeliveryStd> supplierticketcategoryDeliveryStds = new LinkedHashSet<>();

}