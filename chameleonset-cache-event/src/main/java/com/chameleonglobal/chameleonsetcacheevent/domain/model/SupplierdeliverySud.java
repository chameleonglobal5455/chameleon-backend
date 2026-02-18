package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "supplierdelivery_sud")
public class SupplierdeliverySud {
    @EmbeddedId
    private SupplierdeliverySudId id;

    @MapsId("sudCompanyIntegrator")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sud_company_integrator", nullable = false)
    private CompanyintegratorCin sudCompanyIntegrator;

    @Size(max = 100)
    @NotNull
    @Column(name = "sud_supplierid", nullable = false, length = 100)
    private String sudSupplierid;

    @Size(max = 300)
    @NotNull
    @Column(name = "sud_name_en", nullable = false, length = 300)
    private String sudNameEn;

    @Size(max = 300)
    @Column(name = "sud_name_es", length = 300)
    private String sudNameEs;

    @Size(max = 300)
    @Column(name = "sud_name_fr", length = 300)
    private String sudNameFr;

    @Size(max = 300)
    @Column(name = "sud_name_it", length = 300)
    private String sudNameIt;

    @Size(max = 300)
    @Column(name = "sud_name_pt", length = 300)
    private String sudNamePt;

    @Column(name = "sud_description_en", length = Integer.MAX_VALUE)
    private String sudDescriptionEn;

    @Column(name = "sud_description_es", length = Integer.MAX_VALUE)
    private String sudDescriptionEs;

    @Column(name = "sud_description_fr", length = Integer.MAX_VALUE)
    private String sudDescriptionFr;

    @Column(name = "sud_description_it", length = Integer.MAX_VALUE)
    private String sudDescriptionIt;

    @Column(name = "sud_description_pt", length = Integer.MAX_VALUE)
    private String sudDescriptionPt;

    @Size(max = 3)
    @Column(name = "sud_currency", length = 3)
    private String sudCurrency;

    @NotNull
    @Column(name = "sud_amount", nullable = false)
    private Double sudAmount;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "sud_required", nullable = false)
    private Boolean sud_required = false;

    @Column(name = "sud_tax")
    private Double sudTax;

    @Column(name = "sud_vat")
    private Double sudVat;

    @OneToMany(mappedBy = "supplierdeliverySud")
    private Set<SupplierticketcategoryDeliveryStd> supplierticketcategoryDeliveryStds = new LinkedHashSet<>();

}