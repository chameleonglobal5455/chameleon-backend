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
@Table(name = "accountsreceivablelogs_arl")
public class AccountsreceivablelogsArl implements Serializable {
    @EmbeddedId
    private AccountsreceivablelogsArlId id;

    @MapsId("arlAccountsreceivable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "arl_accountsreceivable", nullable = false)
    private AccountsreceivableAcr arlAccountsreceivable;

    @Size(max = 3)
    @NotNull
    @Column(name = "arl_type", nullable = false, length = 3)
    private String arlType;

    @NotNull
    @Column(name = "arl_description", nullable = false, length = Integer.MAX_VALUE)
    private String arlDescription;

}