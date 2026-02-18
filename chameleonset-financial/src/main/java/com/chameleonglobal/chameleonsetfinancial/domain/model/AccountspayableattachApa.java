package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "accountspayableattach_apa")
public class AccountspayableattachApa {
    @EmbeddedId
    private AccountspayableattachApaId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "apa_paymentid", referencedColumnName = "app_sequence", nullable = false),
            @JoinColumn(name = "apa_accountspayable", referencedColumnName = "app_accountspayable", nullable = false)
    })
    private AccountspayablepaymentApp accountspayablepaymentApp;

    @NotNull
    @Column(name = "apa_date", nullable = false)
    private LocalDate apaDate;

    @Size(max = 500)
    @NotNull
    @Column(name = "apa_attachpath", nullable = false, length = 500)
    private String apaAttachpath;

}