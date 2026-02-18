package com.chameleonglobal.chameleonsetcontroller.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "contactus_cus")
public class ContactusCus {
    @EmbeddedId
    private ContactusCusId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "cus_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "cus_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @NotNull
    @Column(name = "cus_date", nullable = false)
    private LocalDateTime cusDate;

    @Size(max = 200)
    @NotNull
    @Column(name = "cus_name", nullable = false, length = 200)
    private String cusName;

    @Size(max = 200)
    @NotNull
    @Column(name = "cus_email", nullable = false, length = 200)
    private String cusEmail;

    @Size(max = 200)
    @NotNull
    @Column(name = "cus_phone", nullable = false, length = 200)
    private String cusPhone;

    @Size(max = 500)
    @NotNull
    @Column(name = "cus_message", nullable = false, length = 500)
    private String cusMessage;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "cus_completed", nullable = false)
    private Boolean cusCompleted = false;

}