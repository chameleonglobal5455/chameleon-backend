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
public class AccountspayableitemApiId implements Serializable {
    private static final long serialVersionUID = -3007660368612558988L;
    @NotNull
    @Column(name = "api_accountspayable", nullable = false)
    private UUID apiAccountspayable;

    @NotNull
    @Column(name = "api_sequence", nullable = false)
    private Integer apiSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountspayableitemApiId entity = (AccountspayableitemApiId) o;
        return Objects.equals(this.apiSequence, entity.apiSequence) &&
                Objects.equals(this.apiAccountspayable, entity.apiAccountspayable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiSequence, apiAccountspayable);
    }

}