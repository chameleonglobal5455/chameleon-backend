package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;
import org.springframework.context.annotation.Fallback;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class EventmediaEvmId implements Serializable {
    private static final long serialVersionUID = 8530659960060808983L;

    @NotNull
    @Column(name = "evm_event", nullable = false)
    private UUID evmEvent;

    @NotNull
    @Column(name = "evm_sequence", nullable = false)
    private Integer evmSequence;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        EventmediaEvmId entity = (EventmediaEvmId) o;
        return Objects.equals(this.evmEvent, entity.evmEvent) &&
                Objects.equals(this.evmSequence, entity.evmSequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(evmEvent, evmSequence);
    }

}