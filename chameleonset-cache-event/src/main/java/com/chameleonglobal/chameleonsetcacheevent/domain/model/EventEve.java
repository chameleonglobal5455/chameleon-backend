package com.chameleonglobal.chameleonsetcacheevent.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalDateTime;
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

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "eve_company_sequence", referencedColumnName = "com_sequence", nullable = false),
            @JoinColumn(name = "eve_company", referencedColumnName = "com_id", nullable = false)
    })
    private CompanyCom companyCom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_company_integrator")
    private CompanyintegratorCin eveCompanyIntegrator;

    @Size(max = 100)
    @Column(name = "eve_company_integrator_prodid", nullable = false, length = 100)
    private String eveCompanyIntegratorProdid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_competition")
    private CompetitionCon eveCompetition;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "eve_sport", nullable = false)
    private SportSpo eveSport;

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

    @Size(max = 100)
    @NotNull
    @Column(name = "eve_timezone", nullable = false, length = 100)
    private String eveTimezone;

    @NotNull
    @Column(name = "eve_date", nullable = false)
    private LocalDateTime eveDate;

    @NotNull
    @Column(name = "eve_utc", nullable = false)
    private LocalDateTime eveUtc;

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
    private LocalDateTime eveCreate;

    @Column(name = "eve_update")
    private LocalDateTime eveUpdate;

    @OneToMany(mappedBy = "evmEvent")
    private Set<EventmediaEvm> eventmediaEvms = new LinkedHashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eve_airport")
    private AirportAir eveAirport;

    @java.beans.ConstructorProperties({ "id" })
    public EventEve(final UUID id) {
        this.id = id;
    }

    @java.beans.ConstructorProperties({ "id" })
    public EventEve(final UUID id, final CompanyCom companyCom, final CompanyintegratorCin eveCompanyIntegrator,
            String eveCompanyIntegratorProdid,
            final CompetitionCon eveCompetition, final SportSpo eveSport, final String eveNameEn,
            final String eveTimezone, final LocalDateTime eveDate,
            final LocalDateTime eveUtc, final TeamTea eveTeam1, final TeamTea eveTeam2, final VenueVen eveVenue,
            final Integer eveMinorder, final Integer eveMaxorder, final Boolean evePrincipalEvent,
            final Boolean eveSportTicket, final Boolean eveEnabled, final LocalDateTime eveCreate, String eveNotesEn) {
        this.id = id;
        this.companyCom = companyCom;
        this.eveCompanyIntegrator = eveCompanyIntegrator;
        this.eveCompanyIntegratorProdid = eveCompanyIntegratorProdid;
        this.eveCompetition = eveCompetition;
        this.eveSport = eveSport;
        this.eveNameEn = eveNameEn;
        this.eveTimezone = eveTimezone;
        this.eveDate = eveDate;
        this.eveUtc = eveUtc;
        this.eveTeam1 = eveTeam1;
        this.eveTeam2 = eveTeam2;
        this.eveVenue = eveVenue;
        this.eveMinorder = eveMinorder;
        this.eveMaxorder = eveMaxorder;
        this.evePrincipalEvent = evePrincipalEvent;
        this.eveSportTicket = eveSportTicket;
        this.eveEnabled = eveEnabled;
        this.eveCreate = eveCreate;
        if (eveNotesEn != null) {
            this.eveNotesEn = eveNotesEn.trim();
            this.eveNotesEs = eveNotesEn.trim();
            this.eveNotesFr = eveNotesEn.trim();
            this.eveNotesIt = eveNotesEn.trim();
            this.eveNotesPt = eveNotesEn.trim();
        }
    }

}