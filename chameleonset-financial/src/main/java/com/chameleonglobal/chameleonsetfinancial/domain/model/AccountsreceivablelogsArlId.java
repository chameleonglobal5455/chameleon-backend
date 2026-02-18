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
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class AccountsreceivablelogsArlId implements Serializable {
    private static final long serialVersionUID = -1111831013681577765L;
    @NotNull
    @Column(name = "arl_accountsreceivable", nullable = false)
    private UUID arlAccountsreceivable;

    @NotNull
    @Column(name = "arl_date", nullable = false)
    private LocalDateTime arlDate;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountsreceivablelogsArlId entity = (AccountsreceivablelogsArlId) o;
        return Objects.equals(this.arlAccountsreceivable, entity.arlAccountsreceivable) &&
                Objects.equals(this.arlDate, entity.arlDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(arlAccountsreceivable, arlDate);
    }

}