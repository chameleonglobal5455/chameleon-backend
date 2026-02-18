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
public class AccountspayablepaymentAppId implements Serializable {
    private static final long serialVersionUID = 3430429457373149963L;
    @NotNull
    @Column(name = "app_accountspayable", nullable = false)
    private UUID appAccountspayable;

    @NotNull
    @Column(name = "app_sequence", nullable = false)
    private Integer appSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        AccountspayablepaymentAppId entity = (AccountspayablepaymentAppId) o;
        return Objects.equals(this.appAccountspayable, entity.appAccountspayable) &&
                Objects.equals(this.appSequence, entity.appSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appAccountspayable, appSequence);
    }

}