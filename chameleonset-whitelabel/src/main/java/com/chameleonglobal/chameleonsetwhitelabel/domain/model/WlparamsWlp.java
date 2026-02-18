package com.chameleonglobal.chameleonsetwhitelabel.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "wlparams_wlp")
public class WlparamsWlp {
    @EmbeddedId
    private WlparamsWlpId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "wlp_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "wlp_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

}