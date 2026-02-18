package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class WlparamsWlpId implements Serializable {
    private static final long serialVersionUID = -2164819950306172733L;
    @NotNull
    @Column(name = "wlp_company_sequence", nullable = false)
    private Integer wlpCompanySequence;

    @NotNull
    @Column(name = "wlp_company", nullable = false)
    private UUID wlpCompany;

    @Size(max = 60)
    @NotNull
    @Column(name = "wlp_key", nullable = false, length = 60)
    private String wlpKey;

    @Size(max = 60)
    @NotNull
    @Column(name = "wlp_topic", nullable = false, length = 60)
    private String wlpTopic;

    @Size(max = 100)
    @NotNull
    @Column(name = "wlp_code", nullable = false, length = 100)
    private String wlpCode;

    @NotNull
    @Column(name = "wlp_value", nullable = false, length = Integer.MAX_VALUE)
    private String wlpValue;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        WlparamsWlpId entity = (WlparamsWlpId) o;
        return Objects.equals(this.wlpKey, entity.wlpKey) &&
                Objects.equals(this.wlpCode, entity.wlpCode) &&
                Objects.equals(this.wlpValue, entity.wlpValue) &&
                Objects.equals(this.wlpCompany, entity.wlpCompany) &&
                Objects.equals(this.wlpTopic, entity.wlpTopic) &&
                Objects.equals(this.wlpCompanySequence, entity.wlpCompanySequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(wlpKey, wlpCode, wlpValue, wlpCompany, wlpTopic, wlpCompanySequence);
    }

}