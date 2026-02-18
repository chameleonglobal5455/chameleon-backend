package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetbooking.domain.dto.servicebooking.SoapEnvelope;
import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.chameleonglobal.chameleonsetbooking.exception.ChameleonException;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyuserCouRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
public class ChameleonDailyTourBookingService extends MainBookingServiceIntegration {
    protected Marshaller marshaller;

    public ChameleonDailyTourBookingService(CompanyintegratorCinRepository companyintegratorCinRepository,
                                            CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository,
                                            WebClient.Builder webClientBuilder) {
        super(companyintegratorCinRepository, companyComRepository, companyuserCouRepository, webClientBuilder);

        try {
            JAXBContext context = JAXBContext.newInstance(DailyTour.class);
            this.marshaller = context.createMarshaller();
            this.marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            this.marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DefaultRecord.OrderBooking createRequest(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis) {
        return null;
    }

    @Override
    public BookingeventBev makeBookingEvent(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public BookingflightBfl makeBookingFlight(UUID companyId, String comments, DefaultRecord.FlightBookingSetRequest flightBookingSetRequest, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public BookinghotelBkh makeBookingHotel(UUID companyId, String comments, Hotel hotel, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments, TransferItemAvail transferItemAvail, CalculatedPrice calculatedPrice) {
        return List.of();
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingFlight(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingHotel(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingTransfer(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingDailyTour(String bookingDailyTourId) {
        try {
            loadAllConfig();

            String chameleonBookingRequest = buildSoapCancelBookingDailyourRQ(bookingDailyTourId);

            return cancelDailyTour(chameleonBookingRequest);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Not cancelled");
        }
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingEvent(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments, DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception {
        loadAllConfig();

        List<BookingdailytourBkd> bookingDailyTours = null;

        String chameleonBookingRQ = buildServiceBookingRequest(dailyTour);

        log.info("chameleonBookingRQ: {}", chameleonBookingRQ);

        BookingdailytourBkd bookingDailyTourConfirmation = bookingDailyTour(chameleonBookingRQ, calculatedPrice);
        if (bookingDailyTourConfirmation != null) {
            bookingDailyTours = List.of(bookingDailyTourConfirmation);
        }

        return bookingDailyTours;
    }

    private BookingdailytourBkd bookingDailyTour(String dailyTourRequest, CalculatedPrice calculatedPrice) {
        AtomicReference<String> chameleonResponse = new AtomicReference<>();
        Mono<SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/BookingTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(dailyTourRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {
                        chameleonResponse.set(xmlString);
                        JAXBContext jaxbContext = JAXBContext.newInstance(SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

        SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getServiceBookingResponse() != null) {
                    BookingdailytourBkd bookingdailytourBkd = createBookingdailytourBkd(dailyTourRequest, chameleonResponse.get(), soapEnvelope.getBody().getServiceBookingResponse().getBookingRS(), calculatedPrice);
                    return bookingdailytourBkd;
                }
            }
        }

        return null;
    }

    private BookingdailytourBkd createBookingdailytourBkd(String chameleonBookingRequest,
                                                          String chameleonBookingResponse,
                                                          BookingRS bookingRS,
                                                          CalculatedPrice calculatedPrice) {
        BookingdailytourBkd bookingdailytourBkd = new BookingdailytourBkd(
                new BookingdailytourBkdId(
                        null,
                        UUID.randomUUID()
                )
        );

        Booking bookingRs = bookingRS.getBookings().getBooking().getFirst();
        BookingDailyTour firstBookingDailyTour = bookingRs.getBookingDailyTours().getBookingDailyTour().getFirst();

        bookingdailytourBkd.setBkdCreate(LocalDate.now());
        bookingdailytourBkd.setBkdBooking(new BookingBok());
        bookingdailytourBkd.setBkdIntegrator(companyintegratorCin != null ? companyintegratorCin : bookingdailytourBkd.getBkdIntegrator());
        bookingdailytourBkd.setBkdSequence(0);
        bookingdailytourBkd.setBkdAmount(bookingRs.getTotalSaleprice() != null ? bookingRs.getTotalSaleprice().doubleValue() : 0.0);
        bookingdailytourBkd.setBkdCurrency(bookingRs.getCurrency() != null && bookingRs.getCurrency().getCode() != null ? bookingRs.getCurrency().getCode() : null);
        bookingdailytourBkd.setBkdCode(firstBookingDailyTour.getDailyTourcode() != null ? firstBookingDailyTour.getDailyTourcode() : null);
        bookingdailytourBkd.setBkdComment(firstBookingDailyTour.getCommentContract() != null ? firstBookingDailyTour.getCommentContract() : null);
        if (firstBookingDailyTour.getServiceDate() != null) {
            String serviceDateStr = firstBookingDailyTour.getServiceDate().toString();
            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
            Date date = null;
            try {
                date = sdf.parse(serviceDateStr);
                LocalDate serviceDate = date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                bookingdailytourBkd.setBkdDate(serviceDate);

            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }

        bookingdailytourBkd.setBkdDurationtype(firstBookingDailyTour.getDurationType() != null ? firstBookingDailyTour.getDurationType() : null);
        bookingdailytourBkd.setBkdDurationvalue(firstBookingDailyTour.getDuration() != null ? firstBookingDailyTour.getDuration().intValue() : null);
        bookingdailytourBkd.setBkdIntegratorOrder(firstBookingDailyTour.getBookingId() != null ? firstBookingDailyTour.getBookingId().toString() : null);
        bookingdailytourBkd.setBkdLanguage(firstBookingDailyTour.getLanguages() != null ? firstBookingDailyTour.getLanguages() : null);
        bookingdailytourBkd.setBkdModality(firstBookingDailyTour.getModalityDetails() != null ? firstBookingDailyTour.getModalityDetails() : null);
        bookingdailytourBkd.setBkdModalitydescription(firstBookingDailyTour.getModality() != null && firstBookingDailyTour.getModality().getDescription() != null ? firstBookingDailyTour.getModality().getDescription() : null);
        bookingdailytourBkd.setBkdName(firstBookingDailyTour.getDailyTourName() != null ? firstBookingDailyTour.getDailyTourName() : null);
        bookingdailytourBkd.setBkdNote(firstBookingDailyTour.getInvoiceNote() != null ? firstBookingDailyTour.getInvoiceNote() : null);
        bookingdailytourBkd.setBkdPricesincludes(firstBookingDailyTour.getPriceIncludes() != null ? firstBookingDailyTour.getPriceIncludes() : null);
        bookingdailytourBkd.setBkdPricesnoincludes(firstBookingDailyTour.getPriceNonIncludes() != null ? firstBookingDailyTour.getPriceNonIncludes() : null);
        bookingdailytourBkd.setBkdProgram(firstBookingDailyTour.getProgram() != null ? firstBookingDailyTour.getProgram() : null);
        bookingdailytourBkd.setBkdRequestapi(chameleonBookingRequest != null ? chameleonBookingRequest : null);
        bookingdailytourBkd.setBkdResponseapi(chameleonBookingResponse != null ? chameleonBookingResponse : null);
        bookingdailytourBkd.setBkdStatus(bookingRs.getStatus() != null && bookingRs.getStatus().getCode() != null ? bookingRs.getStatus().getCode() : null);

        createBookingDailyTourPrice(calculatedPrice, bookingdailytourBkd);

        return bookingdailytourBkd;
    }

    private String buildServiceBookingRequest(DailyTour dailyTour) {

        dailyTour.setServiceDate(LibraryCommons.dateToXMLGregorianCalendar(LibraryCommons.strToDate(dailyTour.getRates().getRate().getFirst().getRateDate(), "yyyy-MM-dd")));
        dailyTour.setServiceDateTo(LibraryCommons.strToDate(dailyTour.getRates().getRate().getFirst().getRateDate(), "yyyy-MM-dd"));
        dailyTour.setTotalADT((short) dailyTour.getGuests().getGuest().stream().filter(adt -> adt.getPaxType().equalsIgnoreCase("AD")).count());
        dailyTour.setMeetingPointInformed(String.valueOf(dailyTour.getMeetingPoints().getMeetingPoint().getFirst().getMeetingPointId()));

        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/" xmlns:ns="http://www.opentravel.org/OTA/2003/05">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:ServiceBooking>
                                    <BookingRQ BookingUUID="%s" xmlns:ns2="http://www.opentravel.org/OTA/2003/05">
                                        <RequestIP>0.0.0.1</RequestIP>
                                        <SupplierID>CTS</SupplierID>
                                        <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <Currency>%s</Currency>
                                        <Language code="en_US"/>
                                        <IsRecursiveProcess>false</IsRecursiveProcess>
                                        <Enable>false</Enable>
                                        <DontSendEmail>false</DontSendEmail>
                                        <DateFrom>%s</DateFrom>
                                        <DateTo>%s</DateTo>
                                        <DailyTours>
                                            %s
                                        </DailyTours>
                                        <RequestDate>%s</RequestDate>
                                        <SearchAllDispatch>false</SearchAllDispatch>
                                        <SearchResourceOnProducts>false</SearchResourceOnProducts>
                                        <Reference>%s</Reference>
                                    </BookingRQ>
                                </web:ServiceBooking>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                UUID.randomUUID(),
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                dailyTour.getServiceDate(),
                dailyTour.getServiceDate(),
                returnDailyTourItemXML(dailyTour),
                ZonedDateTime.now(ZoneOffset.ofHours(-3)).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME),
                dailyTour.getSpecialRequest());
    }

    private String returnDailyTourItemXML(DailyTour dailyTour) {
        try {
            StringWriter writer = new StringWriter();
            this.marshaller.marshal(dailyTour, writer);

            return writer.toString();
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    private void createBookingDailyTourPrice(CalculatedPrice calculatedPrice, BookingdailytourBkd bookingdailytourBkd) {

        if (bookingdailytourBkd.getBookingdailytourpriceBdps() != null)
            bookingdailytourBkd.setBookingdailytourpriceBdps(new HashSet<>());


        loadAllComposition(calculatedPrice);

        //We need to add all calculated price inside the system;
        //Integrator -> Company
        BookingdailytourpriceBdp bhpIntegratorToCompany = createBookingDailyTourpriceBdp(bookingdailytourBkd.getId().getBkdId(), 0);
        bhpIntegratorToCompany.setBdpIntegratorfrom(bookingdailytourBkd.getBkdIntegrator());
        bhpIntegratorToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpIntegratorToCompany.setBdpCurrencyNet(calculatedPrice.getNet().getCurrency());
        bhpIntegratorToCompany.setBdpNet(calculatedPrice.getNet().getAmount());
        if (calculatedPrice.getRate() > 0.0)
            bhpIntegratorToCompany.setBdpRate(calculatedPrice.getRate());
        bhpIntegratorToCompany.setBdpCurrencysales(calculatedPrice.getSales().getCurrency());
        bhpIntegratorToCompany.setBdpSales(bhpIntegratorToCompany.getBdpNet() * bhpIntegratorToCompany.getBdpRate());
        bookingdailytourBkd.getBookingdailytourpriceBdps().add(bhpIntegratorToCompany);

        //Company -> Company
        BookingdailytourpriceBdp bhpCompanyToCompany = createBookingDailyTourpriceBdp(bookingdailytourBkd.getId().getBkdId(), 1);
        bhpCompanyToCompany.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompany.setBdpCurrencyNet(calculatedPrice.getSales().getCurrency());
        bhpCompanyToCompany.setBdpNet(bhpIntegratorToCompany.getBdpSales());
        if (compCompanyMarkup != null) {
            bhpCompanyToCompany.setBdpMkpType(compCompanyMarkup.getPercent_or_amount());
            bhpCompanyToCompany.setBdpMkpValue(compCompanyMarkup.getConfig_value());
            bhpCompanyToCompany.setBdpMkpCalculated(compCompanyMarkup.getAmount());
        }
        if (compCompanyCommission != null) {
            bhpCompanyToCompany.setBdpCommType(compCompanyCommission.getPercent_or_amount());
            bhpCompanyToCompany.setBdpCommValue(compCompanyCommission.getConfig_value());
            bhpCompanyToCompany.setBdpCommCalculated(compCompanyCommission.getAmount());
        }
        bhpCompanyToCompany.setBdpCurrencysales(bhpIntegratorToCompany.getBdpCurrencysales());
        bhpCompanyToCompany.setBdpSales(bhpCompanyToCompany.getBdpNet() + bhpCompanyToCompany.getBdpMkpCalculated() + bhpCompanyToCompany.getBdpCommCalculated());
        bookingdailytourBkd.getBookingdailytourpriceBdps().add(bhpCompanyToCompany);

        //Company -> User Logged
        BookingdailytourpriceBdp bhpCompanyToCompanyUser = createBookingDailyTourpriceBdp(bookingdailytourBkd.getId().getBkdId(), 2);
        bhpCompanyToCompanyUser.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompanyUser.setCompanyuserCouTo(new CompanyuserCou(new CompanyuserCouId(UUID.fromString(this.companyId), 0, UUID.fromString(this.userId))));
        bhpCompanyToCompanyUser.setBdpCurrencyNet(bhpCompanyToCompany.getBdpCurrencysales());
        bhpCompanyToCompanyUser.setBdpNet(bhpCompanyToCompany.getBdpSales());
        if (compCommissionUser != null) {
            bhpCompanyToCompanyUser.setBdpCommType(compCommissionUser.getPercent_or_amount());
            bhpCompanyToCompanyUser.setBdpCommValue(compCommissionUser.getConfig_value());
            bhpCompanyToCompanyUser.setBdpCommCalculated(compCommissionUser.getAmount());
        }
        bhpCompanyToCompanyUser.setBdpCurrencysales(bhpCompanyToCompany.getBdpCurrencysales());
        bhpCompanyToCompanyUser.setBdpSales(bhpCompanyToCompanyUser.getBdpNet() + bhpCompanyToCompanyUser.getBdpCommCalculated());
        bookingdailytourBkd.getBookingdailytourpriceBdps().add(bhpCompanyToCompanyUser);
    }

    private BookingdailytourpriceBdp createBookingDailyTourpriceBdp(UUID bdpDailyTour, Integer bdpSequence) {
        BookingdailytourpriceBdp bookingdailytourpriceBdp = new BookingdailytourpriceBdp(new BookingdailytourpriceBdpId(bdpSequence, null, bdpDailyTour));
        bookingdailytourpriceBdp.setBdpRate(1.0);
        bookingdailytourpriceBdp.setBdpMkpType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingdailytourpriceBdp.setBdpMkpValue(0.0);
        bookingdailytourpriceBdp.setBdpMkpCalculated(0.0);
        bookingdailytourpriceBdp.setBdpCommType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingdailytourpriceBdp.setBdpCommValue(0.0);
        bookingdailytourpriceBdp.setBdpCommCalculated(0.0);

        return bookingdailytourpriceBdp;
    }

    private String buildSoapCancelBookingDailyourRQ(String dailyTourId) {
        String soapRQ = null;
        try {

            soapRQ = String.format("<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.chameleonws.com/\">\n" +
                            "   <soapenv:Header/>\n" +
                            "   <soapenv:Body>\n" +
                            "      <web:CancelBooking>\n" +
                            "         <CancelBookingRQ BookingId=\"%s\">\n" +
                            "            <Login User=\"%s\" Password=\"%s\" PasswordEncrypted=\"true\" CmsUser=\"true\"/>\n" +
                            "            <DailyTours>\n" +
                            "               <DailyTour Id=\"0\"></DailyTour>\n" +
                            "            </DailyTours>\n" +
                            "         </CancelBookingRQ>\n" +
                            "      </web:CancelBooking>\n" +
                            "   </soapenv:Body>\n" +
                            "</soapenv:Envelope>",
                    dailyTourId,
                    this.chameleonConnectionParameters.username(),
                    this.chameleonConnectionParameters.password());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return soapRQ;
    }

    private CancelBookingRS cancelDailyTour(String dailyTourRequest) {
        AtomicReference<String> chameleonResponse = new AtomicReference<>();
        Mono<com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/BookingTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(dailyTourRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {
                        chameleonResponse.set(xmlString);
                        JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

        com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getCancelBookingResponse() != null &&
                        soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS() != null) {

                    if (soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote() != null) {
                        log.info(soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote());
                    }

                    return soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS();
                }
            }
        } else {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to cancel daily tour");
        }

        return null;
    }
}
