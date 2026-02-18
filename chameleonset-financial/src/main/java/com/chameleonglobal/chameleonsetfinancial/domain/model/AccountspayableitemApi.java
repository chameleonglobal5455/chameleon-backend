package com.chameleonglobal.chameleonsetfinancial.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "accountspayableitem_api")
public class AccountspayableitemApi implements Serializable {
    @EmbeddedId
    private AccountspayableitemApiId id;

    @MapsId("apiAccountspayable")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "api_accountspayable", nullable = false)
    private AccountspayableAcp apiAccountspayable;

    @Size(max = 3)
    @NotNull
    @Column(name = "api_prodtype", nullable = false, length = 3)
    private String apiProdtype;

    @NotNull
    @Column(name = "api_description", nullable = false, length = Integer.MAX_VALUE)
    private String apiDescription;

    @Column(name = "api_booking")
    private UUID apiBooking;

    @Column(name = "api_productid")
    private UUID apiProductid;

    @Column(name = "api_prodsequence")
    private Integer apiProdsequence;

    @Size(max = 3)
    @NotNull
    @Column(name = "api_currency", nullable = false, length = 3)
    private String apiCurrency;

    @NotNull
    @Column(name = "api_amount", nullable = false)
    private Double apiAmount;

}