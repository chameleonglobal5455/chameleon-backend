package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class SupplierticketcategoryDeliveryStdId implements Serializable {
    private static final long serialVersionUID = 2944900618229937528L;
    @NotNull
    @Column(name = "std_ticket_company_integrator", nullable = false)
    private UUID stdTicketCompanyIntegrator;

    @NotNull
    @Column(name = "std_ticket_id", nullable = false)
    private UUID stdTicketId;

    @NotNull
    @Column(name = "std_delivery_company_integrator", nullable = false)
    private UUID stdDeliveryCompanyIntegrator;

    @NotNull
    @Column(name = "std_delivery_id", nullable = false)
    private UUID stdDeliveryId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        SupplierticketcategoryDeliveryStdId entity = (SupplierticketcategoryDeliveryStdId) o;
        return Objects.equals(this.stdTicketCompanyIntegrator, entity.stdTicketCompanyIntegrator) &&
                Objects.equals(this.stdDeliveryId, entity.stdDeliveryId) &&
                Objects.equals(this.stdTicketId, entity.stdTicketId) &&
                Objects.equals(this.stdDeliveryCompanyIntegrator, entity.stdDeliveryCompanyIntegrator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stdTicketCompanyIntegrator, stdDeliveryId, stdTicketId, stdDeliveryCompanyIntegrator);
    }

}