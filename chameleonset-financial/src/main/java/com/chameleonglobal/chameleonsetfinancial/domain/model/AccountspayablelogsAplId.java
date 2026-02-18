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
public class AccountspayablelogsAplId implements Serializable {
    private static final long serialVersionUID = 9164828098289886138L;
    @NotNull
    @Column(name = "apl_accountspayable", nullable = false)
    private UUID aplAccountspayable;

    @NotNull
    @Column(name = "api_date", nullable = false)
    private LocalDateTime apiDate;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountspayablelogsAplId entity = (AccountspayablelogsAplId) o;
        return Objects.equals(this.apiDate, entity.apiDate) &&
                Objects.equals(this.aplAccountspayable, entity.aplAccountspayable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiDate, aplAccountspayable);
    }

}