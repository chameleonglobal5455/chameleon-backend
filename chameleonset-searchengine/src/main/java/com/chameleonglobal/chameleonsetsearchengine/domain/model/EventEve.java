package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.ConstructorProperties;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "event_eve")
@AllArgsConstructor
@NoArgsConstructor
public class EventEve {
    @Id
    @Column(name = "eve_id", nullable = false)
    private UUID id;

    @Size(max = 300)
    @NotNull
    @Column(name = "eve_name_en", nullable = false, length = 300)
    private String eveNameEn;

    @Size(max = 300)
    @Column(name = "eve_name_es", length = 300)
    private String eveNameEs;

    @Size(max = 300)
    @Column(name = "eve_name_fr", length = 300)
    private String eveNameFr;

    @Size(max = 300)
    @Column(name = "eve_name_it", length = 300)
    private String eveNameIt;

    @Size(max = 300)
    @Column(name = "eve_name_pt", length = 300)
    private String eveNamePt;

    @Column(name = "eve_description_en", length = Integer.MAX_VALUE)
    private String eveDescriptionEn;

    @Column(name = "eve_description_es", length = Integer.MAX_VALUE)
    private String eveDescriptionEs;

    @Column(name = "eve_description_fr", length = Integer.MAX_VALUE)
    private String eveDescriptionFr;

    @Column(name = "eve_description_it", length = Integer.MAX_VALUE)
    private String eveDescriptionIt;

    @Column(name = "eve_description_pt", length = Integer.MAX_VALUE)
    private String eveDescriptionPt;

    @Size(max = 100)
    @NotNull
    @Column(name = "eve_timezone", nullable = false, length = 100)
    private String eveTimezone;

    @NotNull
    @Column(name = "eve_date", nullable = false)
    private Instant eveDate;

    @NotNull
    @Column(name = "eve_utc", nullable = false)
    private Instant eveUtc;

    @NotNull
    @Column(name = "eve_minorder", nullable = false)
    private Integer eveMinorder;

    @NotNull
    @Column(name = "eve_maxorder", nullable = false)
    private Integer eveMaxorder;

    @Size(max = 500)
    @Column(name = "eve_seatiochart", length = 500)
    private String eveSeatiochart;

    @Size(max = 3)
    @Column(name = "eve_currency", length = 3)
    private String eveCurrency;

    @Column(name = "eve_amount")
    private Double eveAmount;

    @NotNull
    @Column(name = "eve_principal_event", nullable = false)
    private Boolean evePrincipalEvent = false;

    @NotNull
    @Column(name = "eve_sport_ticket", nullable = false)
    private Boolean eveSportTicket = false;

    @NotNull
    @Column(name = "eve_enabled", nullable = false)
    private Boolean eveEnabled = false;

    @NotNull
    @Column(name = "eve_create", nullable = false)
    private Instant eveCreate;

    @Column(name = "eve_update")
    private Instant eveUpdate;

    @Size(max = 100)
    @Column(name = "eve_company_integrator_prodid", length = 100)
    private String eveCompanyIntegratorProdid;

    @Column(name = "eve_notes_en", length = Integer.MAX_VALUE)
    private String eveNotesEn;

    @Column(name = "eve_notes_es", length = Integer.MAX_VALUE)
    private String eveNotesEs;

    @Column(name = "eve_notes_fr", length = Integer.MAX_VALUE)
    private String eveNotesFr;

    @Column(name = "eve_notes_it", length = Integer.MAX_VALUE)
    private String eveNotesIt;

    @Column(name = "eve_notes_pt", length = Integer.MAX_VALUE)
    private String eveNotesPt;

//    @OneToMany(mappedBy = "bevEvent")
//    private Set<BookingeventBev> bookingeventBevs = new LinkedHashSet<>();

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "eve_company", referencedColumnName = "com_id", nullable = false),
            @JoinColumn(name = "eve_company_sequence", referencedColumnName = "com_sequence", nullable = false)
    })
    private CompanyCom companyCom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_company_integrator")
    private CompanyintegratorCin eveCompanyIntegrator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_competition")
    private CompetitionCon eveCompetition;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "eve_sport", nullable = false)
    private SportSpo eveSport;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_team1")
    private TeamTea eveTeam1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_team2")
    private TeamTea eveTeam2;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "eve_venue", nullable = false)
    private VenueVen eveVenue;

    @ConstructorProperties({"id"})
    public EventEve(final UUID id) {
        this.id = id;
    }

}