package com.chameleonglobal.chameleonsetpaymentgateway.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.beans.ConstructorProperties;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "company_com")
@AllArgsConstructor
@NoArgsConstructor
public class CompanyCom {
    @EmbeddedId
    private CompanyComId id;

    @Size(max = 300)
    @NotNull
    @Column(name = "com_name", nullable = false, length = 300)
    private String comName;

    @NotNull
    @Column(name = "com_enabled", nullable = false)
    private Boolean comEnabled = false;

    @Size(max = 15)
    @Column(name = "com_paymentgateway", length = 15)
    private String comPaymentgateway;

    @OneToMany(mappedBy = "companyCom")
    private Set<CompanyintegratorCin> companyintegratorCins = new LinkedHashSet<>();

    @ConstructorProperties({"id"})
    public CompanyCom(final CompanyComId id) {
        this.id = id;
    }

}