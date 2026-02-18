package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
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
import org.springframework.util.CollectionUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.io.StringWriter;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
public class ChameleonTransferBookingService extends MainBookingServiceIntegration {
    protected Marshaller marshaller;

    protected ChameleonTransferBookingService(CompanyintegratorCinRepository companyintegratorCinRepository,
                                              CompanyComRepository companyComRepository,
                                              CompanyuserCouRepository companyuserCouRepository,
                                              WebClient.Builder webClientBuilder) {
        super(companyintegratorCinRepository, companyComRepository, companyuserCouRepository,
                webClientBuilder);

        try {
            JAXBContext context = JAXBContext.newInstance(TransferItem.class);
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
    public List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments, DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception {
        return null;
    }

    @Override
    public BookinghotelBkh makeBookingHotel(UUID companyId, String comments, Hotel hotel, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingHotel(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingTransfer(String hotelId) {
        try {
            loadAllConfig();

            String chameleonBookingRequest = buildSoapCancelBookingTransferRQ(hotelId);

            return cancelTransfer(chameleonBookingRequest);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Not cancelled");
        }
    }

    @Override
    public CancelBookingRS cancelBookingDailyTour(String hotelId) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingEvent(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingFlight(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments, TransferItemAvail transferItemAvail,
                                                        CalculatedPrice calculatedPrice) throws Exception {
        loadAllConfig();

        List<BookingtransferBkt> bookingtransferBkt = null;

        //Create the Request to make the process
        String chameleonBookingRQ = buildServiceBookingRequest(transferItemAvail);
        AtomicReference<String> chameleonBookingRS = new AtomicReference<>("");
        log.info("chameleonBookingRQ: {}", chameleonBookingRQ);

        Mono<SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/BookingTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(chameleonBookingRQ)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    chameleonBookingRS.set(xmlString);

                    try {
                        // Use JAXB or other XML parser to convert the XML string to your object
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
                    if (soapEnvelope.getBody().getServiceBookingResponse().getBookingRS() != null) {
                        if (soapEnvelope.getBody().getServiceBookingResponse().getBookingRS().getBookings() != null) {
                            if (!CollectionUtils.isEmpty(soapEnvelope.getBody().getServiceBookingResponse().getBookingRS().getBookings().getBooking())) {
                                bookingtransferBkt = createBookingtransferBkt(
                                        soapEnvelope.getBody().getServiceBookingResponse().getBookingRS().getBookings().getBooking(),
                                        chameleonBookingRQ, chameleonBookingRS.get(), calculatedPrice
                                );
                            }
                        }
                    }
                }
            }
        }

        return bookingtransferBkt;
    }

    private List<BookingtransferBkt> createBookingtransferBkt(List<Booking> booking, String chameleonBookingRQ,
                                                              String chameleonBookingRS, CalculatedPrice calculatedPrice) {
        List<BookingtransferBkt> bookingtransferBktList = new ArrayList<>();

        booking.forEach(bookingItem -> {
            if (bookingItem.getBookingTransfers() != null) {
                if (!CollectionUtils.isEmpty(bookingItem.getBookingTransfers().getBookingTransfers())) {
                    bookingItem.getBookingTransfers().getBookingTransfers().forEach(transferItem -> {
                        BookingtransferBkt bookingtransferBkt = new BookingtransferBkt(
                                new BookingtransferBktId(
                                        UUID.randomUUID(),
                                        null
                                )
                        );

                        StringBuilder notes = new StringBuilder();
                        if (transferItem.getTransfer().getTransferTermAndConditions() != null) {
                            transferItem.getTransfer().getTransferTermAndConditions().getTransferTermAndCondition().forEach(
                                    transferTermAndCondition -> notes.append(transferTermAndCondition.getTermOfCondition()).append("\n"));
                        }

                        bookingtransferBkt.setBktSequence(bookingtransferBktList.size());
                        bookingtransferBkt.setBktBooking(new BookingBok());
                        bookingtransferBkt.setBktCreate(LocalDate.now());
                        bookingtransferBkt.setBktIntegrator(this.companyintegratorCin);
                        bookingtransferBkt.setBktIntegratorOrder(String.valueOf(transferItem.getBookingId()));
                        bookingtransferBkt.setBktCode(transferItem.getTransfercode());
                        bookingtransferBkt.setBktName(transferItem.getTransferName());
                        bookingtransferBkt.setBktStatus(Constants.BOOKING_STATUS.CONFIRMED.codeToSave);
                        bookingtransferBkt.setBktDate(transferItem.getTransferDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                        bookingtransferBkt.setBktTime(LocalTime.of(Integer.parseInt(transferItem.getPickupHour()), Integer.parseInt(transferItem.getPickupMinute()), 0));
                        bookingtransferBkt.setBktVehicletype(transferItem.getTransfer().getCar().getName());
                        bookingtransferBkt.setBktCategory(transferItem.getTransfer().getCategoryDetail());
                        bookingtransferBkt.setBktNote(notes.toString());
                        bookingtransferBkt.setBktPickuplocationtype(transferItem.getTransfer().getTransferType().equals("IN") ? Constants.LOCATION_TYPE.AIRPORT.toSave : Constants.LOCATION_TYPE.CITY.toSave);
                        bookingtransferBkt.setBktPickuplocation(transferItem.getTransfer().getLocationDeparture().getName());
                        bookingtransferBkt.setBktPickupdetails("");
                        bookingtransferBkt.setBktDropofflocationtype(transferItem.getTransfer().getTransferType().equals("IN") ? Constants.LOCATION_TYPE.CITY.toSave : Constants.LOCATION_TYPE.AIRPORT.toSave);
                        bookingtransferBkt.setBktDropofflocation(transferItem.getTransfer().getLocationDestination().getName());
                        bookingtransferBkt.setBktDropoffdetails("");
                        bookingtransferBkt.setBktProductspecification("");
                        bookingtransferBkt.setBktFlightairline(transferItem.getAirline());
                        bookingtransferBkt.setBktFlightairport(transferItem.getOriginAirport());
                        bookingtransferBkt.setBktFlightnumber(transferItem.getFlightNumber());
                        bookingtransferBkt.setBktFlighttime(LocalTime.of(Integer.parseInt(transferItem.getFlightArrivalHour().substring(0, 2)), Integer.parseInt(transferItem.getFlightArrivalMinute()), 0));
                        bookingtransferBkt.setBktComment(transferItem.getSpecialRequest());
                        bookingtransferBkt.setBktCurrency(transferItem.getBookingTransferPrices().getBookingTransferPrices().getFirst().getSalePrice().getCurrency());
                        bookingtransferBkt.setBktAmount(transferItem.getBookingTransferPrices().getBookingTransferPrices().getFirst().getSalePrice().getValue().doubleValue());
                        bookingtransferBkt.setBktResquesapi(chameleonBookingRQ);
                        bookingtransferBkt.setBktResponseapi(chameleonBookingRS);

                        if (transferItem.getGuest() != null) {
                            if (!CollectionUtils.isEmpty(transferItem.getGuest().getGuest())) {
                                bookingtransferBkt.setBookingtransferguestBtgs(new HashSet<>());

                                transferItem.getGuest().getGuest().forEach(transferGuest -> {
                                    BookingtransferguestBtg bookingtransferguestBtg = new BookingtransferguestBtg();
                                    bookingtransferguestBtg.setId(new BookingtransferguestBtgId(
                                            bookingtransferBkt.getId().getBktBooking(),
                                            bookingtransferBkt.getId().getBktTransfer(),
                                            bookingtransferBkt.getBookingtransferguestBtgs().size()
                                    ));
                                    bookingtransferguestBtg.setBtgFirstname(transferGuest.getFirstName());
                                    bookingtransferguestBtg.setBtgLastname(transferGuest.getLastName());
                                    bookingtransferguestBtg.setBtgEmail(transferGuest.getEmail());
                                    bookingtransferguestBtg.setBtgPhone(transferGuest.getPhone());

                                    bookingtransferBkt.getBookingtransferguestBtgs().add(bookingtransferguestBtg);
                                });
                            }
                        }

                        createBookingTransferPrice(calculatedPrice, bookingtransferBkt);

                        bookingtransferBktList.add(bookingtransferBkt);
                    });
                }
            }
        });

        return bookingtransferBktList;
    }

    private void createBookingTransferPrice(CalculatedPrice calculatedPrice, BookingtransferBkt bookingtransferBkt) {
        if (bookingtransferBkt.getBookingtransferpriceBtps() != null)
            bookingtransferBkt.setBookingtransferpriceBtps(new HashSet<>());

        loadAllComposition(calculatedPrice);

        //We need to add all calculated price inside the system;
        //Integrator -> Company
        BookingtransferpriceBtp btpIntegratorToCompany = createBookingtransferpriceBtp(bookingtransferBkt.getId().getBktTransfer(), 0);
        btpIntegratorToCompany.setBtpIntegratorfrom(bookingtransferBkt.getBktIntegrator());
        btpIntegratorToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        btpIntegratorToCompany.setBtpCurrencyNet(calculatedPrice.getNet().getCurrency());
        btpIntegratorToCompany.setBtpNet(calculatedPrice.getNet().getAmount());
        if (calculatedPrice.getRate() > 0.0)
            btpIntegratorToCompany.setBtpRate(calculatedPrice.getRate());
        btpIntegratorToCompany.setBtpCurrencysales(calculatedPrice.getSales().getCurrency());
        btpIntegratorToCompany.setBtpSales(btpIntegratorToCompany.getBtpNet() * btpIntegratorToCompany.getBtpRate());
        bookingtransferBkt.getBookingtransferpriceBtps().add(btpIntegratorToCompany);

        //Company -> Company
        BookingtransferpriceBtp btpCompanyToCompany = createBookingtransferpriceBtp(bookingtransferBkt.getId().getBktTransfer(), 1);
        btpCompanyToCompany.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        btpCompanyToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        btpCompanyToCompany.setBtpCurrencyNet(calculatedPrice.getSales().getCurrency());
        btpCompanyToCompany.setBtpNet(btpIntegratorToCompany.getBtpSales());
        if (compCompanyMarkup != null) {
            btpCompanyToCompany.setBtpMkpType(compCompanyMarkup.getPercent_or_amount());
            btpCompanyToCompany.setBtpMkpValue(compCompanyMarkup.getConfig_value());
            btpCompanyToCompany.setBtpMkpCalculated(compCompanyMarkup.getAmount());
        }
        if (compCompanyCommission != null) {
            btpCompanyToCompany.setBtpCommType(compCompanyCommission.getPercent_or_amount());
            btpCompanyToCompany.setBtpCommValue(compCompanyCommission.getConfig_value());
            btpCompanyToCompany.setBtpCommCalculated(compCompanyCommission.getAmount());
        }
        btpCompanyToCompany.setBtpCurrencysales(btpIntegratorToCompany.getBtpCurrencysales());
        btpCompanyToCompany.setBtpSales(btpCompanyToCompany.getBtpNet() + btpCompanyToCompany.getBtpMkpCalculated() + btpCompanyToCompany.getBtpCommCalculated());
        bookingtransferBkt.getBookingtransferpriceBtps().add(btpCompanyToCompany);

        //Company -> User Logged
        BookingtransferpriceBtp btpCompanyToCompanyUser = createBookingtransferpriceBtp(bookingtransferBkt.getId().getBktTransfer(), 2);
        btpCompanyToCompanyUser.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        btpCompanyToCompanyUser.setCompanyuserCouTo(new CompanyuserCou(new CompanyuserCouId(UUID.fromString(this.companyId), 0, UUID.fromString(this.userId))));
        btpCompanyToCompanyUser.setBtpCurrencyNet(btpCompanyToCompany.getBtpCurrencysales());
        btpCompanyToCompanyUser.setBtpNet(btpCompanyToCompany.getBtpSales());
        if (compCommissionUser != null) {
            btpCompanyToCompanyUser.setBtpCommType(compCommissionUser.getPercent_or_amount());
            btpCompanyToCompanyUser.setBtpCommValue(compCommissionUser.getConfig_value());
            btpCompanyToCompanyUser.setBtpCommCalculated(compCommissionUser.getAmount());
        }
        btpCompanyToCompanyUser.setBtpCurrencysales(btpCompanyToCompany.getBtpCurrencysales());
        btpCompanyToCompanyUser.setBtpSales(btpCompanyToCompanyUser.getBtpNet() + btpCompanyToCompanyUser.getBtpCommCalculated());
        bookingtransferBkt.getBookingtransferpriceBtps().add(btpCompanyToCompanyUser);
    }

    private BookingtransferpriceBtp createBookingtransferpriceBtp(UUID btpTransfer, Integer btpSequence) {
        BookingtransferpriceBtp bookingtransferpriceBtp = new BookingtransferpriceBtp(new BookingtransferpriceBtpId(null, btpTransfer, btpSequence));
        bookingtransferpriceBtp.setBtpRate(1.0);
        bookingtransferpriceBtp.setBtpMkpType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingtransferpriceBtp.setBtpMkpValue(0.0);
        bookingtransferpriceBtp.setBtpMkpCalculated(0.0);
        bookingtransferpriceBtp.setBtpCommType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingtransferpriceBtp.setBtpCommValue(0.0);
        bookingtransferpriceBtp.setBtpCommCalculated(0.0);

        return bookingtransferpriceBtp;
    }

    private String buildServiceBookingRequest(TransferItemAvail transferItemAvail) {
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
                                        <Transfers>
                                            %s
                                        </Transfers>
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
                transferItemAvail.getTransferItens().getTransferItem().getFirst().getTransferDateFrom().getDateFrom(),
                transferItemAvail.getTransferItens().getTransferItem().getFirst().getTransferDateFrom().getDateFrom(),
                createTransfersRQ(transferItemAvail),
                ZonedDateTime.now(ZoneOffset.ofHours(-3)).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME),
                transferItemAvail.getSpecialRequest());
    }

    private String createTransfersRQ(TransferItemAvail transferItemAvail) {
        StringBuilder transfersRQ = new StringBuilder();
        transferItemAvail.getTransferItens().getTransferItem().forEach(transferItem -> {
            transferItem.setNetwork(transferItemAvail.getNetwork());

            transfersRQ.append(returnTransferItemXML(transferItem));
        });

        return transfersRQ.toString();
    }

    private String returnTransferItemXML(TransferItem transferItem) {
        try {
            StringWriter writer = new StringWriter();
            this.marshaller.marshal(transferItem, writer);

            return writer.toString();
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildSoapCancelBookingTransferRQ(String dailyTourId) {
        String soapRQ = null;
        try {

            soapRQ = String.format("<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.chameleonws.com/\">\n" +
                            "   <soapenv:Header/>\n" +
                            "   <soapenv:Body>\n" +
                            "      <web:CancelBooking>\n" +
                            "         <CancelBookingRQ BookingId=\"%s\">\n" +
                            "            <Login User=\"%s\" Password=\"%s\" PasswordEncrypted=\"true\" CmsUser=\"true\"/>\n" +
                            "            <Transfers>\n" +
                            "               <Transfer Id=\"0\"></Transfer>\n" +
                            "            </Transfers>\n" +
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


    private CancelBookingRS cancelTransfer(String dailyTourRequest) {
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
                        soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS() != null ) {

                    if(soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote() != null){
                        log.info(soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote());
                    }

                    return soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS();
                }
            }
        }else {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR,"Failed to cancel transfer");
        }
        return null;
    }
}
