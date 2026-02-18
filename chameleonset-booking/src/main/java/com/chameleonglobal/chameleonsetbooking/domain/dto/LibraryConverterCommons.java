package com.chameleonglobal.chameleonsetbooking.domain.dto;

import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.*;
import com.chameleonglobal.chameleonsetbooking.repository.AirlinesAirRepository;
import com.chameleonglobal.chameleonsetbooking.repository.EventRepository;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

@Component
public class LibraryConverterCommons {

    final EventRepository eventRepository;

    private Map<String, AirlinesAir> airlinesAirMap;

    final AirlinesAirRepository airlinesAirRepository;

    public LibraryConverterCommons(EventRepository eventRepository, AirlinesAirRepository airlinesAirRepository) {
        this.eventRepository = eventRepository;
        this.airlinesAirRepository = airlinesAirRepository;
        airlinesAirMap = new HashMap<>();
    }

    public DefaultRecord.PaymentReceived convertToPaymentReceived(BookingpaymentBkp bookingpaymentBkp) {
        return new DefaultRecord.PaymentReceived(
                bookingpaymentBkp.getBkpBooking().getId(),
                bookingpaymentBkp.getBkpDate(),
                Arrays.stream(Constants.PAID_STATUS.values())
                        .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpStatus()))
                        .findFirst().orElse(Constants.PAID_STATUS.NOT_PAID),
                Arrays.stream(Constants.PAYMENT_TYPE.values())
                        .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                        .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                bookingpaymentBkp.getBkpCurrency(),
                bookingpaymentBkp.getBkpAmount(),
                bookingpaymentBkp.getBkpLastCreditCardNumber(),
                bookingpaymentBkp.getBkpAuthorization(),
                bookingpaymentBkp.getBkpProcesscode(),
                bookingpaymentBkp.getBkpNote()
        );
    }

    public DefaultRecord.HotelBooked convertToHotelBooked(BookinghotelBkh bookinghotelBkh) {
        List<DefaultRecord.HotelBookedRoom> hotelBookedRooms = null;
        if (bookinghotelBkh.getBookinghotelroomBhrs() != null)
            hotelBookedRooms = new ArrayList<>(bookinghotelBkh.getBookinghotelroomBhrs().stream().map(this::convertToHotelBookedRoom).toList());

        return new DefaultRecord.HotelBooked(
                bookinghotelBkh.getId().getBkhId(),
                bookinghotelBkh.getBkhSequence(),
                bookinghotelBkh.getBkhCreate(),
                bookinghotelBkh.getBkhIntegrator().getId().toString(),
                bookinghotelBkh.getBkhIntegratorOrder(),
                bookinghotelBkh.getBkhCode(),
                bookinghotelBkh.getBkhName(),
                bookinghotelBkh.getBkhCheckin(),
                bookinghotelBkh.getBkhCheckout(),
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bookinghotelBkh.getBkhStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bookinghotelBkh.getBkhMealplan(),
                bookinghotelBkh.getBkhCategory(),
                bookinghotelBkh.getBkhDestination(),
                bookinghotelBkh.getBkhAddress(),
                bookinghotelBkh.getBkhComment(),
                bookinghotelBkh.getBkhCurrency(),
                bookinghotelBkh.getBkhAmount(),
                hotelBookedRooms,
                bookinghotelBkh.getBkhLatitude() != null ? bookinghotelBkh.getBkhLatitude() : 0.0,
                bookinghotelBkh.getBkhLongitude() != null ? bookinghotelBkh.getBkhLongitude() : 0.0
        );
    }

    public DefaultRecord.DailyTourBooked convertToDailyTourBooked(BookingdailytourBkd bookingdailytourBkd) {
        return new DefaultRecord.DailyTourBooked(
                bookingdailytourBkd.getId() != null ? bookingdailytourBkd.getId().getBkdId() : null,
                bookingdailytourBkd.getBkdSequence() != null ? bookingdailytourBkd.getBkdSequence() : null,
                bookingdailytourBkd.getBkdCreate() != null ? bookingdailytourBkd.getBkdCreate() : null,
                bookingdailytourBkd.getBkdIntegrator() != null && bookingdailytourBkd.getBkdIntegrator().getId() != null
                        ? bookingdailytourBkd.getBkdIntegrator().getId().toString()
                        : null,
                bookingdailytourBkd.getBkdIntegratorOrder() != null ? bookingdailytourBkd.getBkdIntegratorOrder() : null,
                bookingdailytourBkd.getBkdCode() != null ? bookingdailytourBkd.getBkdCode() : null,
                bookingdailytourBkd.getBkdName() != null ? bookingdailytourBkd.getBkdName() : null,
                bookingdailytourBkd.getBkdDate() != null ? bookingdailytourBkd.getBkdDate() : null,
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bookingdailytourBkd.getBkdStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bookingdailytourBkd.getBkdDurationvalue() != null ? bookingdailytourBkd.getBkdDurationvalue() : null,
                bookingdailytourBkd.getBkdProgram() != null ? bookingdailytourBkd.getBkdProgram() : null,
                bookingdailytourBkd.getBkdLanguage() != null ? bookingdailytourBkd.getBkdLanguage() : null,
                bookingdailytourBkd.getBkdComment() != null ? bookingdailytourBkd.getBkdComment() : null,
                bookingdailytourBkd.getBkdNote() != null ? bookingdailytourBkd.getBkdNote() : null,
                bookingdailytourBkd.getBkdPricesincludes() != null ? bookingdailytourBkd.getBkdPricesincludes() : null,
                bookingdailytourBkd.getBkdPricesnoincludes() != null ? bookingdailytourBkd.getBkdPricesnoincludes() : null,
                bookingdailytourBkd.getBkdCurrency() != null ? bookingdailytourBkd.getBkdCurrency() : null,
                bookingdailytourBkd.getBkdAmount() != null ? bookingdailytourBkd.getBkdAmount() : null,
                bookingdailytourBkd.getBkdModalitydescription() != null ? bookingdailytourBkd.getBkdModalitydescription() : null
        );
    }


    public DefaultRecord.HotelBookedRoom convertToHotelBookedRoom(BookinghotelroomBhr bookinghotelroomBhr) {
        List<DefaultRecord.Guest> guests = null;
        if (bookinghotelroomBhr.getBookinghotelroomguestBrgs() != null)
            guests = new ArrayList<>(bookinghotelroomBhr.getBookinghotelroomguestBrgs().stream().map(this::convertToGuestHotel).toList());

        return new DefaultRecord.HotelBookedRoom(
                bookinghotelroomBhr.getId().getBhrId(),
                bookinghotelroomBhr.getBhrCode(),
                bookinghotelroomBhr.getBhrDescription(),
                bookinghotelroomBhr.getBhrBoard(),
                bookinghotelroomBhr.getBhrBoardname(),
                guests
        );
    }

    public DefaultRecord.Guest convertToGuestHotel(BookinghotelroomguestBrg bookinghotelroomguestBrg) {
        return new DefaultRecord.Guest(
                bookinghotelroomguestBrg.getBrgFirstname(),
                bookinghotelroomguestBrg.getBrgLastname(),
                null,
                null,
                bookinghotelroomguestBrg.getBrgPhone(),
                bookinghotelroomguestBrg.getBrgEmail(),
                null
        );
    }

    public DefaultRecord.Transfer convertToTransfer(BookingtransferBkt bookingtransferBkt) {
        List<DefaultRecord.Guest> guests = null;
        if (!CollectionUtils.isEmpty(bookingtransferBkt.getBookingtransferguestBtgs()))
            guests = new ArrayList<>(bookingtransferBkt.getBookingtransferguestBtgs().stream().map(this::convertToGuestTransfer).toList());

        return new DefaultRecord.Transfer(
                bookingtransferBkt.getId().getBktTransfer(),
                bookingtransferBkt.getBktSequence(),
                bookingtransferBkt.getBktCreate(),
                bookingtransferBkt.getBktIntegrator().getId().toString(),
                bookingtransferBkt.getBktIntegratorOrder(),
                bookingtransferBkt.getBktCode(),
                bookingtransferBkt.getBktName(),
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bookingtransferBkt.getBktStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bookingtransferBkt.getBktDate(),
                bookingtransferBkt.getBktTime(),
                bookingtransferBkt.getBktVehicletype(),
                bookingtransferBkt.getBktCategory(),
                bookingtransferBkt.getBktNote(),
                new DefaultRecord.Place(
                        Arrays.stream(Constants.LOCATION_TYPE.values())
                                .filter(e -> e.toSave.equals(bookingtransferBkt.getBktPickuplocationtype()))
                                .findFirst().orElse(Constants.LOCATION_TYPE.AIRPORT),
                        bookingtransferBkt.getBktPickuplocation(),
                        bookingtransferBkt.getBktPickupdetails()
                ),
                new DefaultRecord.Place(
                        Arrays.stream(Constants.LOCATION_TYPE.values())
                                .filter(e -> e.toSave.equals(bookingtransferBkt.getBktDropofflocationtype()))
                                .findFirst().orElse(Constants.LOCATION_TYPE.AIRPORT),
                        bookingtransferBkt.getBktDropofflocation(),
                        bookingtransferBkt.getBktDropoffdetails()
                ),
                bookingtransferBkt.getBktProductspecification(),
                new DefaultRecord.TransferFlightInfo(
                        bookingtransferBkt.getBktFlightairline(),
                        bookingtransferBkt.getBktFlightairport(),
                        bookingtransferBkt.getBktFlightnumber(),
                        bookingtransferBkt.getBktFlighttime()
                ),
                bookingtransferBkt.getBktCurrency(),
                bookingtransferBkt.getBktAmount(),
                bookingtransferBkt.getBktComment(),
                guests
        );
    }

    public DefaultRecord.Guest convertToGuestTransfer(BookingtransferguestBtg bookingtransferguestBtg) {
        return new DefaultRecord.Guest(
                bookingtransferguestBtg.getBtgFirstname(),
                bookingtransferguestBtg.getBtgLastname(),
                null,
                null,
                bookingtransferguestBtg.getBtgPhone(),
                bookingtransferguestBtg.getBtgEmail(),
                null
        );
    }

    public DefaultRecord.FlightBooked converToFlightBooked(BookingflightBfl bookingflightBfl) {

        List<DefaultRecord.FlightSegment> flightSegments = null;
        if (!CollectionUtils.isEmpty(bookingflightBfl.getBookingflightsegmentBfs())) {
            flightSegments = new ArrayList<>(bookingflightBfl.getBookingflightsegmentBfs().stream().map(this::convertToFlightSegment).toList());
            flightSegments.sort(Comparator.comparing(DefaultRecord.FlightSegment::segmentSequence).thenComparing(DefaultRecord.FlightSegment::flightSequence));
        }

        List<DefaultRecord.Guest> guests = null;
        if (!CollectionUtils.isEmpty(bookingflightBfl.getBookingflightguestBfgs()))
            guests = new ArrayList<>(bookingflightBfl.getBookingflightguestBfgs().stream().map(this::convertToGuest).toList());

        return new DefaultRecord.FlightBooked(
                bookingflightBfl.getId().getBflId(),
                bookingflightBfl.getBflSequence(),
                bookingflightBfl.getBflCreate(),
                bookingflightBfl.getBflIntegratorOrder(),
                bookingflightBfl.getBflRecordLocator(),
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bookingflightBfl.getBflStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bookingflightBfl.getBflCurrency(),
                bookingflightBfl.getBflAmount(),
                bookingflightBfl.getBflRefund(),
                bookingflightBfl.getBflComment(),
                new DefaultRecord.Carrier(
                        bookingflightBfl.getBflCarrier(),
                        null,
                        bookingflightBfl.getBflCarrierName(),
                        null
                ),
                flightSegments,
                guests
        );
    }

    public DefaultRecord.Guest convertToGuest(BookingflightguestBfg bookingflightguestBfg) {
        return new DefaultRecord.Guest(
                bookingflightguestBfg.getBfgName(),
                bookingflightguestBfg.getBfgSurname(),
                bookingflightguestBfg.getBfgMidlename(),
                bookingflightguestBfg.getBfgNationality(),
                bookingflightguestBfg.getBfgPhone(),
                bookingflightguestBfg.getBfgEmail(),
                bookingflightguestBfg.getBfgBirthdate()
        );
    }

    public DefaultRecord.FlightSegment convertToFlightSegment(BookingflightsegmentBf bookingflightsegmentBf) {
        List<DefaultRecord.BaggageItem> baggageItemADT = null;
        List<DefaultRecord.BaggageItem> baggageItemCHD = null;
        List<DefaultRecord.BaggageItem> baggageItemINF = null;

        if (bookingflightsegmentBf.getBfsBaggageAdtQtd() != null) {
            baggageItemADT = new ArrayList<>();
            baggageItemADT.add(new DefaultRecord.BaggageItem(
                    bookingflightsegmentBf.getBfsBaggageAdtQtd(),
                    bookingflightsegmentBf.getBfsBaggageAdtUnit()
            ));
        }

        if (bookingflightsegmentBf.getBfsBaggageChdQtd() != null) {
            baggageItemCHD = new ArrayList<>();
            baggageItemCHD.add(new DefaultRecord.BaggageItem(
                    bookingflightsegmentBf.getBfsBaggageChdQtd(),
                    bookingflightsegmentBf.getBfsBaggageChdUnit()
            ));
        }

        if (bookingflightsegmentBf.getBfsBaggageInfQtd() != null) {
            baggageItemINF = new ArrayList<>();
            baggageItemINF.add(new DefaultRecord.BaggageItem(
                    bookingflightsegmentBf.getBfsBaggageInfQtd(),
                    bookingflightsegmentBf.getBfsBaggageInfUnit()
            ));
        }

        return new DefaultRecord.FlightSegment(bookingflightsegmentBf.getId().getBfsSegment(),
                bookingflightsegmentBf.getId().getBfsSequence(),
                new DefaultRecord.DeparturePoint(
                        bookingflightsegmentBf.getBfsDepartureCity(),
                        bookingflightsegmentBf.getBfsDepartureIata(),
                        bookingflightsegmentBf.getBfsDepartureDate().toString(),
                        bookingflightsegmentBf.getBfsDepartureTerminal()
                ),
                bookingflightsegmentBf.getBfsConfirmationNumber(),
                new DefaultRecord.ArrivalPoint(
                        bookingflightsegmentBf.getBfsArrivalCity(),
                        bookingflightsegmentBf.getBfsArrivalIata(),
                        bookingflightsegmentBf.getBfsArrivalDate().toString(),
                        bookingflightsegmentBf.getBfsArrivalTerminal()
                ),
                null,
                bookingflightsegmentBf.getBfsBookingClass(),
                bookingflightsegmentBf.getBfsCabin(),
                new DefaultRecord.Vehicle(
                        bookingflightsegmentBf.getBfsVehicleCode(),
                        bookingflightsegmentBf.getBfsVehicleName()
                ),
                new DefaultRecord.Baggage(
                        baggageItemADT,
                        baggageItemCHD,
                        baggageItemINF
                ),
                bookingflightsegmentBf.getBfsFlightCode(),
                new DefaultRecord.Carrier(
                        bookingflightsegmentBf.getBfsMarketingCarrierIata(),
                        null,
                        bookingflightsegmentBf.getBfsMarketingCarrierName(),
                        updateLogoOnFlight(bookingflightsegmentBf)
                ),
                null,
                null
        );
    }

    private Event createEvent(EventEve eventEve) {
        AtomicReference<Team> teamHome = new AtomicReference<>();
        AtomicReference<Team> teamAway = new AtomicReference<>();

        if (eventEve.getEveTeam1() != null
                && eventEve.getEveTeam1().getId() != null
                && eventEve.getEveTeam1() != null
                && eventEve.getEveTeam1().getId() != null
                && eventEve.getEveTeam1().getTeaLogopath() != null) {

            teamHome.set(new Team(
                    eventEve.getEveTeam1().getId().toString(),
                    eventEve.getEveTeam1().getTeaName(),
                    eventEve.getEveTeam1().getTeaLogopath()
            ));
        }

        if (eventEve.getEveTeam2() != null
                && eventEve.getEveTeam2().getId() != null
                && eventEve.getEveTeam2() != null
                && eventEve.getEveTeam2().getId() != null
                && eventEve.getEveTeam2().getTeaLogopath() != null) {

            teamAway.set(new Team(
                    eventEve.getEveTeam2().getId().toString(),
                    eventEve.getEveTeam2().getTeaName(),
                    eventEve.getEveTeam2().getTeaLogopath()
            ));
        }

        Competition competition = null;
        if (eventEve.getEveCompetition() != null) {
            competition = new Competition(
                    eventEve.getEveCompetition().getId().toString(),
                    eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                    eventEve.getEveCompetition().getConNameEn(),
                    eventEve.getEveCompetition().getConNameEs(),
                    eventEve.getEveCompetition().getConNameFr(),
                    eventEve.getEveCompetition().getConNameIt(),
                    eventEve.getEveCompetition().getConNamePt(),
                    null,
                    null,
                    null,
                    null,
                    null,
                    eventEve.getEveCompetition().getConLogopath()
            );
        }

        Sport sport = new Sport(eventEve.getEveSport().getId().toString(),
                eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                eventEve.getEveSport().getSpoNameEn(),
                eventEve.getEveSport().getSpoNameEs(),
                eventEve.getEveSport().getSpoNameFr(),
                eventEve.getEveSport().getSpoNameIt(),
                eventEve.getEveSport().getSpoNamePt(),
                eventEve.getEveSport().getSpoLogopath(),
                eventEve.getEveSport().getIsSport());

        Company company = new Company(eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                eventEve.getEveCompanyIntegrator().getCompanyCom().getComName());

        City city = LibraryCommons.buildCityCit(eventEve.getEveVenue().getVenCity(), eventEve.getCompanyCom().getId().getComId().toString());

        List<Event.Image> venueImages = new ArrayList<>();
        if (eventEve.getEveVenue().getVenuemediaVems() != null) {
            eventEve.getEveVenue().getVenuemediaVems().stream().sorted((o1, o2) -> o1.getId().getVemSequence().compareTo(o2.getId().getVemSequence()))
                    .forEach(venueMediaVem -> venueImages.add(new Event.Image(Arrays.stream(Constants.MEDIA_TYPE.values())
                            .filter(media -> media.label.equals(venueMediaVem.getVemMediatype()))
                            .findFirst()
                            .orElse(Constants.MEDIA_TYPE.IMAGE).label,
                            venueMediaVem.getVemMediapath())));
        }

        List<Event.Image> eventImages = new ArrayList<>();
        if (!CollectionUtils.isEmpty(eventEve.getEventmediaEvms())) {
            eventEve.getEventmediaEvms().stream().sorted((o1, o2) -> o1.getId().getEvmSequence().compareTo(o2.getId().getEvmSequence()))
                    .forEach(eventmediaEvm ->
                            eventImages.add(new Event.Image(
                                    Arrays.stream(Constants.MEDIA_TYPE.values())
                                            .filter(media -> media.label.equals(eventmediaEvm.getEvmMediatype()))
                                            .findFirst()
                                            .orElse(Constants.MEDIA_TYPE.IMAGE).label,
                                    eventmediaEvm.getEvmMediapath()
                            )));
        }

        return new Event(
                eventEve.getId().toString(),
                eventEve.getEveNameEn(),
                eventEve.getEveNameEs(),
                eventEve.getEveNameFr(),
                eventEve.getEveNameIt(),
                eventEve.getEveNamePt(),
                eventEve.getEveDescriptionEn(),
                eventEve.getEveDescriptionEs(),
                eventEve.getEveDescriptionFr(),
                eventEve.getEveDescriptionIt(),
                eventEve.getEveDescriptionPt(),
                eventEve.getEveNotesEn(),
                eventEve.getEveNotesEs(),
                eventEve.getEveNotesFr(),
                eventEve.getEveNotesIt(),
                eventEve.getEveNotesPt(),
                eventEve.getEveTimezone(),
                eventEve.getEveDate(),
                eventEve.getEveDate().toString(),
                eventEve.getEveUtc().toInstant(ZoneOffset.UTC),
                company,
                new Integrator(
                        eventEve.getEveCompanyIntegrator().getCompanyCom().getId().getComId().toString(),
                        eventEve.getEveCompanyIntegrator().getId().toString(),
                        eventEve.getEveCompanyIntegrator().getCinSupplierhubid(),
                        eventEve.getEveCompanyIntegratorProdid()
                ),
                competition,
                sport,
                teamHome.get(),
                teamAway.get(),
                new Event.Venue(
                        eventEve.getEveVenue().getId().toString(),
                        eventEve.getEveVenue().getVenNameEn(),
                        eventEve.getEveVenue().getVenNameEs(),
                        eventEve.getEveVenue().getVenNameFr(),
                        eventEve.getEveVenue().getVenNameIt(),
                        eventEve.getEveVenue().getVenNamePt(),
                        eventEve.getEveVenue().getVenLatitude(),
                        eventEve.getEveVenue().getVenLongitude(),
                        eventEve.getEveVenue().getVenAddress1(),
                        eventEve.getEveVenue().getVenAddress2(),
                        city,
                        venueImages
                ),
                eventEve.getEveVenue().getVenCity().getId().toString(),
                eventEve.getEveMinorder(),
                eventEve.getEveMaxorder(),
                eventEve.getEvePrincipalEvent(),
                eventEve.getEveSportTicket(),
                null,
                eventImages
        );
    }

    public DefaultRecord.EventBooked convertToEventBooked(BookingeventBev bookingeventBev) {
        if (bookingeventBev.getBevEvent() != null) {
            return new DefaultRecord.EventBooked(
                    bookingeventBev.getId().getBevId(),
                    bookingeventBev.getBevSequence(),
                    createEvent(bookingeventBev.getBevEvent()),
                    bookingeventBev.getBevCreate(),
                    bookingeventBev.getBevIntegratorOrder(),
                    bookingeventBev.getBevQuantity(),
                    Arrays.stream(Constants.BOOKING_STATUS.values())
                            .filter(e -> e.codeToSave.equals(bookingeventBev.getBevStatus()))
                            .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                    bookingeventBev.getBevTicketId(),
                    bookingeventBev.getBevTicketName(),
                    bookingeventBev.getBevDeliveryId(),
                    bookingeventBev.getBevDeliveryName(),
                    bookingeventBev.getBevCurrency(),
                    bookingeventBev.getBevAmount(),
                    bookingeventBev.getBevComment()
            );
        }

        return null;
    }

    private List<DefaultRecord.EventImage> buildEventMedias(Set<EventmediaEvm> eventmediaEvms, Event event) {
        List<DefaultRecord.EventImage> eventImages = new ArrayList<>();

        event.setImages(new ArrayList<>());
        eventmediaEvms.forEach(eventMedia -> {
            event.getImages().add(new Event.Image(eventMedia.getEvmMediatype(), eventMedia.getEvmMediapath()));
        });
        return eventImages;
    }

    private String updateLogoOnFlight(BookingflightsegmentBf bookingflightsegmentBf) {
        String logoPath = null;

        AirlinesAir airlinesAir = null;
        if (airlinesAirMap.containsKey(bookingflightsegmentBf.getBfsMarketingCarrierIata()))
            airlinesAir = airlinesAirMap.get(bookingflightsegmentBf.getBfsMarketingCarrierIata());
        else {
            airlinesAir = airlinesAirRepository.findByIata(bookingflightsegmentBf.getBfsMarketingCarrierIata());
            if (airlinesAir != null)
                airlinesAirMap.put(bookingflightsegmentBf.getBfsMarketingCarrierIata(), airlinesAir);
        }

        if (airlinesAir != null)
            logoPath = airlinesAir.getAirLogopath();

        return logoPath;
    }

    public DefaultRecord.Review convertToReview(BookingreviewBkr bookingreviewBkr) {
        return new DefaultRecord.Review(
                bookingreviewBkr.getId().getBkrBookingid(),
                bookingreviewBkr.getId().getBkrSequence(),
                bookingreviewBkr.getBkrDate(),
                bookingreviewBkr.getBkrReview(),
                bookingreviewBkr.getBkrStar().intValue(),
                bookingreviewBkr.getBkrHomolog(),
                bookingreviewBkr.getBkrDatehomolog()
        );
    }

    public DefaultRecord.ReviewList convertToReviewList(BookingreviewBkr bookingreviewBkr) {
        String eventName = null;
        LocalDateTime eventDate = null;
        if (bookingreviewBkr.getBkrBookingid() != null && bookingreviewBkr.getBkrBookingid().getBookingeventBevs() != null) {
            if (!CollectionUtils.isEmpty(bookingreviewBkr.getBkrBookingid().getBookingeventBevs())) {
                eventName = bookingreviewBkr.getBkrBookingid().getBookingeventBevs().stream().findFirst().get().getBevEvent().getEveNameEn();
                eventDate = bookingreviewBkr.getBkrBookingid().getBookingeventBevs().stream().findFirst().get().getBevEvent().getEveDate();
            }
        }

        return new DefaultRecord.ReviewList(
                bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getId().getCouCompany(),
                bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getId().getCouCompanySeq(),
                bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getId().getCouId(),
                bookingreviewBkr.getId().getBkrBookingid(),
                bookingreviewBkr.getId().getBkrSequence(),
                bookingreviewBkr.getBkrDate(),
                bookingreviewBkr.getBkrReview(),
                bookingreviewBkr.getBkrStar().intValue(),
                bookingreviewBkr.getBkrHomolog(),
                bookingreviewBkr.getBkrDatehomolog(),
                eventName,
                eventDate
        );
    }

}
