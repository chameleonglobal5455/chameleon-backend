package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "companyuserlog_cul")
public class CompanyuserlogCul {
    @EmbeddedId
    private CompanyuserlogCulId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cul_company", referencedColumnName = "cou_company", nullable = false),
            @JoinColumn(name = "cul_company_seq", referencedColumnName = "cou_company_seq", nullable = false),
            @JoinColumn(name = "cul_user_id", referencedColumnName = "cou_id", nullable = false)
    })
    private CompanyuserCou companyuserCou;

    @Size(max = 50)
    @NotNull
    @Column(name = "cul_logtype", nullable = false, length = 50)
    private String culLogtype;

    @NotNull
    @Column(name = "cul_details", nullable = false, length = Integer.MAX_VALUE)
    private String culDetails;

}