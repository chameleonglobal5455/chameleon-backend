package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryConverterCommons;
import com.chameleonglobal.chameleonsetbooking.domain.model.BookingBok;
import com.chameleonglobal.chameleonsetbooking.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetbooking.exception.ChameleonException;
import com.chameleonglobal.chameleonsetbooking.repository.BookingBokRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyComRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class EmailService {

    @Value("${spring.mail.username}")
    private String emailFrom;
    final BookingBokRepository bookingBokRepository;
    final LibraryConverterCommons libraryConverterCommons;
    final SendEmail sendEmail;
    final CompanyComRepository companyComRepository;
    final MessageSource messageSource;
    final SendEmailAzure sendEmailAzure;

    public EmailService(BookingBokRepository bookingBokRepository,
                        LibraryConverterCommons libraryConverterCommons, SendEmail sendEmail,
                        CompanyComRepository companyComRepository, MessageSource messageSource,
                        SendEmailAzure sendEmailAzure) {
        this.bookingBokRepository = bookingBokRepository;
        this.libraryConverterCommons = libraryConverterCommons;
        this.sendEmail = sendEmail;
        this.companyComRepository = companyComRepository;
        this.messageSource = messageSource;
        this.sendEmailAzure = sendEmailAzure;
    }

    public void sendEmailConfirmation(DefaultRecord.EmailConfirmationBookingRequest emailConfirmationBookingRequest) {
        //Search Booking
        DefaultRecord.BookingResponse bookingResponseRead = readBooking(emailConfirmationBookingRequest.companyId()
                , emailConfirmationBookingRequest.userId()
                , emailConfirmationBookingRequest.bookingID());

        if (bookingResponseRead != null) {
            Locale locale = new Locale(Constants.LANGUAGES_CODE.EN.code);

            StringBuilder emailBody = createEmailBody(bookingResponseRead);

            String emailsCC = null;
            if (StringUtils.hasText(emailConfirmationBookingRequest.sendEmail().cc()) && !emailConfirmationBookingRequest.sendEmail().cc().equals("-"))
                emailsCC = emailConfirmationBookingRequest.sendEmail().cc();

            String emailsBCC = null;
            if (StringUtils.hasText(emailConfirmationBookingRequest.sendEmail().bcc()) && !emailConfirmationBookingRequest.sendEmail().bcc().equals("-"))
                emailsBCC = emailConfirmationBookingRequest.sendEmail().bcc();

            try {
                sendEmailAzure.sendEmail(
                        emailConfirmationBookingRequest.companyId(),
                        0,
                        bookingResponseRead.bookedBy().company().name() + " - " + messageSource.getMessage("booking_notification", new Object[0], locale) + " - " + bookingResponseRead.reference(),
                        "admin@staydiumtravel.com",
                        bookingResponseRead.bookedBy().company().name(),
                        emailConfirmationBookingRequest.sendEmail().to(),
                        emailsCC,
                        emailsBCC,
                        emailBody
                );
            } catch (Exception e) {
                throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed on Send email");
            }
        }
    }

    public void sendEmailCancelConfirmation(DefaultRecord.EmailConfirmationBookingRequest emailConfirmationBookingRequest) {
        //Search Booking
        DefaultRecord.BookingResponse bookingResponseRead = readBooking(emailConfirmationBookingRequest.companyId()
                , emailConfirmationBookingRequest.userId()
                , emailConfirmationBookingRequest.bookingID());

        if (bookingResponseRead != null) {
            Locale locale = new Locale(Constants.LANGUAGES_CODE.EN.code);

            StringBuilder emailBody = createEmailCancellationBookingBody(bookingResponseRead);

            String emailsCC = null;
            if (StringUtils.hasText(emailConfirmationBookingRequest.sendEmail().cc()) && !emailConfirmationBookingRequest.sendEmail().cc().equals("-"))
                emailsCC = emailConfirmationBookingRequest.sendEmail().cc();

            String emailsBCC = null;
            if (StringUtils.hasText(emailConfirmationBookingRequest.sendEmail().bcc()) && !emailConfirmationBookingRequest.sendEmail().bcc().equals("-"))
                emailsBCC = emailConfirmationBookingRequest.sendEmail().bcc();

            try {
                sendEmailAzure.sendEmail(
                        emailConfirmationBookingRequest.companyId(),
                        0,
                        bookingResponseRead.bookedBy().company().name() + " - " + messageSource.getMessage("booking_notification", new Object[0], locale) + " - " + bookingResponseRead.reference(),
                        "admin@staydiumtravel.com",
                        bookingResponseRead.bookedBy().company().name(),
                        emailConfirmationBookingRequest.sendEmail().to(),
                        emailsCC,
                        emailsBCC,
                        emailBody
                );
            } catch (Exception e) {
                throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed on Send email");
            }
        }
    }

    StringBuilder createEmailCancellationBookingBody(DefaultRecord.BookingResponse bookingRead) {
        CompanyCom companyCom = null;

        String logoCompany = "https://chameleon-cdn.s3.amazonaws.com/buyerConnectX/img/cts.png";
        String altLogo = "Chameleon Travel Shop";
        String address = "1050 Crown Pointe Pkwy, Suite# 500 Atlanta, GA 30338";
        String phone = "+1 404 567 5984";
        String email = "info@chameleontravelshop.com";
        if ((bookingRead != null)) {
            if (bookingRead.bookedBy() != null) {
                try {
                    companyCom = companyComRepository.findByCompanyCom(bookingRead.bookedBy().company().id(), 0l);

                    if (StringUtils.hasText(companyCom.getComLogoheader())) {
                        logoCompany = companyCom.getComLogoheader();
                    }

                    if (StringUtils.hasText(companyCom.getComAddress1())) {
                        address = companyCom.getComAddress1();
                    }

                    if (StringUtils.hasText(companyCom.getComPhone())) {
                        phone = companyCom.getComPhone();
                    }

                    if (StringUtils.hasText(companyCom.getComName())) {
                        altLogo = companyCom.getComName();
                    }
                } catch (RuntimeException e) {
                    log.error("Company not found", e);
                }
            }
        }

        StringBuilder emailBody = new StringBuilder();

        emailBody.append(generateHtmlCancelBookingConfirmation(bookingRead, logoCompany, address, phone, altLogo, email));

        return emailBody;
    }

    public String generateHtmlCancelBookingConfirmation(DefaultRecord.BookingResponse bookingRead, String logoCompany, String comAddress1, String phone, String altLogo, String email) {

        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>");
        html.append("<html lang=\"en\">");
        html.append("<head>");
        html.append("<meta charset=\"UTF-8\">");
        html.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        html.append("<title>Supplier Monitor - v1.0.1</title>");
        html.append("<link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css\">");
        html.append(createEmailHeader());
        html.append("</head>");
        html.append("<body>");
        html.append("<div class=\"container\">");

        DateTimeFormatter dateFormatterCancel = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String formattedDateCancel = LocalDateTime.now().format(dateFormatterCancel);
        // Cabeçalho
        html.append(generateHeader(bookingRead.reference(), formattedDateCancel, logoCompany, altLogo));

        // Detalhes do evento

        html.append(generateCancelSection(bookingRead, formattedDateCancel));

        html.append(generateFooter(logoCompany, comAddress1, phone, email));
        html.append("</body>");
        html.append("</html>");

        return html.toString();
    }

    private StringBuilder createEmailBody(DefaultRecord.BookingResponse bookingRead) {
        CompanyCom companyCom = null;

        String logoCompany = "https://chameleon-cdn.s3.amazonaws.com/buyerConnectX/img/cts.png";
        String altLogo = "Chameleon Travel Shop";
        String address = "1050 Crown Pointe Pkwy, Suite# 500 Atlanta, GA 30338";
        String phone = "+1 404 567 5984";
        String email = "info@chameleontravelshop.com";
        if ((bookingRead != null)) {
            if (bookingRead.bookedBy() != null) {
                try {
                    companyCom = companyComRepository.findByCompanyCom(bookingRead.bookedBy().company().id(), 0l);

                    if (StringUtils.hasText(companyCom.getComLogoheader())) {
                        logoCompany = companyCom.getComLogoheader();
                    }

                    if (StringUtils.hasText(companyCom.getComAddress1())) {
                        address = companyCom.getComAddress1();
                    }

                    if (StringUtils.hasText(companyCom.getComPhone())) {
                        phone = companyCom.getComPhone();
                    }

                    if (StringUtils.hasText(companyCom.getComName())) {
                        altLogo = companyCom.getComName();
                    }
                } catch (RuntimeException e) {
                    log.error("Company not found", e);
                }
            }
        }

        StringBuilder emailBody = new StringBuilder();

        emailBody.append(generateHtml(bookingRead, logoCompany, address, phone, altLogo, email));

        return emailBody;
    }

    public String generateHtml(DefaultRecord.BookingResponse bookingRead, String logoCompany, String comAddress1, String phone, String altLogo, String email) {

        StringBuilder html = new StringBuilder();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        html.append("<!DOCTYPE html>");
        html.append("<html lang=\"en\">");
        html.append("<head>");
        html.append("<meta charset=\"UTF-8\">");
        html.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        html.append("<title>Supplier Monitor - v1.0.1</title>");
        html.append("<link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css\">");
        html.append(createEmailHeader());
        html.append("</head>");
        html.append("<body>");
        html.append("<div class=\"container\">");
        html.append(generateHeader(bookingRead.reference(), bookingRead.create().format(dateFormatter), logoCompany, altLogo));
        html.append("<div class=\"body\">\n" +
                "                <div class=\"title-confirmation\">\n" +
                "                    <h2>Booking confirmation</h2>\n" +
                "                    <h4>\n" +
                "                        Your Event Tickets will be sent to you via your\n" +
                "                        registered email 48-72 hours before your event.\n" +
                "                    </h4>\n" +
                "                </div>\n" +
                "                <hr\n" +
                "                        style=\"\n" +
                "                            border-top: dotted 1px;\n" +
                "                            margin-top: 20px;\n" +
                "                            margin-bottom: 20px;\n" +
                "                        \"\n" +
                "                    />\n" +
                "                <div class=\"title-confirmation\">\n" +
                "                    <h3>Your program</h3>\n" +
                "                </div>");

        // Detalhes do evento
        if (!CollectionUtils.isEmpty(bookingRead.events())) {
            bookingRead.events().forEach(event -> {
                if (event != null && event.event() != null) {
                    var evt = event.event();

                    String competitionName = evt.getCompetition() != null ? evt.getCompetition().getNameEn() : null;
                    String eventName = evt.getNameEn();
                    String sportName = evt.getSport() != null ? evt.getSport().getNameEn() : null;
                    String homeName = evt.getHome() != null ? evt.getHome().getName() : null;
                    String awayName = evt.getAway() != null ? evt.getAway().getName() : null;
                    String venueName = evt.getVenue() != null ? evt.getVenue().getNameEn() : null;
                    String cityName = (evt.getVenue() != null && evt.getVenue().getCity() != null) ? evt.getVenue().getCity().getNameEn() : null;

                    html.append(generateEventSection(
                            competitionName,
                            eventName,
                            sportName,
                            sportName,
                            homeName,
                            awayName,
                            venueName,
                            cityName
                    ));
                }
            });
        }
        Map<Integer, List<DefaultRecord.FlightSegment>> flightsSegments = new HashMap<>();
        bookingRead.flights().forEach(flight -> {
            flight.flightSegments().forEach(segment -> {
                if (flightsSegments.containsKey(segment.segmentSequence())) {
                    flightsSegments.get(segment.segmentSequence()).add(segment);
                } else {
                    flightsSegments.put(segment.segmentSequence(), new ArrayList<>());
                    flightsSegments.get(segment.segmentSequence()).add(segment);
                }
            });
        });

        if (!CollectionUtils.isEmpty(bookingRead.flights())) {
            {
                flightsSegments.forEach((sequence, flightSegments) -> {
                    html.append(flighSegmentHtml());
                    flightSegments.forEach(segment -> {
                        html.append(generateFlightSection(
                                bookingRead.flights().getFirst().recordLocator(),
                                segment.marketing_carrier().name(),
                                segment.flight_code(),
                                segment.departure_point(),
                                segment.arrival_point(),
                                segment.cabin(),
                                dateFormatter));
                    });
                    html.append("</div>");
                });
            }
        }

        if (!CollectionUtils.isEmpty(bookingRead.hotels())) {
            bookingRead.hotels().forEach(hotel -> {
                html.append(generateHotelSection(hotel.name(),
                        hotel.checkIn().format(dateFormatter),
                        hotel.checkOut().format(dateFormatter),
                        hotel.address(),
                        hotel.category(),
                        hotel.hotelBookedRooms()));
            });
            html.append("</div>\n");

        }
        if (!CollectionUtils.isEmpty(bookingRead.transfers())) {
            bookingRead.transfers().forEach(transfer -> {
                html.append(generateTransferSection(transfer.vehicleType(), transfer.pickup().name(), transfer.date().format(dateFormatter),
                        transfer.time().toString(), transfer.dropOff().name(), transfer.note(), transfer.comments()));
                if (transfer.flight() != null) {
                    html.append(createFlightDetails(transfer.flight().airline(), transfer.flight().number(), transfer.flight().airport(), transfer.flight().time().toString()));
                }
            });
        }

        if (!CollectionUtils.isEmpty(bookingRead.dailyTours())) {
            bookingRead.dailyTours().forEach(dailyTour -> {
                html.append(generateDailyTourSection(dailyTour.duration(), dailyTour.dateService().format(dateFormatter), dailyTour.name(), dailyTour.notes(), dailyTour.comments(), dailyTour.pricesIncluded(), dailyTour.pricesNotIncluded(), dailyTour.language(), dailyTour.program(), dailyTour.modalityDescription()));
            });
        }
        html.append("</div>");
        // Rodapé
        html.append(generateFooter(logoCompany, comAddress1, phone, email));
        html.append("</body>");
        html.append("</html>");

        return html.toString();
    }

    private String generateDailyTourSection(int duration, String date, String name, String notes, String comments, String pricesIncluded, String pricesNotIncluded, String language, String program, String modalityDescription) {
        StringBuilder html = new StringBuilder();


        html.append("<div class=\"tour-item\">\n").
                append("    <h2 class=\"tour-item__title\">Daily Tour</h2>\n")
                .append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (name != null) {
            html.append("    <p><i class=\"fas fa-map-marker-alt\"></i><strong>Name: </strong> ")
                    .append(name).append("</p>\n");
        }

        if (date != null) {
            html.append("    <p><i class=\"fas fa-calendar-day\"></i><strong>Date: </strong> ")
                    .append(date).append("</p>\n");
        }

        html.append("    <p><i class=\"fas fa-clock\"></i><strong>Duration: </strong> ")
                .append(LibraryCommons.hoursAndMinutes(duration)).append("</p>\n");

        if (language != null) {
            html.append("    <p><i class=\"fas fa-language\"></i><strong>Language: </strong> ")
                    .append(language).append("</p>\n");
        }
        html.append("</div>");
        html.append("</div>");

        if (comments != null || notes != null || modalityDescription != null) {
            html.append("<div class=\"description_item_14\">\n");
            html.append("    <p><i class=\"fas fa-sticky-note\"></i><strong>Notes: </strong> ")
                    .append(comments != null ? comments + "\n" : "").append(notes != null ? notes + "\n" : "").append(modalityDescription != null ? modalityDescription + "\n" : "").append("</p>\n").append("</div>");
        }

        if (program != null) {
            html.append("<div class=\"description_item_14\">\n");
            html.append("    <p><i class=\"fas fa-route\"></i><strong>Program: </strong> ")
                    .append(program).append("</p>\n").append("</div>");
        }

        if (pricesIncluded != null) {
            html.append("<div class=\"description_item_14\">\n");
            html.append("    <p><i class=\"fas fa-check-circle\"></i><strong>Prices Included: </strong> ");
        }

        if (pricesNotIncluded != null) {
            html.append("<div class=\"description_item_14\">\n");
            html.append("    <p><i class=\"fas fa-times-circle\"></i><strong>Prices Not Included: </strong> ")
                    .append(pricesNotIncluded).append("</p>\n").append("</div>");
        }

        html.append("</div>");

        return html.toString();
    }

    private String flighSegmentHtml() {
        StringBuilder htmlFlightSegment = new StringBuilder();
        htmlFlightSegment.append("<div class=\"tour-item\">\n" +
                "                    <h2 class=\"tour-item__title\">Flight</h2>\n");
        return htmlFlightSegment.toString();
    }

    private String generateHeader(String bookingNumber, String bookingDate, String logoCompany, String altLogo) {
        StringBuilder header = new StringBuilder();
        header.append("<div class=\"header\">");

        // Adicionando a logo
        header.append("<img src=\"")
                .append(logoCompany != null ? logoCompany : "--")
                .append("\" alt=\"")
                .append(altLogo != null ? altLogo : "--")
                .append("\" class=\"header__logo\"/>");

        // Adicionando informações da reserva
        header.append("<div class=\"header__reservation-info\">");

        if (bookingNumber != null) {
            header.append("<p><strong>Booking Reference: </strong>").append(bookingNumber).append("</p>");
        }

        if (bookingDate != null) {
            header.append("<p><strong>Date: </strong>").append(bookingDate).append("</p>");
        }

        header.append("</div>");
        header.append("</div>");

        return header.toString();
    }

    private String generateEventSection(String competition, String eventName, String sport,
                                        String homeTeam, String awayTeam, String venue, String city, String eventDate) {
        StringBuilder html = new StringBuilder();
        html.append("<div class=\"tour-item\">\n")
                .append("    <h3 class=\"tour-item__title\">Event</h3>\n")
                .append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (competition != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <img src=\"https://chameleon-cdn.s3.us-east-1.amazonaws.com/chameleonset/images/competitions/la-liga.png\" alt=\"La Liga Logo\" class=\"competition-logo\"/>\n")
                    .append("                <span class=\"content-text\">&nbsp;").append(competition).append("</span>\n")
                    .append("            </p>\n");
        }

        if (eventName != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <i class=\"fas fa-futbol\"></i>\n")
                    .append("                <span class=\"content-text\">").append(eventName).append("</span>\n")
                    .append("            </p>\n");
        }

        if (homeTeam != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <i class=\"fas fa-futbol\"></i>\n")
                    .append("                <span class=\"content-text\">").append(homeTeam).append("</span>\n")
                    .append("            </p>\n");
        }

        if (awayTeam != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <i class=\"fas fa-futbol\"></i>\n")
                    .append("                <span class=\"content-text\">").append(awayTeam).append("</span>\n")
                    .append("            </p>\n");
        }

        if (venue != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <i class=\"fas fa-map-marker-alt\"></i>\n")
                    .append("                <span class=\"content-text\">").append(venue).append("</span>\n")
                    .append("            </p>\n");
        }

        if (eventDate != null) {
            html.append("            <p class=\"text-wrap\">\n")
                    .append("                <i class=\"fas fa-calendar\"></i>\n")
                    .append("                <span class=\"content-text\">").append(eventDate).append("</span>\n")
                    .append("            </p>\n");
        }

        html.append("        </div>\n")
                .append("    </div>\n");

        if (city != null) {
            html.append("    <p class=\"text-wrap\" style=\"font-size: 14px;\">\n")
                    .append("        <i class=\"fas fa-map-marker-alt\"></i>\n")
                    .append("        <span class=\"content-text\">").append(city).append("</span>\n")
                    .append("    </p>\n");
        }

        html.append("</div>");

        return html.toString();
    }

    private String generateCancelSection(DefaultRecord.BookingResponse bookingRead, String formattedDateCancel) {
        StringBuilder html = new StringBuilder();
        html.append("<div class=\"tour-item\">\n")
                .append("    <h2 class=\"tour-item__title\">Booking Cancelled</h2>\n");

        if (bookingRead != null) {
            html.append("            <div class=\"competition-header text-wrap\">\n")
                    .append("                <p><strong>Booking " + bookingRead.reference() + " </strong><span class=\"content-text\">").append("</div>")
                    .append("            <div>\n")
                    .append(" Your product <strong>" + bookingRead.events().getFirst().event().getNameEn() + "</strong> has been canceled on " + formattedDateCancel)
                    .append("</span></p>\n")
                    .append("            </div>\n");
        }

        html.append("        </div>\n")
                .append("    </div>\n")
                .append("</div>");

        return html.toString();
    }

    private String generateFlightSection(
            String locator,
            String flightAirline,
            String flightNumber,
            DefaultRecord.DeparturePoint departurePoint,
            DefaultRecord.ArrivalPoint arrivalPoint,
            String cabin,
            DateTimeFormatter dateFormatter) {

        StringBuilder html = new StringBuilder();

        html.append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (flightAirline != null) {
            html.append("        <p><i class=\"fas fa-plane\"></i><strong> Reservation code:</strong> ")
                    .append(locator).append("</p>\n");
        }

        if (flightAirline != null) {
            html.append("        <p><i class=\"fas fa-plane\"></i><strong> Airline:</strong> ")
                    .append(flightAirline).append("</p>\n");
        }

        if (departurePoint != null) {
            html.append("        <p><i class=\"fas fa-city\"></i><strong> Airport:</strong> ")
                    .append(departurePoint.city()).append(" (")
                    .append(departurePoint.iata()).append(")</p>\n");
        }

        if (arrivalPoint != null) {
            html.append("        <p><i class=\"fas fa-city\"></i><strong> Airport:</strong> ")
                    .append(arrivalPoint.city()).append(" (")
                    .append(arrivalPoint.iata()).append(")</p>\n");
        }

        if (departurePoint != null && departurePoint.timestamp() != null) {
            String[] timestampParts = departurePoint.timestamp().split("T");
            html.append("        <p><i class=\"fas fa-calendar-alt\"></i><strong> Flight Date :</strong> ")
                    .append(LocalDate.parse(timestampParts[0]).format(dateFormatter)).append("</p>\n");
            html.append("        <p><i class=\"fas fa-clock\"></i><strong> Flight Time :</strong> ")
                    .append(timestampParts[1]).append("</p>\n");
        }

        if (flightNumber != null) {
            html.append("        <p><i class=\"fas fa-plane\"></i><strong> Flight Number:</strong> ")
                    .append(flightNumber).append("</p>\n");
        }

        if (cabin != null) {
            html.append("        <p><i class=\"fas fa-chair\"></i><strong> Cabin:</strong> ")
                    .append(cabin).append("</p>\n");
        }

        html.append("        </div>\n")
                .append("    </div>\n")
                .append("    <hr style=\"border-top: dotted 1px; margin-top: 20px; margin-bottom: 20px;\"/>\n");


        return html.toString();
    }

    private String generateHotelSection(
            String hotelName, String checkIn, String checkOut,
            String hotelAddress, String category,
            List<DefaultRecord.HotelBookedRoom> hotelBookedRooms
    ) {
        StringBuilder html = new StringBuilder();

        html.append("<div class=\"tour-item\">\n")
                .append("    <h2 class=\"tour-item__title\">Hotel</h2>\n")
                .append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (hotelName != null) {
            html.append("        <p><i class=\"fas fa-hotel\"></i><strong> Name:</strong> ")
                    .append(hotelName).append("</p>\n");
        }

        if (hotelAddress != null) {
            html.append("        <p><i class=\"fas fa-map\"></i><strong> Address:</strong> ")
                    .append(hotelAddress).append("</p>\n");
        }

        if (checkIn != null) {
            html.append("        <p><i class=\"fas fa-calendar-alt\"></i><strong> Check-in:</strong> ")
                    .append(checkIn).append("</p>\n");
        }

        if (checkOut != null) {
            html.append("        <p><i class=\"fas fa-calendar-alt\"></i><strong> Check-out:</strong> ")
                    .append(checkOut).append("</p>\n");
        }

        if (hotelBookedRooms != null && !hotelBookedRooms.isEmpty()) {
            for (DefaultRecord.HotelBookedRoom room : hotelBookedRooms) {
                if (room.board() != null) {
                    html.append("        <p><i class=\"fas fa-bed\"></i><strong> Room Type:</strong> ")
                            .append(room.board()).append("</p>\n");
                }
            }
        }

        html.append("</div>\n")
                .append("</div>");

        return html.toString();
    }

    private String generateTransferSection(
            String vehicleType, String pickupLocation, String pickupDate,
            String pickupTime, String dropOffLocation, String description,
            String specialRequest) {
        StringBuilder html = new StringBuilder();
        html.append("<div class=\"tour-item\">\n")
                .append("    <div class=\"tour-item__title\">Transfer</div>\n")
                .append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (vehicleType != null) {
            html.append("            <p><strong>Vehicle:</strong> <span class=\"content-text\">")
                    .append(vehicleType).append("</span></p>\n");
        }

        html.append("            <p><strong>Type:</strong> <span class=\"content-text\">Private</span></p>\n");

        if (pickupLocation != null) {
            html.append("            <p><strong>Pickup:</strong> <span class=\"content-text\">")
                    .append(pickupLocation).append("</span></p>\n");
        }
        if (pickupDate != null) {
            html.append("            <p><strong>Pickup Date:</strong> <span class=\"content-text\">")
                    .append(pickupDate).append("</span></p>\n");
        }
        if (pickupTime != null) {
            html.append("            <p><strong>Pickup Time:</strong> <span class=\"content-text\">")
                    .append(pickupTime).append("</span></p>\n");
        }

        html.append("        </div>\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (dropOffLocation != null) {
            html.append("            <p><strong>Drop Off:</strong> <span class=\"content-text\">")
                    .append(dropOffLocation).append("</span></p>\n");
        }
        if (description != null) {
            html.append("            <p><strong>Description:</strong> <span class=\"content-text\">")
                    .append(description).append("</span></p>\n");
        }
        if (specialRequest != null) {
            html.append("            <p><strong>Special Request:</strong> <span class=\"content-text\">")
                    .append(specialRequest).append("</span></p>\n");
        }

        html.append("        </div>\n")
                .append("    </div>\n")
                .append("</div>\n");

        return html.toString();
    }

    private String createFlightDetails(String airline, String flightNumber, String airport, String flightTime) {
        StringBuilder html = new StringBuilder();
        html.append("<div class=\"flight-section\">\n")
                .append("    <h2 class=\"tour-item__title\">Flight Details</h2>\n")
                .append("    <div class=\"tour-item__columns\">\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (airline != null) {
            html.append("            <p class=\"content-text\"><i class=\"fas fa-plane\"></i><strong> Airline:</strong> <span class=\"content-text\">")
                    .append(airline).append("</span></p>\n");
        }
        if (flightNumber != null) {
            html.append("            <p class=\"content-text\"><i class=\"fas fa-plane\"></i><strong> Flight Number:</strong> <span class=\"content-text\">")
                    .append(flightNumber).append("</span></p>\n");
        }
        if (airport != null) {
            html.append("            <p class=\"content-text\"><i class=\"fas fa-plane\"></i><strong> Airport:</strong> <span class=\"content-text\">")
                    .append(airport).append("</span></p>\n");
        }

        html.append("        </div>\n")
                .append("        <div class=\"tour-item__column\">\n");

        if (flightTime != null) {
            html.append("            <p class=\"content-text\"><i class=\"fas fa-clock\"></i><strong> Flight Time:</strong> <span class=\"content-text\">")
                    .append(flightTime).append("</span></p>\n");
        }

        html.append("        </div>\n")
                .append("    </div>\n")
                .append("</div>");

        return html.toString();
    }

    private static String generateFooter(String logoCompany, String comAddress1, String phone, String email) {
        return "<div class=\"footer\">" +
                "<img src=\"" + logoCompany + "\" alt=\"Staydium Logo\" class=\"footer__logo\">" +
                "<p>" + comAddress1 + "</p>" +
                "<p>" + phone + " | " + email + "</p>" +
                "</div>";
    }

    private StringBuilder createEmailHeader() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<style>\n" +
                "            /* Estilos gerais */\n" +
                "            body {\n" +
                "            font-family: Arial, sans-serif;\n" +
                "            margin: 0;\n" +
                "            padding: 0;\n" +
                "            background-color: #f6f6f6;\n" +
                "            }\n" +
                "            .container {\n" +
                "            max-width: 800px;\n" +
                "            margin: 0 auto;\n" +
                "            padding: 20px;\n" +
                "            background-color: #ffffff;\n" +
                "            border-radius: 5px;\n" +
                "            box-shadow: 0px 2px 10px rgba(0, 0, 0, 0.1);\n" +
                "            }\n" +
                "            /* Cabeçalho */\n" +
                "            .header {\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            justify-content: space-between;\n" +
                "            margin-bottom: 30px;\n" +
                "            background-color: #2158ac;\n" +
                "            color: #ffffff;\n" +
                "            padding: 20px;\n" +
                "            border-radius: 5px 5px 0 0;\n" +
                "            }\n" +
                "            .header__logo {\n" +
                "            max-width: 150px;\n" +
                "            }\n" +
                "            .header__reservation-info {\n" +
                "            text-align: right;\n" +
                "            }\n" +
                "            .header__reservation-info p {\n" +
                "            margin: 5px 0;\n" +
                "            font-size: 14px;\n" +
                "            }\n" +
                "            .header__reservation-info strong {\n" +
                "            color: #f2c94c;\n" +
                "            }\n" +
                "            .header_customer-info p {\n" +
                "            margin: 5px 0;\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            }\n" +
                "            /* Corpo */\n" +
                "            .body {\n" +
                "            margin-bottom: 30px;\n" +
                "            }\n" +
                "            .title-confirmation {\n" +
                "            text-align: center;\n" +
                "            }\n" +
                "            .tour-item {\n" +
                "            margin-bottom: 20px;\n" +
                "            padding: 20px;\n" +
                "            background-color: #f5f5f5;\n" +
                "            border-radius: 5px;\n" +
                "            }\n" +
                "            .tour-item__title {\n" +
                "            margin: 0;\n" +
                "            font-size: 18px;\n" +
                "            color: #333333;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            margin-bottom: 30px;\n" +
                "            }\n" +
                "            .tour-item__title i {\n" +
                "            margin-right: 10px;\n" +
                "            }\n" +
                "            .tour-item__info {\n" +
                "            margin-top: 20px;\n" +
                "            }\n" +
                "            .tour-item__column {\n" +
                "            display: grid;\n" +
                "            grid-template-columns: 1fr 1fr;\n" +
                "            gap: 10px;\n" +
                "            color: #555555;\n" +
                "            }\n" +
                "            .tour-item__column p {\n" +
                "            margin: 0;\n" +
                "            font-size: 14px;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            }\n" +
                "            @media (max-width: 767px) {\n" +
                "            .tour-item__column {\n" +
                "            display: contents;\n" +
                "            grid-template-columns: 1fr 1fr;\n" +
                "            gap: 10px;\n" +
                "            color: #555555;\n" +
                "            }\n" +
                "            .tour-item__column p {\n" +
                "            margin: 10px 0;\n" +
                "            }\n" +
                "            }\n" +
                "            .tour-item__column p i {\n" +
                "            margin-right: 10px;\n" +
                "            }\n" +
                "            /* Rodapé */\n" +
                "            .footer {\n" +
                "            text-align: center;\n" +
                "            background-color: #2158ac;\n" +
                "            color: #ffffff;\n" +
                "            padding: 20px;\n" +
                "            border-radius: 0 0 5px 5px;\n" +
                "            }\n" +
                "            .footer__logo {\n" +
                "            max-width: 150px;\n" +
                "            margin-bottom: 10px;\n" +
                "            }\n" +
                "            .footer__info {\n" +
                "            margin-bottom: 10px;\n" +
                "            font-size: 12px;\n" +
                "            }\n" +
                "            .footer__info p {\n" +
                "            margin: 5px 0;\n" +
                "            }\n" +
                "            strong {\n" +
                "            color: #555555;\n" +
                "            font-size: 14px;\n" +
                "            }\n" +
                "            label {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            }\n" +
                "            .iconfooter {\n" +
                "            font-size: 30px;\n" +
                "            margin: 5px;\n" +
                "            }\n" +
                "            .title_item_14 {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            font-weight: 600;\n" +
                "            margin-bottom: 5px;\n" +
                "            }\n" +
                "            .description_item_14 {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            }\n" +
                "            .title_itinerary {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            font-weight: 600;\n" +
                "            }\n" +
                "            .sub_title_itinerary {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "            font-weight: 400;\n" +
                "            }\n" +
                "            .hr-doted {\n" +
                "            border-top: 1px dashed #555555;\n" +
                "            }\n" +
                "            .competition-header {\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            gap: 10px;\n" +
                "            margin-bottom: 8px;\n" +
                "            flex-wrap: wrap;\n" +
                "            }\n" +
                "            .competition-logo {\n" +
                "            width: 32px;\n" +
                "            height: 32px;\n" +
                "            flex-shrink: 0;\n" +
                "            object-fit: contain;\n" +
                "            }\n" +
                "            .competition-header p {\n" +
                "            margin: 0;\n" +
                "            max-width: calc(100% - 42px);\n" +
                "            overflow: hidden;\n" +
                "            text-overflow: ellipsis;\n" +
                "            }\n" +
                "            .tour-item__column p {\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            white-space: nowrap;\n" +
                "            overflow: hidden;\n" +
                "            text-overflow: ellipsis;\n" +
                "            .tour-item__column p strong {\n" +
                "            font-weight: 600;\n" +
                "            margin-right: 10px;\n" +
                "            flex-shrink: 0;\n" +
                "            }\n" +
                "            .tour-item__column p span.content-text {\n" +
                "            flex: 1;\n" +
                "            overflow: hidden;\n" +
                "            text-overflow: ellipsis;\n" +
                "            }\n" + ".description_item_14 {\n" +
                "            font-size: 14px;\n" +
                "            color: #555555;\n" +
                "        }\n" +
                "        </style>");

        return stringBuilder;
    }

    private String returnHotelRooms(List<DefaultRecord.HotelBookedRoom> hotelBookedRooms) {
        StringBuilder returnHotelRooms = new StringBuilder();

        hotelBookedRooms.forEach(hotelBookedRoom -> {
            returnHotelRooms.append(
                    "<div class=\"room-item\">" +
                            "<p><i class=\"fas fa-bed\"></i><strong> Room Type:</strong> " + hotelBookedRoom.description() + "</p>" +
                            "<p><i class=\"fas fa-info-circle\"></i><strong> Description:</strong> " + hotelBookedRoom.board() + "</p>" +
                            buildGuestSection(hotelBookedRoom.guests()) +
                            "</div>"
            );
        });

        return returnHotelRooms.toString();
    }

    private String buildGuestSection(List<DefaultRecord.Guest> guests) {
        StringBuilder guestSection = new StringBuilder();
        // Loop through each guest
        for (int i = 0; i < guests.size(); i++) {
            DefaultRecord.Guest guest = guests.get(i);

            // Guest heading with number if multiple guests
            if (guests.size() > 1) {
                guestSection.append("<h3><strong>Guest #" + (i + 1) + "</strong></h3>");
            } else {
                guestSection.append("<h3><strong>Guests</strong></h3>");
            }

            // Guest details
            guestSection.append("<p><i class=\"fas fa-user\"></i><strong> Name:</strong> " + guest.firstName() + " " + guest.lastName() + "</p>");

            // Add email if available
            if (guest.email() != null) {
                guestSection.append("<p><i class=\"fas fa-envelope\"></i><strong> Email:</strong> " + guest.email() + "</p>");
            }

            // Add phone if available
            if (guest.phone() != null) {
                guestSection.append("<p><i class=\"fas fa-phone\"></i><strong> Phone:</strong> " + guest.phone() + "</p>");
            }

        }

        return guestSection.toString();
    }

    public DefaultRecord.BookingResponse readBooking(UUID companyId, UUID userId, UUID bookingId) {
        DefaultRecord.BookingResponse bookingResponse = null;

        BookingBok bokRead = bookingBokRepository.findBookingBok(companyId, userId, bookingId);
        if (bokRead == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking Not Found");

        List<DefaultRecord.EventBooked> events = null;
        if (bokRead.getBookingeventBevs() != null)
            events = new ArrayList<>(bokRead.getBookingeventBevs().stream().map(libraryConverterCommons::convertToEventBooked).toList());

        List<DefaultRecord.FlightBooked> flights = null;
        if (bokRead.getBookingflightBfls() != null)
            flights = new ArrayList<>(bokRead.getBookingflightBfls().stream().map(libraryConverterCommons::converToFlightBooked).toList());

        List<DefaultRecord.Transfer> transfers = null;
        if (bokRead.getBookingtransferBkts() != null)
            transfers = new ArrayList<>(bokRead.getBookingtransferBkts().stream().map(libraryConverterCommons::convertToTransfer).toList());

        List<DefaultRecord.HotelBooked> hotelBookeds = null;
        if (bokRead.getBookinghotelBkhs() != null)
            hotelBookeds = new ArrayList<>(bokRead.getBookinghotelBkhs().stream().map(libraryConverterCommons::convertToHotelBooked).toList());

        List<DefaultRecord.DailyTourBooked> dailyTourBookeds = null;
        if (bokRead.getBookingdailytourBkds() != null)
            dailyTourBookeds = new ArrayList<>(bokRead.getBookingdailytourBkds().stream().map(libraryConverterCommons::convertToDailyTourBooked).toList());

        List<DefaultRecord.PaymentReceived> paymentReceived = null;
        if (bokRead.getBookingpaymentBkps() != null)
            paymentReceived = new ArrayList<>(bokRead.getBookingpaymentBkps().stream().map(libraryConverterCommons::convertToPaymentReceived).toList());

        bookingResponse = new DefaultRecord.BookingResponse(
                bokRead.getId(),
                bokRead.getBokReference(),
                Constants.BOOKING_STATUS.PENDING,
                bokRead.getBokCreate(),
                bokRead.getBokLastupdate(),
                new DefaultRecord.BookedBy(
                        new DefaultRecord.Company(bokRead.getCompanyuserCou().getCompanyCom().getId().getComId(),
                                bokRead.getCompanyuserCou().getCompanyCom().getId().getComSequence(),
                                bokRead.getCompanyuserCou().getCompanyCom().getComName()),
                        bokRead.getCompanyuserCou().getId().getCouId(),
                        bokRead.getCompanyuserCou().getCouFirstname() + " " + bokRead.getCompanyuserCou().getCouLastname()
                ),
                bokRead.getBokObs(),
                null,
                bokRead.getBokIp(),
                events,
                flights,
                transfers,
                hotelBookeds,
                dailyTourBookeds,
                paymentReceived,
                null,
                null
        );

        return bookingResponse;
    }
}
