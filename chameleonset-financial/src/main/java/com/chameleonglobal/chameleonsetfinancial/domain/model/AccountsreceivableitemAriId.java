package com.chameleonglobal.chameleonsetfinancial.domain.model;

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
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class AccountsreceivableitemAriId implements Serializable {
    private static final long serialVersionUID = -2204934837451244817L;
    @NotNull
    @Column(name = "ari_accountsreceivable", nullable = false)
    private UUID ariAccountsreceivable;

    @NotNull
    @Column(name = "ari_sequence", nullable = false)
    private Integer ariSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountsreceivableitemAriId entity = (AccountsreceivableitemAriId) o;
        return Objects.equals(this.ariSequence, entity.ariSequence) &&
                Objects.equals(this.ariAccountsreceivable, entity.ariAccountsreceivable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ariSequence, ariAccountsreceivable);
    }

}