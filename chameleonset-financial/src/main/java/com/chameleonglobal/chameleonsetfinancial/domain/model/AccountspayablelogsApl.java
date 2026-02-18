package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "accountspayablelogs_apl")
public class AccountspayablelogsApl implements Serializable {
    @EmbeddedId
    private AccountspayablelogsAplId id;

    @MapsId("aplAccountspayable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "apl_accountspayable", nullable = false)
    private AccountspayableAcp aplAccountspayable;

    @Size(max = 3)
    @NotNull
    @Column(name = "apl_type", nullable = false, length = 3)
    private String aplType;

    @NotNull
    @Column(name = "apl_description", nullable = false, length = Integer.MAX_VALUE)
    private String aplDescription;

}