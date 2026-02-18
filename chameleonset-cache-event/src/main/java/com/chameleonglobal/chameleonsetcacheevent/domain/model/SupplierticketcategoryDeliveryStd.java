package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "supplierticketcategory_delivery_std")
public class SupplierticketcategoryDeliveryStd {
    @EmbeddedId
    private SupplierticketcategoryDeliveryStdId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "std_ticket_company_integrator", referencedColumnName = "stc_company_integrator", nullable = false),
            @JoinColumn(name = "std_ticket_id", referencedColumnName = "stc_id", nullable = false)
    })
    private SupplierticketcategoryStc supplierticketcategoryStc;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "std_delivery_company_integrator", referencedColumnName = "sud_company_integrator", nullable = false),
            @JoinColumn(name = "std_delivery_id", referencedColumnName = "sud_id", nullable = false)
    })
    private SupplierdeliverySud supplierdeliverySud;

    @NotNull
    @Column(name = "std_enabled", nullable = false)
    private Boolean stdEnabled = false;
}